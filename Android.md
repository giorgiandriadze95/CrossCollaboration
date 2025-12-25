# Android Application Documentation

GitHub URL:
https://github.com/giorgiandriadze95/CrossCollaboration

## 1. Overview

This document describes the Android application implementation for the Cross-Collaboration project.

The Android app is responsible for:
- User authentication (Sign In, Sign Up, Forgot Password)
- Communication with backend APIs via REST
- Managing UI state using MVI architecture
- Navigation between screens using Navigation Component

---

## 2. Architecture

The application follows **Clean Architecture** combined with **MVI (Model–View–Intent)**.

### Layers

#### Presentation Layer
- Fragments (UI only)
- ViewModels (business logic and state handling)
- State / Event / SideEffect classes
- BaseFragment and BaseViewModel for shared behavior

#### Domain Layer
- UseCases
- Repository interfaces

#### Data Layer
- Retrofit API interfaces
- DTOs (Request / Response models)
- Repository implementations

---

## 3. MVI Pattern Implementation

### State
Represents the complete UI state.
Examples:
- isLoading
- email
- password
- errorMessage

### Event
Represents user actions:
- EmailChanged
- PasswordChanged
- LoginClicked

### SideEffect
Represents one-time actions:
- Navigation
- Error messages

All state management is handled inside ViewModels.
Fragments do not contain business logic.

---

## 4. Base Components

### BaseFragment
Provides:
- ViewBinding handling
- Lifecycle-safe setup
- Common structure for all fragments:
  - bind()
  - listeners()
  - setupObservers()

### BaseViewModel
Provides:
- State management via StateFlow
- One-time events via SharedFlow
- Centralized event handling through onEvent()

---

## 5. Networking

### Retrofit
- Base URL:
http://195.54.179.237:5000/


### Implemented Endpoints
- POST /api/Auth/login
- POST /api/Auth/register
- GET /api/Auth/me

### Coroutines
- All API calls use suspend functions
- Requests flow:
ViewModel → UseCase → Repository → API

---

## 6. Dependency Injection

- Hilt is used for dependency injection
- Modules:
- NetworkModule
- AuthModule
- Retrofit, repositories, and use cases are injected automatically

---

## 7. Navigation

- Android Navigation Component
- Single nav_graph.xml
- Implemented flows:
- Sign In → Main
- Sign In → Sign Up
- Sign In → Forgot Password

---

## 8. Current Limitations

- No offline mode
- No pagination
- Push notifications not implemented

---

## 9. Future Improvements

- Offline caching
- Pagination
- Push notifications
- Improved error handling UI
