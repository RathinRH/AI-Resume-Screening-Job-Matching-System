async function checkMatch() {
    const resumeId = document.getElementById("resumeId").value;

    if (!resumeId) {
        alert("Please enter Resume ID");
        return;
    }

    try {
        const response = await fetch(
            `http://localhost:8080/match/${resumeId}`,
            { method: "GET" }
        );

        if (!response.ok) {
            throw new Error("Backend error");
        }

        const data = await response.json();

        document.getElementById("result").textContent =
            JSON.stringify(data, null, 2);

    } catch (error) {
        console.error(error);
        alert("Backend connection failed");
    }
}
