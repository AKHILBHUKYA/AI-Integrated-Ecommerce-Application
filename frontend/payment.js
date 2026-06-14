async function makePayment() {

    const response = await fetch(
    "http://localhost:8080/api/payment/pay",

    {
        method:"POST"
    });

    const result = await response.text();

    alert(result);

    window.location.href = "index.html";
}