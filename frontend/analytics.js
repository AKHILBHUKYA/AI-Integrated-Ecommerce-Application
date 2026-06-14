async function loadAnalytics() {

    const response = await fetch(

    "http://localhost:8080/api/analytics"

    );

    const data = await response.json();

    console.log(data);
}

loadAnalytics();