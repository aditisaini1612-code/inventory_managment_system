const API = "http://localhost:8080/products";

async function addProduct() {

    const product = {

        name:
        document.getElementById("name").value,

        purchasePrice:
        parseFloat(
            document.getElementById("purchasePrice").value
        ),

        sellingPrice:
        parseFloat(
            document.getElementById("sellingPrice").value
        ),

        quantity:
        parseInt(
            document.getElementById("quantity").value
        ),

        gst:
        parseFloat(
            document.getElementById("gst").value
        )
    };

    console.log(product);

    const response = await fetch(API, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(product)
    });

    if(response.ok){

        alert("Product Added");

        clearInputs();

        loadProducts();

    } else {

        alert("Error Adding Product");
    }
}

async function loadProducts() {

    const response =
        await fetch(API);

    const products =
        await response.json();

    const table =
        document.getElementById("productTable");

    table.innerHTML = "";

    products.forEach(product => {

        let status = "";

        if(product.quantity <= 5){

            status =
            `<span class="low">
                Low Stock
            </span>`;

        } else {

            status =
            `<span class="good">
                In Stock
            </span>`;
        }

        table.innerHTML += `

        <tr>

        <td>${product.id}</td>

        <td>${product.name}</td>

        <td>₹${product.purchasePrice}</td>

        <td>₹${product.sellingPrice}</td>

        <td>${product.quantity}</td>

        <td>${product.gst}%</td>

        <td>${status}</td>

        <td>

        <button
        class="sale-btn"
        onclick="saleProduct(${product.id})">

        Sale

        </button>

        <button
        class="delete-btn"
        onclick="deleteProduct(${product.id})">

        Delete

        </button>

        </td>

        </tr>
        `;
    });

    loadReceipt();
}

async function saleProduct(id){

    const response =
        await fetch(API + "/sale/" + id, {

        method:"PUT"
    });

    if(response.ok){

        alert("Product Sold");

        loadProducts();

    } else {

        alert("Sale Failed");
    }
}

async function deleteProduct(id){

    const response =
        await fetch(API + "/" + id, {

        method:"DELETE"
    });

    if(response.ok){

        alert("Product Deleted");

        loadProducts();

    } else {

        alert("Delete Failed");
    }
}

async function loadReceipt(){

    const response =
        await fetch(API + "/receipt");

    const data =
        await response.json();

    document.getElementById("sales")
    .innerText =
    data.totalSales;

    document.getElementById("profit")
    .innerText =
    data.totalProfit;

    document.getElementById("loss")
    .innerText =
    data.totalLoss;

    document.getElementById("gstTotal")
    .innerText =
    data.totalGST;
}

function clearInputs(){

    document.getElementById("name").value = "";

    document.getElementById("purchasePrice").value = "";

    document.getElementById("sellingPrice").value = "";

    document.getElementById("quantity").value = "";

    document.getElementById("gst").value = "";
}

loadProducts();

