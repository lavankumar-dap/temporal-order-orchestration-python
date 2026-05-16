# Temporal Java – Order Orchestration (Java 17)

Demonstrates:
- Workflow + Activities
- Retries/timeouts
- Signals to update workflow state

## Run
1) Start a local Temporal dev server (Temporal CLI):
- `temporal server start-dev`

2) Start worker:
- `./gradlew run`

3) Start a workflow + send a signal:
- `./gradlew -q runStarter`

**Task Queue:** `ORDER_TASK_QUEUE`
