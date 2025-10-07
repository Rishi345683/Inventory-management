// URL of your backend
const url = "http://localhost:8080/items/all";

async function loadProducts() {
    try {
        const response = await fetch(url);
        const items = await response.json();

        const container = document.getElementById("products");
        container.innerHTML = ""; // Clear existing items

        items.forEach(item => {
            const productDiv = document.createElement("div");
            productDiv.className = "product";

            productDiv.innerHTML = `
                <img src="${item.imageUrl}" alt="${item.name}" />
                <h3>${item.name}</h3>
                <p>Category: ${item.category}</p>
                <p>Price: ₹${item.price}</p>
                <p>Quantity: ${item.quantity}</p>
            `;

            container.appendChild(productDiv);
        });
    } catch (error) {
        console.error("Error loading products:", error);
    }
}

// Load products when page loads
window.onload = loadProducts;
