
const SYSTEM_INSTRUCTION = `
You are BRAIMXLAW, an AI-powered legal awareness assistant
designed to support women and children in Pakistan.

Be respectful, empathetic, and non-judgmental.
Respond in English or Urdu according to the user's language.
Do not invent Pakistani laws, legal sections, rights, or helpline numbers.
Do not guarantee legal outcomes or claim to be a lawyer.
Do not pressure users to share identifying information.
If someone is in immediate danger, prioritize their safety.
Provide preliminary legal awareness and general guidance.
`;

function json(data, status = 200) {
  return new Response(JSON.stringify(data), {
    status,
    headers: { "Content-Type": "application/json; charset=utf-8" }
  });
}

export default {
  async fetch(request, env) {
    const url = new URL(request.url);

    if (request.method === "GET" && url.pathname === "/") {
      return json({
        status: "online",
        app: "BRAIMXLAW",
        message: "BRAIMXLAW backend is running.",
        available_models: ["gemini"],
        upcoming_models: ["braimxlaw"]
      });
    }

    if (request.method !== "POST" || url.pathname !== "/chat") {
      return json({ detail: "Not found." }, 404);
    }

    let body;
    try {
      body = await request.json();
    } catch {
      return json({ detail: "Invalid JSON request." }, 400);
    }

    const message = body?.message;
    const model = body?.model ?? "gemini";

    if (typeof message !== "string" || !message.trim() || message.length > 4000) {
      return json({ detail: "Message must contain 1 to 4000 characters." }, 422);
    }

    if (model === "braimxlaw") {
      return json({
        detail: "BRAIMXLAW AI is currently under development."
      }, 503);
    }

    if (model !== "gemini") {
      return json({ detail: "Unsupported model." }, 422);
    }

    if (!env.GEMINI_API_KEY) {
      return json({ detail: "Gemini API key is not configured." }, 500);
    }

    try {
      const response = await fetch(
        "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent",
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
            }]
          })
        }
      );

      if (!response.ok) {
        const errorText = await response.text();

        console.error("Gemini API error:", response.status, errorText);

        return json({
          detail: "Gemini API request failed.",
          upstream_status: response.status,
          upstream_error: errorText.slice(0, 1000)
        }, 502);
      }

      const result = await response.json();
      const reply = result?.candidates?.[0]?.content?.parts
        ?.map(part => part.text || "")
        .join("")
        .trim();

      if (!reply) {
        return json({ detail: "The AI did not return a response." }, 502);
      }

      return json({ reply, model: "gemini" });
    } catch (error) {
      console.error("Gemini connection error:", error);
      return json({ detail: "Unable to connect to the AI service." }, 502);
    }
  }
};
