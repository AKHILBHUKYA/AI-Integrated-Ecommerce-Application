const cartItemsContainer = document.getElementById("cart-items");

const cart = JSON.parse(localStorage.getItem("cart")) || [];

let total = 0;

cart.forEach(item => {

    total += item.price;

    cartItemsContainer.innerHTML += `

    <div class="cart-item">

        <h3>${item.name}</h3>

        <p>₹${item.price}</p>

    </div>
    `;
});

document.getElementById("total-price").innerText = total;

function checkout() {

    alert("Order Placed Successfully");
}