-- Migration pour les policies RLS sur le bucket avatars
-- Permet aux utilisateurs authentifiés de gérer leurs propres avatars
-- Structure du chemin: avatars/{user_id}

-- Note: Le bucket 'avatars' doit exister et avoir RLS activé
-- Vérifier dans config.toml: [storage.buckets.avatars]

-- Policy pour permettre aux utilisateurs de lire leurs propres avatars
CREATE POLICY "Users can view own avatars"
ON storage.objects
FOR SELECT
TO authenticated
USING (
    bucket_id = 'avatars'
    AND name = auth.uid()::text
);

-- Policy pour permettre aux utilisateurs de télécharger leurs propres avatars
CREATE POLICY "Users can upload own avatars"
ON storage.objects
FOR INSERT
TO authenticated
WITH CHECK (
    bucket_id = 'avatars'
    AND name = auth.uid()::text
);

-- Policy pour permettre aux utilisateurs de mettre à jour leurs propres avatars
CREATE POLICY "Users can update own avatars"
ON storage.objects
FOR UPDATE
TO authenticated
USING (
    bucket_id = 'avatars'
    AND name = auth.uid()::text
);

-- Policy pour permettre aux utilisateurs de supprimer leurs propres avatars
CREATE POLICY "Users can delete own avatars"
ON storage.objects
FOR DELETE
TO authenticated
USING (
    bucket_id = 'avatars'
    AND name = auth.uid()::text
);
