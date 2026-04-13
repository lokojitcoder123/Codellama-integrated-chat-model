# 🤖 Spring AI + Ollama — CodeLlama Chat API

A lightweight REST API that integrates **Spring AI** with **Ollama** to serve local LLM-powered chat responses using the **CodeLlama** model. Ask coding questions via a simple HTTP endpoint and get intelligent answers — all running locally on your machine.

---

## ✨ Features

- 🧠 **Local LLM** — Uses Ollama to run CodeLlama locally, no cloud API keys required
- ⚡ **Spring Boot 3.5** — Built on the latest Spring Boot with Java 21
- 🔗 **Spring AI 1.1.4** — First-class AI integration via the official Spring AI framework
- 🌐 **REST API** — Simple `GET /chat` endpoint for instant responses
- 🔧 **Configurable** — Easily swap models, adjust temperature, and change ports

---

## 🛠️ Tech Stack

| Technology    | Version  | Purpose                        |
|---------------|----------|--------------------------------|
| Java          | 21       | Language runtime               |
| Spring Boot   | 3.5.13   | Application framework          |
| Spring AI     | 1.1.4    | AI/LLM integration layer       |
| Ollama        | Latest   | Local LLM inference engine     |
| CodeLlama     | Latest   | Code-focused language model    |
| Maven         | Wrapper  | Build & dependency management  |

---

## 📋 Prerequisites

Before running this project, make sure you have:

1. **Java 21** or later installed — [Download](https://adoptium.net/)
2. **Ollama** installed and running — [Download](https://ollama.com/download)
3. **CodeLlama model** pulled locally:
   ```bash
   ollama pull codellama:latest
   ```

---

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/lokojitcoder123/Codellama-integrated-chat-model.git
cd Codellama-integrated-chat-model
```

### 2. Make sure Ollama is running

```bash
ollama serve
```

### 3. Run the application

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

The server will start at **`http://127.0.0.1:8083`**.

---

## 📡 API Usage

### Chat Endpoint

```
GET /chat?q={your_question}
```

#### Example

```bash
curl "http://127.0.0.1:8083/chat?q=Write%20a%20binary%20search%20in%20Java"
```

#### Parameters

| Parameter | Type   | Required | Description                    |
|-----------|--------|----------|--------------------------------|
| `q`       | String | ✅ Yes   | The question or prompt to send |

#### Response

Returns a plain-text response from the CodeLlama model.

---

## ⚙️ Configuration

Edit `src/main/resources/application.properties` to customize:

```properties
# Server
server.port=${SERVER_PORT:8083}

# Ollama connection
spring.ai.ollama.base-url=http://localhost:11434

# Model settings
spring.ai.ollama.chat.options.model=codellama:latest
spring.ai.ollama.chat.options.temperature=0.7
```

### Switching Models

You can use any Ollama-supported model by changing the `model` property:

```properties
# Examples
spring.ai.ollama.chat.options.model=llama3:latest
spring.ai.ollama.chat.options.model=mistral:latest
spring.ai.ollama.chat.options.model=deepseek-coder:latest
```

> **Note:** Run `ollama pull <model_name>` first to download the model.

---

## 📁 Project Structure

```
sprig-ai-ollama/
├── src/
│   └── main/
│       ├── java/com/spring/ollama/sprig_ai_ollama/
│       │   ├── SprigAiOllamaApplication.java    # App entry point
│       │   └── controllers/
│       │       └── ChatController.java          # REST chat endpoint
│       └── resources/
│           └── application.properties           # App configuration
├── pom.xml                                      # Maven dependencies
├── mvnw / mvnw.cmd                              # Maven wrapper
└── README.md
```

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

<p align="center">
  Built with ❤️ using <strong>Spring AI</strong> and <strong>Ollama</strong>
</p>
