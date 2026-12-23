# BRAIMXLAW Android On-Device Deployment

## Target device
- Device: Tecno Camon 20 Pro
- RAM: 8 GB
- Processor: MediaTek Helio G99
- Android ABI: arm64-v8a

## Model
- Architecture: Qwen2
- Parameters: 1.5 billion
- Format: GGUF
- Quantization: Q4_K_M
- File size: approximately 941 MB

## Deployment plan
1. Build llama.cpp native libraries for arm64-v8a.
2. Integrate native inference through JNI.
3. Store the model outside the APK.
4. Load the model from app-specific storage.
5. Add local AI selection to ChatActivity.
6. Preserve Gemini as an alternative.
7. Test memory usage, speed, and multilingual responses.

## Current status
GGUF conversion and initial Colab inference succeeded.
Android NDK/CMake setup and native integration are pending.
