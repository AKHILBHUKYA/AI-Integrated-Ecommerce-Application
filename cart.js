let cart = [];

function addToCart(id) {

    const product = products.find(p => p.id === id);

    cart.push(product);

    document.getElementById("cart-count").innerText = cart.length;

    localStorage.setItem("cart", JSON.stringify(cart));

    alert(product.name + " added to cart");
}