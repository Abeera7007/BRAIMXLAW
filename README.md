# ⚖️ BRAIMXLAW
### AI-Powered Legal Awareness & Support for Women and Children in Pakistan

**Making legal awareness easier, more accessible, and less intimidating.**

BRAIMXLAW is an Android application designed to help women and children in Pakistan understand their legal rights and explore possible ways to seek support. It combines AI-powered conversation with accessible legal awareness resources to make it easier for users to express their concerns and find guidance.

The idea is simple: **You speak. BRAIMXLAW listens, understands, and helps you explore your options.**

---

##  About the Project

Legal information can often feel complicated, difficult to understand, or intimidating to access. Many people are unsure where to begin when facing harassment, abuse, discrimination, or other legal concerns.

BRAIMXLAW aims to bridge this gap through an approachable digital platform where users can describe their situations in everyday language and receive supportive, easy-to-understand preliminary guidance.

The application is being developed with a focus on accessibility, privacy, user safety, and responsible AI.

##  Key Features

###  AI Legal Assistant
- Conversational AI powered by Google's Gemini API.
- Allows users to explain concerns using natural language.
- Provides supportive responses and preliminary legal awareness.
- Designed to ask follow-up questions when additional context is needed.
- Supports English and Urdu responses.

###  Legal Awareness Library
Organized around eight important areas:

1. Domestic Violence and Abuse
2. Women's Rights and Harassment
3. Cybercrime and Online Abuse
4. Child Protection
5. Marriage and Family Rights
6. Workplace Rights
7. Human Trafficking and Forced Marriage
8. Education Rights and Bullying

###  User Safety & Accessibility
- Simple and approachable interface.
- Privacy-conscious design.
- Focus on accessible legal information.
- Planned emergency assistance and support resources.

##  Technology Stack

| Component | Technology |
|---|---|
| Android Application | Java |
| UI Development | XML |
| Development Environment | Android Studio |
| Backend | Python, FastAPI |
| AI Integration | Google Gemini API |
| Communication | REST API, JSON |
| Version Control | Git & GitHub |

##  Project Architecture

BRAIMXLAW uses a client-server architecture.

```text
        ANDROID APPLICATION
          Java + XML
               |
               | HTTP / JSON
               |
               v
        PYTHON BACKEND
             FastAPI
               |
               v
          GEMINI API
               |
               v
       AI-GENERATED RESPONSE
               |
               v
        ANDROID CHAT UI
```

The API key is stored on the backend rather than inside the Android application.

##  Application Screens

The application is being developed with a dark interface and a distinctive visual identity.

Planned application sections include:

- Welcome Screen
- Home Dashboard
- Legal Library
- AI Assistant
- Get Help
- My Space
- Complaint Assistant

*Screenshots will be added as development progresses.*

## ⚙️ Getting Started

### Requirements

- Android Studio
- Android SDK
- Python 3
- Google Gemini API key
- Android device or emulator

### 1. Clone the repository

```bash
git clone https://github.com/Abeera7007/BRAIMXLAW.git
```

### 2. Open the Android project

Open the cloned BRAIMXLAW folder in Android Studio and allow Gradle to synchronize.

### 3. Configure the backend

Navigate to:

```bash
cd BRAIMXLAW_Backend
```

Create and activate a virtual environment, then install the dependencies:

```bash
pip install "fastapi[standard]" google-genai python-dotenv
```

Create a `.env` file inside `BRAIMXLAW_Backend`:

```env
GEMINI_API_KEY=your_api_key_here
```

### 4. Start the backend

```bash
uvicorn main:app --host 0.0.0.0 --port 8000 --reload
```

### 5. Connect the Android application

Update the API URL in `ChatActivity.java` to use your computer's local network IP address:

```java
private static final String API_URL =
        "http://YOUR_COMPUTER_IP:8000/chat";
```

Make sure your Android device and computer are connected to the same network when testing locally.

**Important:** Never commit your `.env` file or expose your API key on GitHub.

## Development Roadmap

- [x] Android project setup
- [x] Initial application screens
- [x] Legal library interface
- [x] AI chat interface
- [x] FastAPI backend integration
- [x] Gemini API integration
- [x] Android-to-backend communication
- [ ] Verified legal information database
- [ ] Retrieval-Augmented Generation (RAG)
- [ ] Emergency support directory
- [ ] Urdu interface improvements
- [ ] Complaint and application drafting
- [ ] Privacy and security enhancements
- [ ] Final testing and deployment

##  Disclaimer

BRAIMXLAW is an educational legal-awareness project. Its AI assistant provides preliminary information and is not a substitute for a qualified lawyer or professional legal assistance.

AI-generated responses may be incomplete or inaccurate. Legal information must be verified against reliable official sources before being relied upon.

The application does not determine guilt, guarantee legal outcomes, or provide legal representation.

##  Project Vision

The long-term vision of BRAIMXLAW is to make legal awareness more approachable through technology.

It is not just about providing information. It is about creating a space where people can express their concerns, understand possible options, and take informed next steps without feeling overwhelmed.

---

**Developed with purpose. Built with technology. Designed to make legal awareness accessible.**

*BRAIMXLAW — Because knowing your rights matters.*
