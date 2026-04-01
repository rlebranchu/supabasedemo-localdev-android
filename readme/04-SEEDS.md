# Database Seeds

How to populate your local database with test data for development.

---

## 1. Seeds vs Migrations

| Migrations | Seeds |
|---|---|
| Define database structure (tables, indexes, policies) | Populate with test data |
| Run in production | Development only |
| Ordered by timestamp | Can be reset anytime |

---

## 2. Seed File

**📄** `supabase/seeds/demo_data.sql`

This seed creates a demo user with a profile:

```sql
-- 1. Create auth user
INSERT INTO auth.users (
    instance_id, id, aud, role, email, encrypted_password,
    email_confirmed_at, recovery_sent_at, last_sign_in_at,
    raw_app_meta_data, raw_user_meta_data,
    created_at, updated_at,
    confirmation_token, email_change, email_change_token_new, recovery_token
) VALUES (
    '00000000-0000-0000-0000-000000000000',
    '550e8400-e29b-41d4-a716-446655440001',
    'authenticated', 'authenticated',
    'johndoe@gmail.com',
    crypt('Demo1_', gen_salt('bf')),
    current_timestamp, current_timestamp, current_timestamp,
    '{"provider":"email","providers":["email"]}', null,
    current_timestamp, current_timestamp,
    '', '', '', ''
);

-- 2. Create identity (required by Supabase for each auth method)
INSERT INTO auth.identities (
    id, user_id, identity_data, provider, provider_id,
    last_sign_in_at, created_at, updated_at
) VALUES (
    uuid_generate_v4(),
    (SELECT id FROM auth.users WHERE email = 'johndoe@gmail.com'),
    format('{"sub":"%s","email":"%s"}',
        (SELECT id FROM auth.users WHERE email = 'johndoe@gmail.com')::text,
        'johndoe@gmail.com'
    )::jsonb,
    'email', uuid_generate_v4(),
    current_timestamp, current_timestamp, current_timestamp
);

-- 3. Update profile username (profile was auto-created by the on_auth_user_created trigger)
UPDATE public.users_profile
SET username = 'John Doe'
WHERE id = (SELECT id FROM auth.users WHERE email = 'johndoe@gmail.com');
```

### Test credentials

| Field | Value |
|---|---|
| Email | `johndoe@gmail.com` |
| Password | `Demo1_` |

---

## 3. Running Seeds

Seeds run **automatically** on:

```bash
supabase start    # first run
supabase db reset # drops DB, re-applies migrations + seeds
```

To run seeds **manually** without resetting:

```bash
psql postgresql://postgres:postgres@localhost:54322/postgres \
  -f supabase/seeds/demo_data.sql
```

### Verify

In Supabase Studio SQL Editor (`http://localhost:54323`):

```sql
SELECT email FROM auth.users WHERE email = 'johndoe@gmail.com';
SELECT username FROM users_profile WHERE id = '550e8400-e29b-41d4-a716-446655440001';
```

---

## Resources

- [Supabase Seed Data](https://supabase.com/docs/guides/cli/seeding-your-database)
- [Supabase Auth](https://supabase.com/docs/guides/auth)
