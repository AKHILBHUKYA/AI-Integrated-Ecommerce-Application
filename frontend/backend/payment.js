async function payNow(amount) {

    const response = await fetch(
        `http://localhost:8080/api/payment/${amount}`,
        { method: "POST" }
    );

    const order = await response.json();

    console.log(order);

    alert("Order Created: " + order.id);
}