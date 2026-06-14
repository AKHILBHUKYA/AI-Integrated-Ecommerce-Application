async function downloadInvoice(id) {

    const response = await fetch(

    `http://localhost:8080/api/invoice/${id}`

    );

    const result = await response.text();

    alert(result);
}