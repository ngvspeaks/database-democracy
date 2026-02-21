# Database Democracy 🗳️📉

**Database Democracy** is an AI-powered SQL Assistant that bridges the gap between natural language and structured data. It empowers non-technical users to extract deep insights from their databases by simply asking questions in plain English.

---

## 🏗️ Architecture

The system follows a streamlined flow from natural language input to interactive visualization:

```mermaid
graph TD
    User((User)) -->|English Prompt| Dashboard[Web Dashboard - Bootstrap 5]
    Dashboard -->|API Request| Controller[Spring Boot Controller]
    Controller -->|Question| Service[Query Service]
    Service -->|Question| AI[SqlAssistant - LangChain4j/Ollama]
    AI -->|Generated SQL| Service
    Service -->|Execute SQL| DB[(H2 Database)]
    DB -->|Raw Results| Service
    Service -->|Data| Controller
    Controller -->|Dynamic JSON/Text| Dashboard
    Dashboard -->|Render| Visuals[Chart.js / Text Insights]
```

---

## ✨ Key Features

- **🗣️ Natural Language to SQL**: Powered by **LangChain4j** and **Llama 3** (via Ollama). Automatically translates questions like *"What were the total sales by product?"* into valid SQL.
- **📊 Smart Visualization**: Automatically detects whether to show a plain text answer (for metrics) or a dynamic bar chart using **Chart.js** (for trends and lists).
- **⚡ Dynamic Result Handling**: A custom backend engine that adapts to any database query shape without pre-defined mapping.
- **🛡️ H2 Compatibility**: Intelligent prompt engineering ensures generated SQL avoids reserved keywords and uses correct aliases.
- **🎨 Premium UI**: A clean, modern dashboard built with **Bootstrap 5**, featuring a hero section and responsive layout.

---

## 🛠️ Tech Stack

- **Backend**: Java 21, Spring Boot 3.4
- **AI Framework**: LangChain4j
- **Database**: H2 (In-memory with `data.sql` auto-population)
- **Frontend**: HTML5, Bootstrap 5, Chart.js
- **LLM**: Ollama (Llama 3)

---

## 🚀 Getting Started

### Prerequisites

1.  **Ollama**: Install [Ollama](https://ollama.com/) and run the Llama 3 model:
    ```bash
    ollama run llama3
    ```
2.  **Java 17+**: Ensure you have JDK 17 or higher installed.
3.  **Maven**: For building and running the project.

### Installation

1.  **Clone the Repository**:
    ```bash
    git clone https://github.com/your-username/database-democracy.git
    cd database-democracy
    ```

2.  **Start the Application**:
    ```bash
    mvn spring-boot:run
    ```

3.  **Access the Dashboard**:
    Open [http://localhost:8080](http://localhost:8080) in your browser.

---

## 📂 Sample Queries

- *"What is the total sales amount?"* (Displays text)
- *"Show me sales by product"* (Displays bar chart)
- *"List all orders ordered by date"* (Displays bar chart)

---

## 🤝 Contributing

Contributions are welcome! Feel free to open an issue or submit a pull request to enhance the SQL translation accuracy or add new visualization types.

---

## 📄 License

This project is licensed under the MIT License.
