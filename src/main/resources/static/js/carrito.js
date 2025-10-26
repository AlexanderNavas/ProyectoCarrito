let carrito = [];

document.addEventListener("DOMContentLoaded", async () => {
  const productos = await obtenerProductos();
  const lista = document.getElementById("lista-productos");

  productos.forEach(p => {
    const item = document.createElement("li");
    item.textContent = `${p.nombre} - Q${p.precio}`;
    const btn = document.createElement("button");
    btn.textContent = "Agregar al carrito";
    btn.onclick = () => agregarAlCarrito(p);
    item.appendChild(btn);
    lista.appendChild(item);
  });
});

function agregarAlCarrito(producto) {
  carrito.push(producto);
  renderCarrito();
}

function renderCarrito() {
  const lista = document.getElementById("carrito");
  lista.innerHTML = "";
  carrito.forEach(p => {
    const item = document.createElement("li");
    item.textContent = `${p.nombre} - Q${p.precio}`;
    lista.appendChild(item);
  });
}

function procesarPedido() {
  alert("Pedido procesado con " + carrito.length + " productos.");
  carrito = [];
  renderCarrito();
}
