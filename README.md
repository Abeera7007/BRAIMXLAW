# ⚖️ BRAIMXLAW

### AI-Powered Legal Awareness & Support for Women and Children in Pakistan

**Making legal awareness easier, more accessible, and less intimidating.**

BRAIMXLAW is an Android application designed to help women and children in Pakistan understand their legal rights and explore possible ways to seek support.

It combines conversational AI, accessible legal awareness resources, and complaint-drafting tools to help users express their concerns and understand possible next steps.

The idea is simple:

**You speak. BRAIMXLAW listens, understands, and helps you explore your options.**

---

## About the Project

Legal information can often feel complicated, difficult to understand, or intimidating to access. Many people are unsure where to begin when facing harassment, abuse, discrimination, or other legal concerns.

BRAIMXLAW aims to bridge this gap through an approachable digital platform where users can describe their situations in everyday language and receive supportive, easy-to-understand preliminary guidance.

The project is being developed with a focus on:

- Accessibility and ease of use.
- Privacy-conscious design.
- Multilingual communication.
- Responsible AI assistance.
- Awareness of legal rights in Pakistan.

## Key Features

### AI Legal Assistant

- Conversational AI powered by Google's Gemini API.
- Experimental, locally hosted BRAIMXLAW AI model under development.
- Allows users to explain concerns using natural language.
- Provides supportive responses and preliminary legal awareness.
- Designed to ask follow-up questions when additional context is needed.
- Multilingual development targeting English, Urdu script, and Roman Urdu.
- Cloud-based and on-device inference options are being developed.

### Legal Awareness Library

Organized around eight important areas:

1. Domestic Violence and Abuse
2. Women's Rights and Harassment
3. Cybercrime and Online Abuse
4. Child Protection
5. Marriage and Family Rights
6. Workplace Rights
7. Human Trafficking and Forced Marriage
8. Education Rights and Bullying

### Complaint Drafting

- Helps users organize their concerns into a structured draft.
- Supports entering details such as date, location, category, and description.
- Provides options to copy and save drafts.

### User Safety & Accessibility

- Simple and approachable interface.
- Privacy-conscious design.
- Focus on accessible legal information.
- Emergency assistance and support resources planned for future development.

## AI Development

BRAIMXLAW is exploring two approaches to AI inference.

### 1. Cloud-Based AI

The current cloud AI implementation uses Google's Gemini API through a Cloudflare Worker backend.

The Android application communicates with the backend through REST API requests, keeping the Gemini API key on the server side rather than embedding it in the APK.

### 2. On-Device AI

An experimental BRAIMXLAW model is being developed to support local inference without depending on a cloud AI API.

Current model development details:

| Component | Details |
|---|---|
| Base Model | Qwen2.5-1.5B-Instruct |
| Fine-tuning | LoRA |
| Model Format | GGUF |
| Quantization | Q4_K_M |
| Approximate Model Size | 0.92 GB |
| Inference Engine | llama.cpp |
| Target Architecture | arm64-v8a |

The model has been converted to GGUF and successfully tested using llama.cpp in a development environment.

Android native integration, model loading, and on-device inference are ongoing development tasks.

## Technology Stack

| Component | Technology |
|---|---|
| Android Application | Java |
| UI Development | XML |
| Development Environment | Android Studio |
| Build System | Gradle |
| Cloud Backend | Cloudflare Workers |
| AI Integration | Google Gemini API |
| Experimental Local AI | Qwen2.5-1.5B-Instruct |
| Model Fine-tuning | Python, Hugging Face, PEFT |
| Model Inference | llama.cpp |
| Model Format | GGUF |
| Authentication | Firebase |
| Communication | REST API, JSON |
| Version Control | Git & GitHub |

## Project Architecture

BRAIMXLAW is being developed with a hybrid AI architecture.

