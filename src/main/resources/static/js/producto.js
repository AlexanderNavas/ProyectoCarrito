document.getElementById("form-producto").addEventListener("submit", async e => {
  e.preventDefault();
  const producto = {
    nombre: document.getElementById("nombre").value,
    descripcion: document.getElementById("descripcion").value,
    precio: parseFloat(document.getElementById("precio").value),
    stock: parseInt(document.getElementById("stock").value)
  };
  await crearProducto(producto);
  cargarProductos();
});

async function cargarProductos() {
  const productos = await obtenerProductos();
  const lista = document.getElementById("productos");
  lista.innerHTML = "";
  productos.forEach(p => {
    const item = document.createElement("li");
    item.textContent = `${p.nombre} - Q${p.precio}`;
    const btn = document.createElement("button");
    btn.textContent = "Eliminar";
    btn.onclick = async () => {
      await eliminarProducto(p.id);
      cargarProductos();
    };
    item.appendChild(btn);
    lista.appendChild(item);
  });
}

document.addEventListener("DOMContentLoaded", cargarProductos);
