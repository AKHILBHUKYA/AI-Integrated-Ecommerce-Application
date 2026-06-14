async function addProduct() {

    const name =
    document.getElementById("product-name").value;

    const price =
    document.getElementById("product-price").value;

    const product = {

        name:name,
        price:price,
        category:"Electronics",
        stock:10,
        description:"Premium Product",
        imageUrl:"sample.jpg"
    };

    const response = await fetch(
    "http://localhost:8080/api/products",

    {
        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify(product)
    });

    if(response.ok){

        alert("Product Added Successfully");
    }
}