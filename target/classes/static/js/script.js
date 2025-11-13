document.getElementById("usuarioForm").addEventListener("submit", function (event) {
        event.preventDefault();
        const formData = {
            nomeUsuario: document.getElementById('nomeProduto').value, 
            cpf: document.getElementById('cpf').value,
            rg: document.getElementById('rg').value,
            nomeMae: document.getElementById('nomeMae').value
        };
        fetch('/usuarios', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json' 
            },
            body: JSON.stringify(formData) 
        })
        .then(response => {
            if (response.ok) {
                alert("Salvo com sucesso!");
                window.location.reload();
            } else {
                alert("Erro ao salvar o usuário. Status: " + response.status);
                console.error("Erro ao salvar o usuário", response);
            }
        })
        .catch(error => {
            console.error("Erro de rede ao salvar o usuário", error);
            alert("Erro de rede ao Salvar");
        });
    });