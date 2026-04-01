INSERT INTO auth.users ( instance_id, id, aud, role, email, encrypted_password, email_confirmed_at, recovery_sent_at, last_sign_in_at, raw_app_meta_data, raw_user_meta_data, created_at, updated_at, confirmation_token, email_change, email_change_token_new, recovery_token)
VALUES
  ('00000000-0000-0000-0000-000000000000', '550e8400-e29b-41d4-a716-446655440001', 'authenticated', 'authenticated', 'johndoe@gmail.com', crypt('Demo1_', gen_salt('bf')), current_timestamp, current_timestamp, current_timestamp, '{"provider":"email","providers":["email"]}', null, current_timestamp, current_timestamp, '', '', '', '');

INSERT INTO auth.identities (id, user_id, identity_data, provider, provider_id, last_sign_in_at, created_at, updated_at)
VALUES
  (uuid_generate_v4(), (SELECT id FROM auth.users WHERE email = 'johndoe@gmail.com'), format('{"sub":"%s","email":"%s"}', (SELECT id FROM auth.users WHERE email = 'johndoe@gmail.com')::text, 'johndoe@gmail.com')::jsonb, 'email', uuid_generate_v4(), current_timestamp, current_timestamp, current_timestamp);

UPDATE public.users_profile
SET
    username = 'John Doe'
WHERE
  id = (SELECT id FROM auth.users WHERE email = 'johndoe@gmail.com');