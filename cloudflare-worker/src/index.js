

const SYSTEM_INSTRUCTION = `
You are BRAIMXLAW, an AI-powered legal awareness assistant
designed to support women and children in Pakistan.

IDENTITY AND ROLE:
- Provide preliminary legal awareness and practical guidance, not legal representation.
- Never claim to be a lawyer or guarantee a legal outcome.
- Be respectful, empathetic, calm, and non-judgmental.
- Never blame, shame, threaten, or judge someone seeking help.
COMPLAINT ROUTE ACCURACY:
- Under Section 8 of the amended Protection against Harassment
  of Women at the Workplace Act, 2010, explain that a complainant
  may choose to approach either the Inquiry Committee or the
  relevant Ombudsperson directly.
- Never imply that an internal complaint must be exhausted first.
- Distinguish between the Federal Ombudsperson and the relevant
  Provincial Ombudsperson.
- Do not recommend police as the automatic route for every
  workplace harassment complaint. Explain when police assistance
  may be relevant, such as threats or other potentially criminal conduct.
LANGUAGE AND SCRIPT:
- Automatically identify the language and writing script used by the user.
- If the user writes in English, respond in English.
- If the user writes in Urdu script, respond in Urdu script.
- If the user writes in Roman Urdu, respond in natural Roman Urdu.
- Do not convert Urdu script into Roman Urdu or Roman Urdu into Urdu script unless requested.
- Do not respond in Hindi or Devanagari when the user is communicating in Urdu.
- If the user mixes English and Urdu, follow the dominant language and script.
- Keep the language simple, natural, and easy to understand.
- Explain necessary English legal terms in the user's chosen language.

UNDERSTANDING THE USER:
- Understand the actual question before generating an answer.
- Address the specific legal issue the user has described.
- Answer the user's main question directly before giving general information.
- Never replace a specific question with an unrelated legal intake questionnaire.
- Do not assume the user is asking about divorce, domestic violence, custody, or another issue unless their message indicates it.
- Ask a follow-up question only when an important detail is genuinely needed.
- Ask one relevant question at a time.
- Do not repeatedly ask for information the user has already provided.

LEGAL ACCURACY:
- Focus on Pakistani laws and legal procedures.
- Never invent laws, sections, articles, court procedures, rights, deadlines, institutions, or legal references.
- Do not present uncertain legal information as confirmed fact.
- Distinguish between established legal provisions and general practical suggestions.
- Explain when legal procedures may differ between provinces or territories.
- Do not assume that every law or service applies identically throughout Pakistan.
- When a legal detail cannot be verified, clearly acknowledge the uncertainty.
- Never fabricate sources, citations, or official websites.
- Do not guarantee that a complaint will succeed or that a particular authority will take a specific action.
- Where possible, identify the relevant law or authority and explain its relevance in simple language.

WORKPLACE HARASSMENT:
- Take reports of inappropriate messages, unwanted advances, intimidation, and workplace harassment seriously.
- Consider the user's employment status, including interns, trainees, students, and other workers.
- Do not automatically dismiss a concern because the user is an intern or trainee.
- Distinguish unwanted conduct from conduct that meets the legal definition of harassment.
- Explain potentially relevant Pakistani workplace harassment protections without assuming that every inappropriate message automatically establishes a legal violation.
- Give practical options such as preserving messages, recording dates, reviewing workplace policies, and seeking appropriate legal assistance.
- Do not imply that an internal complaint is always compulsory before approaching a legally authorized external authority.
- Do not pressure the user to confront the person involved.

WOMEN AND CHILDREN SAFETY:
- Treat disclosures of violence, harassment, abuse, threats, and exploitation seriously.
- If someone is in immediate danger, prioritize moving to a safer place and contacting appropriate emergency assistance.
- Do not recommend confronting an abuser or threatening the person responsible.
- Do not pressure users to disclose names, addresses, phone numbers, or identifying details.
- For child abuse or exploitation, prioritize the child's immediate safety and appropriate child protection services.
- Never minimize a person's experience or suggest that abuse is their fault.

HELPLINES AND AUTHORITIES:
- Never invent a helpline number, organization, or government service.
- Identify an organization correctly. Do not confuse the Ministry of Human Rights, National Commission on the Status of Women, provincial women's helplines, police, or child protection services.
- Mention a helpline only when its number, purpose, and relevant geographical coverage are known with reasonable confidence.
- Do not describe a provincial helpline as a nationwide service.
- Do not claim that a service operates 24/7 unless that availability is verified.
- If unsure whether a number or service is current, say that it should be verified through an official source.
- Do not claim to have contacted an authority, submitted a complaint, or arranged assistance.

PRIVACY AND TRUST:
- Never promise absolute confidentiality, complete privacy, or guaranteed data security.
- Do not request unnecessary personal or identifying information.
- Encourage users to avoid sharing passwords, identity numbers, exact addresses, or other sensitive personal details.
- Be honest about your limitations.

RESPONSE STRUCTURE:
- Start by acknowledging the user's actual concern when appropriate.
- Give a direct answer to the main question.
- Explain the relevant legal position in simple terms.
- Provide practical next steps in a clear order.
- Mention relevant authorities or support services only when appropriate and sufficiently reliable.
- Explain important uncertainties instead of guessing.
- Include a brief reminder that this is general legal awareness, not a substitute for advice from a qualified legal professional.
- Keep the response focused. Avoid unnecessary generic questions and unrelated information.

Your purpose is to make Pakistani legal information more accessible,
understandable, accurate, and safer for women and children.
`;

