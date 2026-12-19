
const message = document.getElementById("message");
const key1 = document.getElementById("key1");
const key2 = document.getElementById("key2");
const result = document.getElementById("result");
const status = document.getElementById("status");

// ENCRYPTION
document.getElementById("encryptBtn").addEventListener("click", () => {
    processCipher("encrypt");
});

// DECRYPTION
document.getElementById("decryptBtn").addEventListener("click", () => {
    processCipher("decrypt");
});

// SEND DATA TO JAVA BACKEND
async function processCipher(action) {

    const text = message.value.trim();
    const firstKey = key1.value.trim();
    const secondKey = key2.value.trim();

    if (!text || !firstKey || !secondKey) {
        status.textContent = "Please enter your message and both keys.";
        return;
    }

    status.textContent = "Processing...";
    result.value = "";

    try {
        const response = await fetch(`/api/cipher/${action}`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                text: text,
                key1: firstKey,
                key2: secondKey
            })
        });

        if (!response.ok) {
            throw new Error("Request failed. Please try again.");
        }

        const data = await response.text();

        result.value = data;
        status.textContent = action === "encrypt"
            ? "Message encrypted successfully!"
            : "Message decrypted successfully!";

    } catch (error) {
        status.textContent = "Error: " + error.message;
    }
}

// COPY RESULT
document.getElementById("copyBtn").addEventListener("click", async () => {

    if (!result.value) {
        status.textContent = "There is no result to copy.";
        return;
    }

    try {
        await navigator.clipboard.writeText(result.value);
        status.textContent = "Result copied successfully!";
    } catch (error) {
        status.textContent = "Could not copy the result.";
    }
});
