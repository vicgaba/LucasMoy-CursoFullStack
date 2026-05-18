// Call the dataTables jQuery plugin
$(document).ready(function() {
  // on ready
});

async function registrarUsuario() {

  let datos = {};
  datos.nombre = document.getElementById('txtNombre').value;
  datos.apellido = document.getElementById('txtApellido').value;
  datos.telefono = document.getElementById('txtTelefono').value;
  datos.email = document.getElementById('txtEmail').value;
  datos.password = document.getElementById('txtPassword').value;

  let repetirPassword = document.getElementById('txtRepetirPassword').value;

  if (datos.password !== repetirPassword) {
    alert('Las contraseñas no coinciden');
    return;
  }

  const request = await fetch('api/addUser', {
    method: 'POST',
    headers: {
      'Accept': 'application/json',
      'Content-Type': 'application/json'
    },
    body: JSON.stringify(datos)

  });
}