```text
                  ANDROID APPLICATION
                     Java + XML
                          |
                    AI Model Selector
                          |
                 +--------+--------+
                 |                 |
                 v                 v
           CLOUD AI PATH      LOCAL AI PATH
                 |                 |
                 v                 v
          Cloudflare Worker    llama.cpp
                 |                 |
                 v                 v
             Gemini API        GGUF Model
                 |                 |
                 +--------+--------+
                          |
                          v
                   AI RESPONSE
                          |
                          v
                    CHAT INTERFACE
```

The cloud-based implementation is available, while the local inference path is under development.

## Application Screens

The application is being developed with a dark interface and a distinctive visual identity.

Planned and developing application sections include:

- Welcome Screen
- Home Dashboard
- Legal Library
- AI Assistant
- Complaint Drafting
- Emergency Help
- My Space

*Screenshots will be added as development progresses.*

## Getting Started

### Requirements

- Android Studio
- Android SDK
- Java 11-compatible development environment
- Android device or emulator
- Internet connection for cloud-based AI functionality

### 1. Clone the repository

```bash
git clone https://github.com/Abeera7007/BRAIMXLAW.git
```

### 2. Open the Android project

Open the cloned BRAIMXLAW folder in Android Studio and allow Gradle to synchronize.

### 3. Configure the API endpoint

The Android application uses a configurable API base URL through `local.properties`.

Add the following property to your local `local.properties` file:

```properties
BRAIMXLAW_API_BASE_URL=https://braimxlaw-api.abeerazainab-work.workers.dev
```

Use the appropriate endpoint for your own backend deployment if you are running a separate instance.

Do not commit `local.properties` to GitHub.

### 4. Configure the cloud backend

The cloud implementation uses a Cloudflare Worker connected to Google's Gemini API.

Configure your own Gemini API key as a Worker secret:

```bash
npx wrangler secret put GEMINI_API_KEY
```

Deploy the Worker using Wrangler:

```bash
npx wrangler deploy
```

Make sure the Android API base URL points to your deployed Worker.

### 5. Build and run

Synchronize Gradle, build the Android application, and run it on an Android device or emulator.

**Note:** On-device BRAIMXLAW AI inference is still being integrated and is not yet available as a completed Android feature.

## Development Roadmap

### Android Application

- [x] Android project setup
- [x] Initial application screens
- [x] AI chat interface
- [x] Legal library interface
- [x] Complaint drafting interface
- [x] Android-to-backend communication
- [x] Gemini API integration
- [ ] Complete UI and usability testing
- [ ] Emergency support directory
- [ ] Privacy and security enhancements

### BRAIMXLAW AI

- [x] Initial legal AI dataset preparation
- [x] Qwen2.5-1.5B-Instruct fine-tuning experiment
- [x] Model merging
- [x] GGUF conversion
- [x] Q4_K_M quantization
- [x] Initial llama.cpp inference testing
- [ ] Improve English, Urdu, and Roman Urdu response quality
- [ ] Integrate llama.cpp into Android using NDK and CMake
- [ ] Implement JNI communication
- [ ] Add GGUF model storage and loading
- [ ] Add on-device AI model selection
- [ ] Optimize inference performance on Android
- [ ] Evaluate legal safety and response accuracy

### Future Development

- [ ] Verified legal information database
- [ ] Retrieval-Augmented Generation (RAG)
- [ ] Expanded multilingual legal dataset
- [ ] Improved offline accessibility
- [ ] Final testing and deployment

## Disclaimer

BRAIMXLAW is an educational legal-awareness project. Its AI assistant provides preliminary information and is not a substitute for a qualified lawyer or professional legal assistance.

AI-generated responses may be incomplete or inaccurate. Legal information should be verified against reliable official sources before being relied upon.

The application does not determine guilt, guarantee legal outcomes, or provide legal representation.

## Project Vision

The long-term vision of BRAIMXLAW is to make legal awareness more approachable through technology.

It is not just about providing information. It is about creating a space where people can express their concerns, understand possible options, and take informed next steps without feeling overwhelmed.

The goal is to combine accessible technology with responsible AI to make understanding legal rights a little easier.

---

**Developed with purpose. Built with technology. Designed to make legal awareness accessible.**

*BRAIMXLAW — Because knowing your rights matters.*
