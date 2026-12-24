const statusText = document.getElementById("status");

async function loadProfile() {
    try {
        // redirect: "manual" -> login nahi hai to Google par redirect follow nahi karega
        const res = await fetch("/profile", { redirect: "manual" });

        if (res.type === "opaqueredirect" || res.status === 401) {
            statusText.textContent = "Aap logged in nahi ho.";
            document.getElementById("login").hidden = false;
            return;
        }
        if (!res.ok) throw new Error("Server error " + res.status);

        const user = await res.json();
        for (const key of ["name", "email", "provider", "internalUserId", "subject"]) {
            document.getElementById(key).textContent = user[key] ?? "-";
        }
        statusText.textContent = "Login successful.";
        document.getElementById("profile").hidden = false;
        welcome(user);
    } catch (err) {
        statusText.textContent = "Profile load nahi hua: " + err.message;
    }
}

loadProfile();

const dialog = document.getElementById("flowDialog");
dialog.querySelectorAll("li").forEach((li, i) => li.style.setProperty("--i", i));
document.getElementById("openFlow").onclick = () => dialog.showModal();
document.getElementById("closeFlow").onclick = () => dialog.close();

// Login ke baad welcome animation
function welcome(user) {
    const first = (user.name || "there").split(" ")[0];
    const avatar = document.getElementById("avatar");
    avatar.querySelector("span").textContent = first[0].toUpperCase();
    avatar.hidden = false;
    document.querySelector(".flow").hidden = true;
    document.body.classList.add("logged-in");

    const title = document.querySelector("h1");
    title.textContent = "hi, " + first;
    const dot = document.createElement("b");
    dot.textContent = ".";
    title.append(dot);
    statusText.textContent = "Login successful. Aap verify ho gaye ho.";

    if (matchMedia("(prefers-reduced-motion: reduce)").matches) return;
    const colors = ["#B5006B", "#642444", "#E4E4EC", "#FFFFFF"];
    for (let i = 0; i < 90; i++) {
        const bit = document.createElement("span");
        bit.className = "confetti";
        bit.style.background = colors[i % colors.length];
        document.body.append(bit);
        const angle = Math.random() * Math.PI * 2;
        const distance = 120 + Math.random() * 380;
        const x = Math.cos(angle) * distance;
        const y = Math.sin(angle) * distance;
        bit.animate([
            { transform: "translate(0, 0) rotate(0deg)", opacity: 1 },
            { transform: `translate(${x}px, ${y}px) rotate(360deg)`, opacity: 1, offset: 0.6 },
            { transform: `translate(${x}px, ${y + 220}px) rotate(720deg)`, opacity: 0 }
        ], { duration: 1400 + Math.random() * 900, easing: "cubic-bezier(.15,.7,.4,1)" })
            .onfinish = () => bit.remove();
    }
}
