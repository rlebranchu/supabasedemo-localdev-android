# 📱 Supabase + Android (Kotlin Compose) Demo

This project is a **complete demo** showing how to integrate **Supabase in local development (local
dev)** with a modern **Android application built using Kotlin and Jetpack Compose**.

The goal is to provide a **simple, reusable example setup** to:

- configure and run Supabase locally
- connect an Android app to it
- demonstrate common backend use cases (auth, database, storage)

---

## 🚀 Project Goal

This repository is designed as a **learning and starter template** to:

- 🔧 Understand how to run and use **Supabase locally**
- 📡 Connect an Android app to a Supabase backend
- 🧩 Structure a modern modular Android project
- 🧪 Quickly test backend + mobile integrations

---

## 🗄️ Supabase (Local Development)

The project uses **Supabase in local development mode**, avoiding dependency on a remote
environment.

This allows you to:

- work fully offline
- have full control over your data
- test safely without impacting production

The setup includes:

- PostgreSQL database
- Authentication
- Storage
- Email Templates
- Migrations and seeds for demo data

---

## 📱 Android Application

The Android app is built with:

- **Kotlin**
- **Jetpack Compose**

It follows a Clean Architecture to reflect modern Android development practices.

### 🔩 Integrated Supabase Modules

- **ComposeAuth**  
  Handles user authentication with Supabase

- **Postgres**  
  Manages database interactions via PostgreSQL

- **Storage**  
  Handles file upload and retrieval (images, assets, etc.)

- **Coil3**  
  Image loading and display (especially from Supabase Storage)