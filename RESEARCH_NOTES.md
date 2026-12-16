# ARC Agent — repository research notes (16 Dec 2026)

## Candidates reviewed

1. DroidAgent — https://github.com/muzhou07/DroidAgent
   - Native Kotlin + Jetpack Compose Android agent.
   - Workspace/file operations, shell command execution, web fetching, MCP and subagents.
   - Repository advertises MIT. Strong reference for mobile agent interaction and tool architecture.
   - Not adopted wholesale; inspect implementation/dependencies and security model before borrowing any code.

2. Google ADK Kotlin — https://github.com/google/adk-kotlin
   - Apache-2.0 repository.
   - Kotlin agent framework; README documents on-device LiteRT-LM and ML Kit backends with tool calling, plus cloud backends.
   - Leading framework candidate for orchestrator/model abstraction. Confirm Android/device compatibility and model footprint with a prototype.

3. llama.cpp Android — https://github.com/ggml-org/llama.cpp/tree/master/examples/llama.android
   - Native GGUF inference; official Android example can be imported into Android Studio.
   - Candidate local inference engine. Native build/ABI/RAM performance work remains.

4. Aether — https://github.com/aether-aiagent/aether
   - Android Kotlin/Compose agent with files, tools, Linux environment and GitHub/browser functions.
   - Useful architectural reference. Review its license and third-party dependencies before any code reuse; not selected as a base yet.

5. CameraX samples — https://github.com/android/camera-samples
   - Official Android camera samples; use for camera implementation patterns.

6. ML Kit OCR — https://developers.google.com/ml-kit/vision/text-recognition/v2/android
   - Candidate text recognition layer; confirm language/script model availability and offline behavior before final selection.

## Initial recommendation
Build ARC Agent as an original Android application. Use ADK Kotlin as the first agent-framework experiment, but keep a small internal `ModelProvider` interface so LiteRT-LM, llama.cpp, and optional free-tier remote providers can be swapped. Use CameraX + ML Kit for vision. Keep tools permission-scoped and approval-gated.

## Important device constraint
The target phone is a Redmi 12 with 8 GB RAM. Local model feasibility depends on the exact chipset, Android version, available memory, model quantization and thermal limits. Do not select a large model until a real-device benchmark is completed.
