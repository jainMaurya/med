# MedSphere — Hospital Management System
Educational full-stack Java 21 mini application. Synthetic records only. All data and edits are shared by visitors; no authentication or clinical safeguards are included. Do not enter real patient information or expose this as a real hospital service.

## Local Windows
Install JDK 21, open this directory in VS Code, run `java -version`, `javac -version`, then ` .\run.bat` (without leading space) in PowerShell. Open http://localhost:8080. Stop with Ctrl+C. Linux/macOS: `./run.sh`.

## Deploy on Render
Push the contents of this directory (Dockerfile at repository root) to GitHub. Create a Render Web Service, connect the repository, choose Docker runtime, leave Docker command empty, and deploy. Set PORT=8080, DATA_DIR=/app/data. Use `/` for health check. On free hosting the filesystem is ephemeral; paid persistent disk mounted at /app/data is required for durable data across restarts and deploys. Keep one instance only. Free hosting may sleep, so scheduled jobs do not run while asleep. The Dockerfile is supplied but not tested in Docker in the build environment.

## Docker locally
`docker build -t medsphere .`
`docker run --rm -p 8080:8080 -v medsphere-data:/app/data medsphere`

## Academic requirements
- Packages: model, storage, service, analytics, exception, web.
- Serialization: Hospital implements Serializable; Storage.load/save use object streams and atomic replacement, trusted local files only. Backups are retained (latest 10); restore manually with the application stopped, by copying a chosen backup over hospital.ser.
- Streams: Analytics.compute uses filter, count, map, reduce and groupingBy for live counts, revenue, bed and stock metrics.
- Threads: HospitalService uses ScheduledExecutorService for periodic save (30s), reminders and inventory checks (60s), backups (300s). Synchronized methods guard shared state. HTTP requests use a separate executor.
- Exceptions: ValidationException, input validation, storage exceptions, try-with-resources and HTTP error messages.
- Flow: browser -> Java HttpServer -> HospitalService -> Hospital / Storage / Analytics -> JSON -> browser.

## Features
Search/edit records, CSV export, patient and doctor archive statuses, appointment conflict checks, ward cards, medical records, billing records, pharmacy stock, emergency queue records, notifications, light/dark theme and background service dashboard. Initial data is fictional.

## Scope and limitations
This is a working mini-project, not the entire original extended specification. Browser UI replaces JavaFX/Maven for simple deployment. No login/roles, medical decision support, payment processing, full calendar, invoice PDF, patient timeline, advanced analytics, or GUI restore. Bed allocation and patient admission status are edited separately. Billing status is manually recorded. Public demo users share the same dataset. No real medical data. Single instance only.

## Verification
Java 21 compilation, JavaScript syntax check, HTTP root and state endpoints, new patient creation, conflicting bed rejection, manual backup, and serialized persistence after restart passed locally. No live cloud deployment, browser visual test or Docker runtime test performed.
