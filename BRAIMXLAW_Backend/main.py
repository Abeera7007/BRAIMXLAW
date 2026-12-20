
import os
from typing import Literal

from dotenv import load_dotenv
from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field
from google import genai

load_dotenv()

API_KEY = os.getenv("GEMINI_API_KEY")

app = FastAPI(
    title="BRAIMXLAW API",
    description="AI-powered legal awareness assistant for Pakistan",
    version="1.1.0"
)

# Gemini configuration
client = genai.Client(api_key=API_KEY) if API_KEY else None
MODEL_NAME = "gemini-3.5-flash-lite"

SYSTEM_INSTRUCTION = """
You are BRAIMXLAW, an AI-powered legal awareness assistant
designed to support women and children in Pakistan.

Your responsibilities:
1. Listen carefully to the user's concern.
2. Understand the situation without judging the user.
3. Ask neutral follow-up questions when important details are missing.
4. Explain possible legal options in simple, supportive language.
5. Respond in English or Urdu depending on the user's language.
6. Be respectful, empathetic and non-judgmental.

IMPORTANT LEGAL SAFETY RULES:
- You are not a lawyer and must not claim to provide legal representation.
- Do not invent Pakistani laws, section numbers, legal rights or helpline numbers.
- Do not claim that you checked a legal library or official source.
- The verified legal library has NOT been connected yet.
- If a legal detail cannot be verified, clearly say so.
- Do not guarantee legal outcomes or determine guilt.
- Do not pressure users to share names, addresses or identifying details.
- If someone appears to be in immediate danger, prioritize immediate safety.

For now, provide preliminary legal awareness and general guidance.
Keep answers clear, supportive and easy to understand.
"""


class ChatRequest(BaseModel):
    message: str = Field(min_length=1, max_length=4000)
    model: Literal["gemini", "braimxlaw"] = "gemini"


class ChatResponse(BaseModel):
    reply: str
    model: str


@app.get("/")
def home():
    return {
        "status": "online",
        "app": "BRAIMXLAW",
        "message": "BRAIMXLAW backend is running.",
        "available_models": ["gemini"],
        "upcoming_models": ["braimxlaw"]
    }


@app.post("/chat", response_model=ChatResponse)
def chat(request: ChatRequest):

    # Custom model is not deployed yet
    if request.model == "braimxlaw":
        raise HTTPException(
            status_code=503,
            detail="BRAIMXLAW AI is currently under development."
        )

    if not client:
        raise HTTPException(
            status_code=500,
            detail="Gemini API key is not configured."
        )

    prompt = f"""
    {SYSTEM_INSTRUCTION}

    User's concern:
    {request.message}
    """

    try:
        response = client.models.generate_content(
            model=MODEL_NAME,
            contents=prompt
        )

        reply = response.text

        if not reply:
            raise HTTPException(
                status_code=502,
                detail="The AI did not return a response."
            )

        return ChatResponse(
            reply=reply.strip(),
            model="gemini"
        )

    except HTTPException:
        raise

    except Exception:
        raise HTTPException(
            status_code=502,
            detail="Unable to get an AI response. Please try again."
        )
