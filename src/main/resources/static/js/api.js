const API_URL = "/api/productos";

async function obtenerProductos() {
  const res = await fetch(API_URL);
  return res.json();
}

async function crearProducto(producto) {
  const res = await fetch(API_URL, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(producto)
  });
  return res.json();
}

async function eliminarProducto(id) {
  await fetch(`${API_URL}/${id}`, { method: "DELETE" });
}
