async function loadProducts() {

    const response = await fetch(

    "http://localhost:8080/api/admin/products"

    );

    const products = await response.json();

    const container =
    document.getElementById(
            "products-container"
    );

    container.innerHTML = "";

    products.forEach(product => {

        container.innerHTML += `

        <div class="product-card">

            <h2>${product.name}</h2>

            <p>₹${product.price}</p>

            <p>${product.category}</p>

            <button onclick="deleteProduct(${product.id})">
                Delete
            </button>

        </div>
        `;
    });
}

async function addProduct() {

    const product = {

        name:
        document.getElementById("name").value,

        price:
        document.getElementById("price").value,

        category:
        document.getElementById("category").value,

        description:"Premium Product",

        imageUrl:"sample.jpg",

        stock:10
    };

    await fetch(

    "http://localhost:8080/api/admin/products",

    {
        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify(product)
    });

    loadProducts();
}

async function deleteProduct(id) {

    await fetch(

    `http://localhost:8080/api/admin/products/${id}`,

    {
        method:"DELETE"
    });

    loadProducts();
}

loadProducts();