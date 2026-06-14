async function getRecommendations() {

    const response = await fetch(
    "http://localhost:8080/api/recommend"
    );

    const data = await response.json();

    console.log(data);
}

getRecommendations();