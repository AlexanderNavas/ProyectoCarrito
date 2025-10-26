document.getElementById("form-usuario").addEventListener("submit", async e => {
  e.preventDefault();
  const usuario = {
    nombre: document.getElementById("nombre").value,
    email: document.getElementById("email").value,
    password: document.getElementById("contraseña").value,
    rol: "CLIENTE"
  };
  const res = await fetch("/api/usuarios", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(usuario)
  });
  if (res.ok) {
    alert("Usuario registrado correctamente");
  } else {
    alert("Error al registrar");
  }
});
