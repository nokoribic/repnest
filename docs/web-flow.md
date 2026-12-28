# Web App High-Level Flow (Gym Admin Portal)

```mermaid
flowchart TD
    A[Gym Owner visits landing page] --> B[Submits demo / onboarding request]
    B --> C[Platform creates Gym & GYM_ADMIN account]
    C --> D[Admin logs in via Web Portal]

    D --> E[Backend: POST /api/auth/login]
    E --> F{Valid JWT & role == GYM_ADMIN?}
    F -- No --> G[Show error 401 / 403]
    G --> D
    F -- Yes --> H[Admin Dashboard scoped to gym_id]

    H --> I[Members List: search, view, invite]
    H --> J[Check-in Scanner: verify member qrToken]
    H --> K[Memberships & Plans: assign / renew]
    H --> L[Gym Settings & Profile]