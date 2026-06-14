async function sendMessage() {

    const input =
    document.getElementById("user-message");

    const message = input.value;

    const chatBox =
    document.getElementById("chat-box");

    chatBox.innerHTML += `

    <div class="message">
        <strong>You:</strong> ${message}
    </div>
    `;

    const response = await fetch(

    "http://localhost:8080/api/chat",

    {
        method:"POST",

        headers:{
            "Content-Type":"text/plain"
        },

        body:message
    });

    const reply = await response.text();

    chatBox.innerHTML += `

    <div class="message">
        <strong>AI:</strong> ${reply}
    </div>
    `;

    input.value = "";
}