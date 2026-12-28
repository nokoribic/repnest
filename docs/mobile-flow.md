# Mobile App High-Level Flow (Member Portal)

```mermaid
flowchart TD
    A[Open Mobile App] --> B{Has account?}
    B -- No --> C[Register: Name, Email, Password, optional Phone]
    C --> D[Backend: POST /api/auth/register]
    D --> E[Account created with role MEMBER & unique qrToken]
    E --> F[Login Screen]

    B -- Yes --> F
    F --> G[Backend: POST /api/auth/login]
    G --> H{Valid credentials?}
    H -- No --> I[Show error 401]
    I --> F
    H -- Yes --> J[Save JWT token]

    J --> K[Member Home Dashboard]
    K --> L[Show QR Code for Gym Check-in]
    K --> M[View Membership Status & Expiry]
    K --> N[Profile & Account Settings]
    K --> O[Logout - clear JWT]