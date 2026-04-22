async function cadastrarPedido(event) {
    event.preventDefault();

    const pedido = {
        descricao: document.getElementById("descricao").value,
        valorTotal: parseFloat(document.getElementById("valor").value),
        clienteId: parseInt(document.getElementById("clienteId").value),
        dataPedido: document.getElementById("data").value
    };

    await fetch("http://localhost:8080/pedidos", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(pedido)
    });

    alert("Pedido cadastrado!");
}