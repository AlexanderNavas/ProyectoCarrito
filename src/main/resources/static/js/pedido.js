// Simula productos en el carrito
const carrito = JSON.parse(localStorage.getItem("carrito")) || [];

document.addEventListener("DOMContentLoaded", () => {
  const lista = document.getElementById("resumen-pedido");
  carrito.forEach(p => {
    const item = document.createElement("li");
    item.textContent = `${p.nombre} - Q${p.precio}`;
    lista.appendChild(item);
  });
});

async function enviarPedido() {
  const pedido = {
    usuarioId: 1, // puedes obtenerlo del login
    productos: carrito.map(p => ({ productoId: p.id, cantidad: 1 }))
  };

  const res = await fetch("/api/pedidos", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(pedido)
  });

  if (res.ok) {
    alert("Pedido creado correctamente");
    localStorage.removeItem("carrito");
  } else {
    alert("Error al crear el pedido");
  }
}
