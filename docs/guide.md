## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![Database annotated](docs/Database-annotated.png) | ![Database result](docs/Database-result.png) |

| Step | Component | Behavior |
|---|---|---|
| **1** | Name Input | Accepts the person name for parameterized SQLite insertion. |
| **2** | Registration ID | Accepts the identifier bound safely as a SQL parameter. |
| **3** | Submit Record | Executes a parameterized INSERT into SAMPLE_DB without SQL injection risk. |

