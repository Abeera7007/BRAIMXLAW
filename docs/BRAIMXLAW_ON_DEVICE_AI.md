# BRAIMXLAW On-Device AI

## Model conversion

Base model: Qwen2.5-1.5B-Instruct  
Fine-tuned model: BRAIMXLAW-Merged  
Format: GGUF  
Quantization: Q4_K_M  
Final model size: approximately 0.92 GB

## Conversion workflow

1. Fine-tune Qwen2.5-1.5B using the BRAIMXLAW legal dataset.
2. Merge the LoRA adapter into the base model.
3. Convert the merged model to F16 GGUF using llama.cpp.
4. Quantize the F16 model to Q4_K_M.
5. Verify the resulting GGUF file.

## Initial inference testing

- Runtime: llama.cpp
- Test environment: Google Colab CPU
- Architecture: Qwen2
- Prompt processing: approximately 15.4 tokens/second
- Generation speed: approximately 5.9 tokens/second in the initial legal-question test.

The model successfully loaded and generated a response.

## Android integration

Target architecture: arm64-v8a  
Target device: Tecno Camon 20 Pro

Android native integration and on-device testing are still pending.

The model is experimental and must not be treated as a production-ready legal adviser.
