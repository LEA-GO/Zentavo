# Zentavo: Personal Budget Tracker for Android

[![Build and Unit Tests](https://github.com/LEA-GO/zentavo-budget-tracker/actions/workflows/build-test.yml/badge.svg)](https://github.com/LEA-GO/zentavo-budget-tracker/actions/workflows/build-test.yml)
[![Android Lint Check](https://github.com/LEA-GO/zentavo-budget-tracker/actions/workflows/lint.yml/badge.svg)](https://github.com/LEA-GO/zentavo-budget-tracker/actions/workflows/lint.yml)

Zentavo is an Android budgeting app, written in Kotlin, that helps people manage their personal finances. Users log expenses against categories, attach receipt photos, set a monthly budget with limits per category, and see where their money goes through a dashboard, charts and a spending history. Gamification (streaks, levels and badges) rewards consistent budgeting. All data is stored on the device with Room, so the app works fully offline.

## Features

- **Accounts:** registration, login and password recovery, with onboarding for new users.
- **Expenses:** record the amount, date, description and category, attach a receipt photo and view it later.
- **Categories:** built-in categories such as Groceries, Transport and Bills, plus categories you create and manage yourself.
- **Monthly planner:** set a monthly budget and a spending limit for each category, and see what has been allocated and what is left.
- **Dashboard:** the total budget, the amount spent and the remaining balance, updated as expenses are added.
- **Finance insights:** daily and per-category spending charts built with MPAndroidChart.
- **Expense history:** filter, edit and delete past expenses.
- **Gamification:** a budgeting streak, a budget level and badges that reward consistent tracking.
- **Settings:** a central place for the app's preferences.

## Tech Stack

| Area | Technologies |
| --- | --- |
| Language | Kotlin |
| UI | Android Views with XML layouts, Material Components, ConstraintLayout |
| Data | Room (SQLite), DAOs and entities for users, expenses, categories, budgets, category limits and user stats |
| Charts | MPAndroidChart |
| CI | GitHub Actions: build, unit tests, lint, dependency check, APK build and release validation |

## Project Structure

```text
app/src/main/java/com/zentavo/budgettracker/
├── *Activity.kt              One activity per screen (dashboard, add expense, planner, finance, history, ...)
├── AppDatabase.kt            Room database
├── *Dao.kt                   Data access objects
├── Expense.kt, Category.kt,  Room entities
│   Budget.kt, ...
└── ExpenseAdapter.kt         RecyclerView adapter for the expense list
```

## Getting Started

1. Clone the repository and open it in Android Studio.
2. Let Gradle sync.
3. Run the app on an emulator or a device with Android 8.0 (API 26) or later.
4. Register an account and start adding expenses.

To build from the command line:

```bash
./gradlew assembleDebug        # debug APK in app/build/outputs/apk/debug/
./gradlew testDebugUnitTest    # unit tests
./gradlew lintDebug            # Android lint
```

## Continuous Integration

Every push to `main` runs GitHub Actions workflows for the build and unit tests, Android lint, a dependency check, a debug APK build, and a combined release validation (clean, test, lint and assemble).

## My Role

Zentavo was built by a team of five. I (Leago Tema) worked across the app:

- **Android screens and features:** activities, layouts and app logic.
- **Data layer:** the Room database, entities and DAOs.
- **Testing and CI:** tests and the GitHub Actions workflows.
- **Research, UI design and documentation.**

## Team

Neha Singh, Mofenyi Kubheka, Oarabile Marwane, Lesego Raphahla Marota and Leago Tema.
