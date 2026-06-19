// ==========================================
// OFM HR ASSISTANT CHATBOT
// script.js
// ==========================================

const messageInput = document.getElementById("messageInput");
const sendBtn = document.getElementById("sendBtn");
const chatContainer = document.getElementById("chatContainer");
const typingIndicator = document.getElementById("typingIndicator");
const clearChatBtn = document.getElementById("clearChatBtn");
const themeToggleBtn = document.getElementById("themeToggleBtn");

const faqButtons = document.querySelectorAll(".faq-btn");

// ==========================================
// INITIALIZATION
// ==========================================

window.onload = () => {

    loadChatHistory();
    loadTheme();

};

// ==========================================
// SEND MESSAGE
// ==========================================

sendBtn.addEventListener("click", sendMessage);

messageInput.addEventListener("keypress", function (event) {

    if (event.key === "Enter") {
        sendMessage();
    }

});

async function sendMessage() {

    const message = messageInput.value.trim();

    if (message === "") {
        return;
    }

    addUserMessage(message);

    messageInput.value = "";

    showTyping();

    try {

        const response = await fetch("/api/chat", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({
                message: message
            })

        });

        const data = await response.json();

        hideTyping();

        addBotMessage(
            data.response,
            data.category,
            data.timestamp
        );

        saveChatHistory();

    } catch (error) {

        hideTyping();

        addBotMessage(
            "Unable to connect to HR system. Please try again later.",
            "Error",
            getCurrentTime()
        );

        console.error(error);
    }
}

// ==========================================
// USER MESSAGE
// ==========================================

function addUserMessage(message) {

    const wrapper = document.createElement("div");

    wrapper.className = "user-message";

    wrapper.innerHTML = `
        <div class="message-content">
            ${message}
        </div>

        <div class="timestamp">
            ${getCurrentTime()}
        </div>
    `;

    chatContainer.appendChild(wrapper);

    scrollToBottom();
}

// ==========================================
// BOT MESSAGE
// ==========================================

function addBotMessage(message, category, timestamp) {

    const wrapper = document.createElement("div");

    wrapper.className = "bot-message";

    wrapper.innerHTML = `
        <div class="message-content">
            <strong>${category}</strong><br><br>
            ${message}
        </div>

        <div class="timestamp">
            ${timestamp}
        </div>
    `;

    chatContainer.appendChild(wrapper);

    scrollToBottom();
}

// ==========================================
// TYPING EFFECT
// ==========================================

function showTyping() {

    typingIndicator.classList.remove("hidden");

}

function hideTyping() {

    typingIndicator.classList.add("hidden");

}

// ==========================================
// FAQ BUTTONS
// ==========================================

faqButtons.forEach(button => {

    button.addEventListener("click", () => {

        messageInput.value = button.innerText;

        sendMessage();

    });

});

// ==========================================
// CLEAR CHAT
// ==========================================

clearChatBtn.addEventListener("click", () => {

    if (!confirm("Clear all chat history?")) {
        return;
    }

    chatContainer.innerHTML = "";

    localStorage.removeItem("hr_chat_history");
});

// ==========================================
// CHAT HISTORY
// ==========================================

function saveChatHistory() {

    localStorage.setItem(
        "hr_chat_history",
        chatContainer.innerHTML
    );
}

function loadChatHistory() {

    const history =
        localStorage.getItem("hr_chat_history");

    if (history) {

        chatContainer.innerHTML = history;
    }
}

// ==========================================
// DARK MODE
// ==========================================

themeToggleBtn.addEventListener("click", () => {

    document.body.classList.toggle("dark");

    const darkEnabled =
        document.body.classList.contains("dark");

    localStorage.setItem(
        "darkMode",
        darkEnabled
    );

    themeToggleBtn.innerHTML =
        darkEnabled
            ? "☀ Light Mode"
            : "🌙 Dark Mode";
});

function loadTheme() {

    const darkMode =
        localStorage.getItem("darkMode");

    if (darkMode === "true") {

        document.body.classList.add("dark");

        themeToggleBtn.innerHTML =
            "☀ Light Mode";
    }
}

// ==========================================
// SEARCH FAQs
// ==========================================

document
    .getElementById("searchInput")
    .addEventListener("keypress", function (event) {

        if (event.key === "Enter") {

            const searchText =
                this.value.trim();

            if (searchText.length > 0) {

                messageInput.value = searchText;

                sendMessage();
            }
        }
    });

// ==========================================
// UTILITIES
// ==========================================

function scrollToBottom() {

    chatContainer.scrollTop =
        chatContainer.scrollHeight;
}

function getCurrentTime() {

    const now = new Date();

    return now.toLocaleTimeString();
}
// ==========================================
// SIDEBAR BUTTONS
// ==========================================

