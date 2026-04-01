# Local Supabase Setup

This guide walks you through setting up a local Supabase instance for development using Docker and
the Supabase CLI.

## Prerequisites

- **Docker Desktop** running — [Download](https://www.docker.com/products/docker-desktop)
- **Git** installed

Verify Docker is ready:

```bash
docker --version
```

---

## 1. Install the Supabase CLI

**macOS / Linux** (Homebrew):

```bash
brew install supabase/tap/supabase
```

**Windows** (Scoop):

```bash
scoop bucket add supabase https://github.com/supabase/scoop-bucket.git
scoop install supabase
```

Verify:

```bash
supabase --version
```

---

## 2. Initialize Supabase Project

Initialize the Supabase project in your project root:

```bash
supabase init
```

This creates the `supabase/` folder with the necessary structure and configuration files.

---

## 3. Project Structure

The `supabase/` folder at the project root is already set up with this structure:

```
supabase/
├── config.toml             # Main configuration
├── .env                    # Environment variables (not committed)
├── migrations/             # SQL migration scripts
├── seeds/                  # Test data
│   └── resources/          # Static files (images, etc.)
└── email_templates/        # Custom email templates
```

---

## 4. Key Configuration (`config.toml`)

Below are the most important settings. The file is already pre-configured — adjust values only if
needed.

### Project

```toml
project_id = "demosupabase"
```

### API

```toml
[api]
enabled = true
port = 54321
schemas = ["public", "graphql_public"]
max_rows = 1000
external_url = "env(SUPABASE_BASE_URL)"
```

### Database

```toml
[db]
port = 54322
major_version = 15
```

### Studio (Web UI)

```toml
[studio]
enabled = true
port = 54323
api_url = "http://localhost"
```

Access the Studio at `http://localhost:54323` once Supabase is running.

### Auth

```toml
[auth]
enabled = true
site_url = "http://localhost:3000"
additional_redirect_urls = ["demosupabase://auth"]
jwt_expiry = 3600
enable_signup = true
minimum_password_length = 6
```

> **Note:** `additional_redirect_urls` must match your Android app's deep-link scheme.

### Email (Inbucket — local dev)

```toml
[inbucket]
enabled = true
port = 54324
```

Inbucket captures all emails locally — nothing is sent externally. Access it at
`http://localhost:54324`.

### Storage

```toml
[storage]
enabled = true
file_size_limit = "50MiB"

[storage.buckets.user-avatars]
public = true
file_size_limit = "10MiB"
allowed_mime_types = ["image/png", "image/jpeg", "image/jpg", "image/webp"]
```

> For S3 storage, see
>
the [official S3 docs](https://supabase.com/docs/guides/local-development/cli/config#experimental.s3_host).

### Google OAuth (optional)

```toml
[auth.external.google]
enabled = true
client_id = "env(SUPABASE_AUTH_EXTERNAL_GOOGLE_ID)"
secret = "env(SUPABASE_AUTH_EXTERNAL_GOOGLE_SECRET)"
redirect_uri = "env(SUPABASE_AUTH_EXTERNAL_GOOGLE_REDIRECT_URI)"
skip_nonce_check = true
```

---

## 5. Environment Variables

Create a `.env` file inside the `supabase/` folder:

```bash
# Base URL (use ngrok to expose locally for real device testing)
SUPABASE_BASE_URL=http://localhost:54321

# Google OAuth (optional)
SUPABASE_AUTH_EXTERNAL_GOOGLE_ID=your-client-id.apps.googleusercontent.com
SUPABASE_AUTH_EXTERNAL_GOOGLE_SECRET=your-google-secret
SUPABASE_AUTH_EXTERNAL_GOOGLE_REDIRECT_URI=http://localhost:54321/auth/v1/callback
```

### Google OAuth setup (optional)

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create or select a project
3. Enable the **Google+ API**
4. Create **OAuth 2.0 credentials**
5. Add `http://localhost:54321/auth/v1/callback` as an authorized redirect URI
6. Copy the Client ID and Secret into your `.env`

---

## 6. Start Supabase

```bash
cd supabase
supabase start
```

On first run this downloads Docker images (may take a few minutes), starts all services, applies
migrations, and prints connection info.

---

## 7. Connect the Android App

Copy the example config:

```bash
cp local.properties.example local.properties
```

Get your anon key:

```bash
supabase status
```

Edit `local.properties`:

```properties
supabase.url=http://localhost:54321
supabase.key=YOUR_ANON_KEY
```

4. **Sync Gradle** in Android Studio.

> ⚠️ `local.properties` is git-ignored. Each developer must create their own.

---

## 8. Testing on a Real Device with ngrok

`localhost` is not reachable from a physical Android device. Use [ngrok](https://ngrok.com/) to
expose your local instance:

```bash
ngrok http 54321
```

Then update `SUPABASE_BASE_URL` in your `.env` and `supabase.url` in `local.properties` with the
ngrok URL.

> 💡 A free ngrok account gives you a **stable URL** that won't change between restarts.

---

## 9. Common Commands

| Command             | Description                           |
|---------------------|---------------------------------------|
| `supabase start`    | Start all services                    |
| `supabase stop`     | Stop all services                     |
| `supabase status`   | Show connection info & keys           |
| `supabase db reset` | Reset DB, re-apply migrations & seeds |
| `supabase logs`     | View service logs                     |

---

## 10. Managing Migrations

### Generate a migration from Studio changes

```bash
# 1. Create a named migration file
supabase migration new my_feature

# 2. Write the diff into it
supabase db diff --schema public -f my_feature

# 3. Verify
cat supabase/migrations/*_my_feature.sql

# 4. Test by resetting
supabase db reset
```

### Push migrations to a remote project

```bash
supabase link --project-ref your-project-ref
supabase db push
```

> ⚠️ Always test locally with `supabase db reset` before pushing to staging/production.

---

## Useful Links

- [Supabase CLI — Getting Started](https://supabase.com/docs/guides/local-development/cli/getting-started)
- [Local Development Overview](https://supabase.com/docs/guides/local-development/overview)
- [Supabase Self-Hosting](https://supabase.com/docs/guides/self-hosting)
