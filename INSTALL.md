# Installation Guide

## Step-by-step

### 1. Prerequisites

Ensure you have the following installed:

- **JDK 11+** — verify with `java -version`
- **sbt 1.9+** — verify with `sbt --version`

### 2. Install dependencies and compile

```bash
bash install.sh
```

This script:
- Creates necessary directories
- Downloads web fonts (with graceful fallback if offline)
- Runs `sbt compile` to build the project

The script exits when compilation is complete — it does **not** start the server.

### 3. Run the application

```bash
sbt run
```

Wait for the message `--- (Running the application, auto-reloading is enabled) ---`
then open **http://0.0.0.0:9000** in your browser.

### 4. Run the tests

```bash
sbt test
```

## Database

The application uses an embedded **H2 database**. The database file is stored at
`./data/app.mv.db` (created automatically on first run). Schema and seed data
are managed via Play Evolutions and apply automatically.

To reset the database, delete the `./data/` directory and restart the app.

## Troubleshooting

| Symptom | Fix |
|---|---|
| Port 9000 already in use | Kill the existing process: `lsof -ti :9000 \| xargs kill` |
| Compilation errors | Run `sbt clean compile` to force a fresh build |
| Database errors | Delete `./data/` directory and restart |
| Fonts not loading | System fonts used as fallback — no functional impact |