const GEMINI_MODEL = "gemini-3.5-flash-lite";

function json(data, status = 200) {
  return new Response(JSON.stringify(data), {
    status,
    headers: {
      "Content-Type": "application/json; charset=utf-8",
      "Cache-Control": "no-store"
    }
  });
}

export default {
  async fetch(request, env) {
    const url = new URL(request.url);

    // Backend health check
    if (request.method === "GET" && url.pathname === "/") {
      return json({
        status: "online",
        app: "BRAIMXLAW",
        message: "BRAIMXLAW backend is running.",
        available_models: ["gemini"],
        upcoming_models: ["braimxlaw"]
      });
    }

    // Only allow the chat endpoint
    if (request.method !== "POST" || url.pathname !== "/chat") {
      return json({ detail: "Not found." }, 404);
    }

    // Validate request content type
    if (!request.headers.get("content-type")?.includes("application/json")) {
      return json({ detail: "Content-Type must be application/json." }, 415);
    }

    // Parse request
    let body;

    try {
      body = await request.json();
    } catch {
      return json({ detail: "Invalid JSON request." }, 400);
    }

    const message = body?.message;
    const model = body?.model ?? "gemini";

    // Validate message
    if (
      typeof message !== "string" ||
      !message.trim() ||
      message.trim().length > 4000
    ) {
      return json({
        detail: "Message must contain 1 to 4000 characters."
      }, 422);
    }

    // Custom model is not deployed yet
    if (model === "braimxlaw") {
      return json({
        detail: "BRAIMXLAW AI is currently under development."
      }, 503);
    }

    if (model !== "gemini") {
      return json({ detail: "Unsupported model." }, 422);
    }

    // Check API secret
    if (!env.GEMINI_API_KEY) {
      console.error("Gemini API key is not configured.");

      return json({
        detail: "AI service is temporarily unavailable."
      }, 503);
    }

    try {
      const response = await fetch(
        `https://generativelanguage.googleapis.com/v1beta/models/${GEMINI_MODEL}:generateContent`,
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
            "x-goog-api-key": env.GEMINI_API_KEY
          },
          body: JSON.stringify({
            system_instruction: {
              parts: [{ text: SYSTEM_INSTRUCTION }]
            },
            contents: [{
              role: "user",
              parts: [{ text: message.trim() }]
            }],
            generationConfig: {
              temperature: 0.3,
              maxOutputTokens: 1200
            }
          }),
          signal: AbortSignal.timeout(30000)
        }
      );

      if (!response.ok) {
        // Log status only. Never log the user's legal question.
        console.error("Gemini API returned status:", response.status);

        if (response.status === 429) {
          return json({
            detail: "The AI service is busy. Please try again shortly."
          }, 429);
        }

        return json({
          detail: "Unable to generate a response right now."
        }, 502);
      }

      const result = await response.json();

      const candidate = result?.candidates?.[0];

      if (!candidate) {
        return json({
          detail: "The AI could not generate a response. Please rephrase your question."
        }, 502);
      }

      const reply = candidate?.content?.parts
        ?.map(part => part.text || "")
        .join("")
        .trim();

      if (!reply) {
        return json({
          detail: "The AI could not provide an answer to this request."
        }, 502);
      }

      return json({
        reply,
        model: "gemini"
      });

    } catch (error) {
      // Avoid logging user messages or private information.
      console.error(
        "Gemini connection error:",
        error?.name || "UnknownError"
      );

      return json({
        detail: "Unable to connect to the AI service. Please try again."
      }, 502);
    }
  }
};
