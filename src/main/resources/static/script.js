// Cuando la página cargue, obtenemos los usuarios
document.addEventListener("DOMContentLoaded", listarUsuarios);


// LISTAR USUARIOS
function listarUsuarios() {

    fetch("/usuarios")
        .then(respuesta => respuesta.json())
        .then(usuarios => {

            const lista = document.getElementById("listaUsuarios");

            // Limpiamos la lista
            lista.innerHTML = "";

            // Si no hay usuarios
            if (usuarios.length === 0) {
                lista.innerHTML = `
                    <p class="mensaje">
                         Aún no hay usuarios registrados
                    </p>
                `;
                return;
            }

            // Mostramos cada usuario
            usuarios.forEach(usuario => {

                lista.innerHTML += `
                    <div class="usuario">
                        <h3>${usuario.nombre}</h3>
                        <p>${usuario.correo}</p>
                    </div>
                `;
            });
        })
        .catch(error => {
            console.error("Error:", error);
        });
}


// GUARDAR USUARIO
document.getElementById("formularioUsuario")
    .addEventListener("submit", function(event) {

        event.preventDefault();

        const usuario = {
            nombre: document.getElementById("nombre").value,
            correo: document.getElementById("correo").value
        };

        fetch("/usuarios", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(usuario)
        })
            .then(respuesta => respuesta.json())
            .then(() => {

                // Limpiamos el formulario
                document.getElementById("formularioUsuario").reset();

                // Actualizamos la lista
                listarUsuarios();

                alert("¡Usuario registrado correctamente! 🌸");
            })
            .catch(error => {
                console.error("Error:", error);
                alert("Ocurrió un error al registrar el usuario");
            });

    });