/*document.getElementById("homeBtn")
    .addEventListener("click", () => {

        messageInput.value = "home";
        sendMessage();
});

document.getElementById("policiesBtn")
    .addEventListener("click", () => {

        messageInput.value =
            "Tell me about HR policies";

        sendMessage();
});

document.getElementById("leaveBtn")
    .addEventListener("click", () => {

        messageInput.value =
            "Leave information";

        sendMessage();
});

document.getElementById("benefitsBtn")
    .addEventListener("click", () => {

        messageInput.value =
            "Employee benefits";

        sendMessage();
});

document.getElementById("internBtn")
    .addEventListener("click", () => {

        messageInput.value =
            "Internship help";

        sendMessage();
});

document.getElementById("aboutBtn")
    .addEventListener("click", () => {

        addBotMessage(
            "OFM HR Assistant Chatbot\n\nVersion 1.0\n\nDeveloped as an Internship Project for Ordnance Factory Muradnagar.",
            "About",
            getCurrentTime()
        );
});*/
// ==========================================
// SIDEBAR NAVIGATION
// ==========================================

document
.getElementById("homeBtn")
.addEventListener("click", () => {

    categorySection.classList.add(
        "hidden"
    );
});

document
.getElementById("policiesBtn")
.addEventListener("click", () => {

    loadCategory(
        "Leave"
    );
});

document
.getElementById("leaveBtn")
.addEventListener("click", () => {

    loadCategory(
        "Leave"
    );
});

document
.getElementById("benefitsBtn")
.addEventListener("click", () => {

    loadCategory(
        "Provident"
    );
});

document
.getElementById("internBtn")
.addEventListener("click", () => {

    loadCategory(
        "Internship"
    );
});

document
.getElementById("aboutBtn")
.addEventListener("click", () => {

    categoryTitle.innerText =
        "About Project";

    categoryContent.innerHTML = `

        <div class="category-card">

            <div class="category-question">
                Offline HR Assistant Chatbot
            </div>

            <div class="category-answer">
                Developed using HTML, CSS,
                JavaScript, Java Spring Boot,
                and JSON Knowledge Base.

                <br><br>

                Internship Project for
                Ordnance Factory Muradnagar.
            </div>

        </div>
    `;

    categorySection.classList.remove(
        "hidden"
    );
});
// ==========================================
// CATEGORY VIEW
// ==========================================

const categorySection =
    document.getElementById("categorySection");

const categoryTitle =
    document.getElementById("categoryTitle");

const categoryContent =
    document.getElementById("categoryContent");

async function loadCategory(categoryName) {

    try {

        const response =
            await fetch("/api/faqs");

        const faqs =
            await response.json();

        const filteredFaqs =
            faqs.filter(faq =>
                faq.category
                    .toLowerCase()
                    .includes(
                        categoryName.toLowerCase()
                    )
            );

        categoryTitle.innerText =
            categoryName;

        categoryContent.innerHTML = "";

        if(filteredFaqs.length === 0){

            categoryContent.innerHTML =
                "<p>No FAQs found.</p>";

        } else {

            filteredFaqs.forEach(faq => {

                categoryContent.innerHTML += `
                    <div class="category-card">

                        <div class="category-question">
                            ${faq.question}
                        </div>

                        <div class="category-answer">
                            ${faq.answer}
                        </div>

                    </div>
                `;
            });
        }

        categorySection.classList.remove(
            "hidden"
        );

    } catch(error){

        console.error(error);
    }
}
// ==========================================
// EXPORT CHAT HISTORY
// ==========================================

const exportChatBtn =
    document.getElementById("exportChatBtn");

exportChatBtn.addEventListener(
    "click",
    exportChatHistory
);

function exportChatHistory() {

    const messages =
        document.querySelectorAll(
            ".user-message, .bot-message"
        );

    let content = "";

    content +=
        "====================================\n";

    content +=
        "ORDNANCE FACTORY MURADNAGAR\n";

    content +=
        "HR ASSISTANT CHAT HISTORY\n";

    content +=
        "====================================\n\n";

    messages.forEach(message => {

        const text =
            message.querySelector(
                ".message-content"
            )?.innerText || "";

        const timestamp =
            message.querySelector(
                ".timestamp"
            )?.innerText || "";

        if (
            message.classList.contains(
                "user-message"
            )
        ) {

            content +=
                "USER:\n";

        } else {

            content +=
                "BOT:\n";
        }

        content += text + "\n";

        content +=
            "Time: " +
            timestamp +
            "\n\n";

        content +=
            "------------------------------------\n\n";
    });

    const blob = new Blob(
        [content],
        { type: "text/plain" }
    );

    const url =
        window.URL.createObjectURL(blob);

    const a =
        document.createElement("a");

    a.href = url;

    a.download =
        "OFM_HR_Chat_History.txt";

    document.body.appendChild(a);

    a.click();

    document.body.removeChild(a);

window.URL.revokeObjectURL(url);

addBotMessage(
    "Chat history exported successfully.",
    "System",
    getCurrentTime()
);

saveChatHistory();
}