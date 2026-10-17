# task-scheduler

Android task scheduling helper module.

## Owns

- WorkManager-backed scheduling abstractions.
- Optional Hilt integration for scheduled work.

## Boundaries

- Do not add command-platform execution logic here; command scheduling belongs in `data:command-runtime` and adapters.
- Do not add app-specific workers or business tasks.
- Keep scheduling inputs explicit and reusable.

## Usage

Use this module for generic Android task scheduling primitives.
