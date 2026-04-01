-- ============================================================================
-- Migration: Create users_profile table with trigger on auth.users
-- Description:
--   - Crée une table users_profile pour stocker les informations utilisateur
--   - Configure les permissions RLS (Row Level Security) - PRIVÉ uniquement
--   - Crée un trigger pour créer automatiquement un profil à l'inscription
--   - Crée un trigger pour supprimer l'utilisateur auth si le profil est supprimé
--   - Les utilisateurs ne peuvent voir QUE leur propre profil
-- ============================================================================

-- ============================================================================
-- 1. CREATE TABLE
-- ============================================================================

CREATE TABLE IF NOT EXISTS "public"."users_profile" (
    "id" UUID NOT NULL,
    "created_at" TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    "updated_at" TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    "username" CHARACTER VARYING NOT NULL DEFAULT ''::CHARACTER VARYING
);

-- ============================================================================
-- 2. PRIMARY KEY & INDEXES
-- ============================================================================

CREATE UNIQUE INDEX IF NOT EXISTS users_profile_pkey ON public.users_profile USING btree (id);

ALTER TABLE "public"."users_profile"
    ADD CONSTRAINT "users_profile_pkey" PRIMARY KEY USING INDEX "users_profile_pkey";

-- Index sur username pour recherche rapide
CREATE INDEX IF NOT EXISTS users_profile_username_idx ON public.users_profile USING btree (username);

-- ============================================================================
-- 3. FOREIGN KEY CONSTRAINTS
-- ============================================================================

ALTER TABLE "public"."users_profile"
    ADD CONSTRAINT "users_profile_id_fkey"
    FOREIGN KEY (id)
    REFERENCES auth.users(id)
    ON UPDATE CASCADE
    ON DELETE CASCADE
    NOT VALID;

ALTER TABLE "public"."users_profile"
    VALIDATE CONSTRAINT "users_profile_id_fkey";

-- ============================================================================
-- 4. PERMISSIONS
-- ============================================================================

-- Grant permissions to authenticated users (RLS will control access)
GRANT SELECT ON TABLE "public"."users_profile" TO authenticated;
GRANT INSERT ON TABLE "public"."users_profile" TO authenticated;
GRANT UPDATE ON TABLE "public"."users_profile" TO authenticated;
GRANT DELETE ON TABLE "public"."users_profile" TO authenticated;

-- Grant all permissions to service_role (admin)
GRANT ALL ON TABLE "public"."users_profile" TO service_role;

-- ============================================================================
-- 5. ROW LEVEL SECURITY (RLS) - PRIVÉ UNIQUEMENT
-- ============================================================================

ALTER TABLE "public"."users_profile" ENABLE ROW LEVEL SECURITY;

-- Policy: Users can view ONLY their own profile
CREATE POLICY "Users can view only their own profile"
ON public.users_profile
AS PERMISSIVE
FOR SELECT
TO authenticated
USING (
    (SELECT auth.uid()) = id
);

-- Policy: Users can insert ONLY their own profile
CREATE POLICY "Users can insert only their own profile"
ON public.users_profile
AS PERMISSIVE
FOR INSERT
TO authenticated
WITH CHECK (
    (SELECT auth.uid()) = id
);

-- Policy: Users can update ONLY their own profile
CREATE POLICY "Users can update only their own profile"
ON public.users_profile
AS PERMISSIVE
FOR UPDATE
TO authenticated
USING (
    (SELECT auth.uid()) = id
)
WITH CHECK (
    (SELECT auth.uid()) = id
);

-- Policy: Users can delete ONLY their own profile
CREATE POLICY "Users can delete only their own profile"
ON public.users_profile
AS PERMISSIVE
FOR DELETE
TO authenticated
USING (
    (SELECT auth.uid()) = id
);

-- ============================================================================
-- 6. TRIGGERS & FUNCTIONS
-- ============================================================================

-- Function: Automatically create a profile when a user signs up
CREATE OR REPLACE FUNCTION public.handle_new_user()
RETURNS TRIGGER
LANGUAGE plpgsql
SECURITY DEFINER
SET search_path = public
AS $$
BEGIN
    INSERT INTO public.users_profile (id)
    VALUES (
        NEW.id
    );
    RETURN NEW;
END;
$$;

-- Trigger: Execute after insert on auth.users
CREATE TRIGGER on_auth_user_created
    AFTER INSERT ON auth.users
    FOR EACH ROW
    EXECUTE FUNCTION public.handle_new_user();

-- Function: Update updated_at timestamp
CREATE OR REPLACE FUNCTION public.handle_updated_at()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
BEGIN
    NEW.updated_at = NOW();
    RETURN NEW;
END;
$$;

-- Trigger: Update updated_at on profile update
CREATE TRIGGER on_users_profile_updated
    BEFORE UPDATE ON public.users_profile
    FOR EACH ROW
    EXECUTE FUNCTION public.handle_updated_at();

-- Function: Delete user from auth.users when profile is deleted
CREATE OR REPLACE FUNCTION public.handle_delete_user()
RETURNS TRIGGER
LANGUAGE plpgsql
SECURITY DEFINER
SET search_path = public, auth
AS $$
BEGIN
    DELETE FROM auth.users WHERE id = OLD.id;
    RETURN OLD;
END;
$$;

-- Trigger: Execute after delete on users_profile
CREATE TRIGGER on_users_profile_deleted
    AFTER DELETE ON public.users_profile
    FOR EACH ROW
    EXECUTE FUNCTION public.handle_delete_user();

-- ============================================================================
-- 7. COMMENTS (Documentation)
-- ============================================================================
COMMENT ON TABLE public.users_profile IS 'User profiles table - automatically created when a user signs up. Users can only see their own profile. Avatar stored in bucket: avatars/{user_id}';
COMMENT ON COLUMN public.users_profile.id IS 'User ID - references auth.users(id)';
COMMENT ON COLUMN public.users_profile.username IS 'User display name';
COMMENT ON COLUMN public.users_profile.created_at IS 'Profile creation timestamp';
COMMENT ON COLUMN public.users_profile.updated_at IS 'Profile last update timestamp - automatically updated on change';
