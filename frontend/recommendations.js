async function loadRecommendations() {

    const response = await fetch(

    "http://localhost:8080/api/recommend"

    );

    const products = await response.json();

    const container =
    document.getElementById(
            "recommendations-container"
    );

    products.forEach(product => {

        container.innerHTML += `

        <div class="recommend-card">

            <h2>${product}</h2>

        </div>
        `;
    });
}

loadRecommendations();