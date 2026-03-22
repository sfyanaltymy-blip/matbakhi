# Flext Android Foundation

Flext is structured as a modular Kotlin Android project focused on backend architecture for AI-powered video translation. The project intentionally excludes UI while defining a scalable MVVM and clean-architecture foundation.

## Gradle modules

- `:app` — Android application shell, dependency graph bootstrap, and future ViewModel entry points for MVVM presentation.
- `:core:common` — shared primitives such as dispatchers and result/error types.
- `:core:model` — transport-safe models shared across all layers.
- `:domain` — business contracts for video preparation, pipelines, context, alignment, storage, and orchestration.
- `:data` — default implementations, pipeline configs, in-memory storage/context adapters, and the translation graph.

## Project structure

```
Flext/
├── app/
│   └── src/main/kotlin/com/flext/app/
├── core/
│   ├── common/
│   └── model/
├── domain/
│   └── src/main/kotlin/com/flext/domain/
│       ├── context/
│       ├── orchestration/
│       ├── pipeline/accurate/
│       ├── pipeline/fast/
│       ├── storage/
│       ├── timestamp/
│       └── videoinput/
└── data/
    └── src/main/kotlin/com/flext/data/
        ├── context/
        ├── di/
        ├── orchestration/
        ├── pipeline/accurate/
        ├── pipeline/fast/
        ├── storage/
        ├── timestamp/
        └── videoinput/
```

## Logical backend modules

### 1. VideoInputModule
Validates input URLs and converts remote videos into a prepared audio source that downstream pipelines can consume.

### 2. FastPipeline
Runs on the first five minutes using a lightweight translation gateway and stores its output only in the `FAST` tier.

### 3. AccuratePipeline
Processes longer windows up to forty minutes through a Gemini-oriented gateway and stores its output only in the `PRO` tier.

### 4. ContextManager
Persists chunk summaries so later chunks can receive context without contaminating fast and accurate outputs.

### 5. TimestampAligner
Maps translated sentences onto STT timestamps and produces subtitle segments.

### 6. PipelineManager
Coordinates fast-first execution and accurate background refinement while emitting pipeline updates for future ViewModels.

### 7. StorageSystem
Persists outputs by storage tier (`FAST`, `BALANCED`, `PRO`) so results remain isolated, with `BALANCED` reserved for a future mid-tier pipeline without reworking the storage contract.

## Suggested next steps

1. Replace the in-memory adapters with Room/DataStore plus remote APIs.
2. Add WorkManager to the accurate pipeline for durable background execution.
3. Introduce ViewModels and repository abstractions for presentation when UI work begins.
4. Add real STT, translation, and subtitle export integrations.
