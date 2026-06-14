async function loadDashboard() {

    const response = await fetch(

    "http://localhost:8080/api/dashboard"

    );

    const data = await response.json();

    document.getElementById("revenue")
    .innerText = "₹" + data.revenue;

    document.getElementById("orders")
    .innerText = data.orders;

    document.getElementById("users")
    .innerText = data.users;
}

loadDashboard();