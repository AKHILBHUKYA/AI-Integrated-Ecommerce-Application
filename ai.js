const aiContainer = document.getElementById("ai-container");

function loadAIRecommendations() {

    const recommendations = products.slice(0, 2);

    recommendations.forEach(product => {

        aiContainer.innerHTML += `

        <div class="product-card">

            <img src="${product.image}">

            <div class="product-info">
                <h3>${product.name}</h3>
                <p>AI Recommended</p>
            </div>

        </div>
        `;
    });
}

loadAIRecommendations();