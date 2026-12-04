async function login() {
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const resultDiv = document.getElementById("result");
    
    resultDiv.innerText = "Logging in...";

    try {
        // 1. طلب تسجيل الدخول للحصول على التوكن
        const response = await fetch("https://swe-journey-1.onrender.com", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ email: email, password: password })
        });

        if (!response.ok) throw new Error("Invalid credentials");

        const token = await response.text(); // هذا هو الـ JWT
        resultDiv.innerText = "Login successful! Fetching data...\n\n";

        // 2. استخدام التوكن لجلب البيانات
        const dataResponse = await fetch("https://swe-journey-1.onrender.com", {
            method: "GET",
            headers: { "Authorization": "Bearer " + token }
        });

        const users = await dataResponse.json(); // تحويل الرد إلى JSON

        // 3. عرض البيانات في الصفحة
        resultDiv.innerText += JSON.stringify(users, null, 2);

    } catch (error) {
        resultDiv.innerText = "Error: " + error.message;
    }
}