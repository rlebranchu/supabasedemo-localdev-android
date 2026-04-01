# Database Migrations & Row-Level Security (RLS)

How to manage your database schema with migrations and secure data with RLS policies.

---

## 1. How Migrations Work

Migrations are versioned SQL scripts that define your database structure (tables, indexes, policies, triggers, etc.). They run in order based on their timestamp prefix:

```
YYYYMMDDHHMMSS_description.sql
```

This project has two migrations:

| File | Purpose |
|---|---|
| `20240320000001_create_users_profile_table.sql` | User profiles table + RLS + triggers |
| `20240320000002_create_storage_policies.sql` | Avatar storage RLS policies |

---

## 2. Users Profile Table

**📄** `supabase/migrations/20240320000001_create_users_profile_table.sql`

### Table & indexes

```sql
CREATE TABLE IF NOT EXISTS "public"."users_profile" (
    "id"         UUID              NOT NULL,
    "created_at" TIMESTAMPTZ       NOT NULL DEFAULT NOW(),
    "updated_at" TIMESTAMPTZ       NOT NULL DEFAULT NOW(),
    "username"   VARCHAR           NOT NULL DEFAULT ''
);

-- Primary key
CREATE UNIQUE INDEX IF NOT EXISTS users_profile_pkey
    ON public.users_profile USING btree (id);
ALTER TABLE "public"."users_profile"
    ADD CONSTRAINT "users_profile_pkey" PRIMARY KEY USING INDEX "users_profile_pkey";

-- Fast username search
CREATE INDEX IF NOT EXISTS users_profile_username_idx
    ON public.users_profile USING btree (username);
```

### Foreign key to auth user

```sql
ALTER TABLE "public"."users_profile"
    ADD CONSTRAINT "users_profile_id_fkey"
    FOREIGN KEY (id) REFERENCES auth.users(id)
    ON UPDATE CASCADE ON DELETE CASCADE NOT VALID;
```

- `ON DELETE CASCADE` → deleting the auth user also deletes the profile.

### Permissions

```sql
GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE "public"."users_profile" TO authenticated;
GRANT ALL ON TABLE "public"."users_profile" TO service_role;
```

### RLS policies

RLS ensures each user can only access **their own** profile. The key check is `auth.uid() = id`.

```sql
ALTER TABLE "public"."users_profile" ENABLE ROW LEVEL SECURITY;

CREATE POLICY "Users can view only their own profile"
    ON public.users_profile FOR SELECT TO authenticated
    USING ((SELECT auth.uid()) = id);

CREATE POLICY "Users can insert only their own profile"
    ON public.users_profile FOR INSERT TO authenticated
    WITH CHECK ((SELECT auth.uid()) = id);

CREATE POLICY "Users can update only their own profile"
    ON public.users_profile FOR UPDATE TO authenticated
    USING ((SELECT auth.uid()) = id)
    WITH CHECK ((SELECT auth.uid()) = id);

CREATE POLICY "Users can delete only their own profile"
    ON public.users_profile FOR DELETE TO authenticated
    USING ((SELECT auth.uid()) = id);
```

### Triggers

**Auto-create profile on signup:**

```sql
CREATE OR REPLACE FUNCTION public.handle_new_user()
RETURNS TRIGGER LANGUAGE plpgsql SECURITY DEFINER SET search_path = public AS $$
BEGIN
    INSERT INTO public.users_profile (id) VALUES (NEW.id);
    RETURN NEW;
END; $$;

CREATE TRIGGER on_auth_user_created
    AFTER INSERT ON auth.users
    FOR EACH ROW EXECUTE FUNCTION public.handle_new_user();
```

**Auto-update `updated_at` on profile change:**

```sql
CREATE OR REPLACE FUNCTION public.handle_updated_at()
RETURNS TRIGGER LANGUAGE plpgsql AS $$
BEGIN
    NEW.updated_at = NOW();
    RETURN NEW;
END; $$;

CREATE TRIGGER on_users_profile_updated
    BEFORE UPDATE ON public.users_profile
    FOR EACH ROW EXECUTE FUNCTION public.handle_updated_at();
```

**Delete auth user when profile is deleted:**

```sql
CREATE OR REPLACE FUNCTION public.handle_delete_user()
RETURNS TRIGGER LANGUAGE plpgsql SECURITY DEFINER SET search_path = public, auth AS $$
BEGIN
    DELETE FROM auth.users WHERE id = OLD.id;
    RETURN OLD;
END; $$;

CREATE TRIGGER on_users_profile_deleted
    AFTER DELETE ON public.users_profile
    FOR EACH ROW EXECUTE FUNCTION public.handle_delete_user();
```

---

## 3. Storage Policies (Avatars)

**📄** `supabase/migrations/20240320000002_create_storage_policies.sql`

Avatars are stored at `avatars/{user_id}`. RLS ensures users can only access their own file.

```sql
CREATE POLICY "Users can view own avatars"
    ON storage.objects FOR SELECT TO authenticated
    USING (bucket_id = 'avatars' AND name = auth.uid()::text);

CREATE POLICY "Users can upload own avatars"
    ON storage.objects FOR INSERT TO authenticated
    WITH CHECK (bucket_id = 'avatars' AND name = auth.uid()::text);

CREATE POLICY "Users can update own avatars"
    ON storage.objects FOR UPDATE TO authenticated
    USING (bucket_id = 'avatars' AND name = auth.uid()::text);

CREATE POLICY "Users can delete own avatars"
    ON storage.objects FOR DELETE TO authenticated
    USING (bucket_id = 'avatars' AND name = auth.uid()::text);
```

> The `avatars` bucket must be declared in `supabase/config.toml`:
> ```toml
> [storage.buckets.avatars]
> public = true
> file_size_limit = "5MB"
> allowed_mime_types = ["image/png", "image/jpeg", "image/jpg"]
> ```

---

## 4. Running Migrations

| Command | Description |
|---|---|
| `supabase start` | Applies all pending migrations automatically |
| `supabase db reset` | Drops everything, re-applies migrations & seeds |
| `supabase migration new name` | Creates a new empty migration file |
| `supabase migration list` | Shows which migrations have been applied |

> ⚠️ `db reset` **deletes all data** — use it only in development.

---

## Resources

- [Supabase Migrations](https://supabase.com/docs/guides/cli/local-development#database-migrations)
- [PostgreSQL RLS](https://www.postgresql.org/docs/current/ddl-rowsecurity.html)
- [Supabase Storage](https://supabase.com/docs/guides/storage)
