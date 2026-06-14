function signupUser() {

    const name = document.getElementById("signup-name").value;
    const email = document.getElementById("signup-email").value;
    const password = document.getElementById("signup-password").value;

    const user = {
        name,
        email,
        password
    };

    localStorage.setItem("user", JSON.stringify(user));

    alert("Signup Successful");

    window.location.href = "login.html";
}

function loginUser() {

    const email = document.getElementById("login-email").value;
    const password = document.getElementById("login-password").value;

    const savedUser = JSON.parse(localStorage.getItem("user"));

    if (
        savedUser.email === email &&
        savedUser.password === password
    ) {

        alert("Login Successful");

        window.location.href = "index.html";

    } else {

        alert("Invalid Credentials");
    }
}