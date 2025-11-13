package com.finan.orcamento.controller;

import com.finan.orcamento.model.ClienteModel;
import com.finan.orcamento.model.UsuarioModel;
import com.finan.orcamento.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public String listarClientes(Model model, @RequestParam(name = "nome", required = false) String nome) {
        List<ClienteModel> listaClientes;
        if (nome != null && !nome.isBlank()) {
            listaClientes = clienteService.buscarClientePorNome(nome);
        } else {
            listaClientes = clienteService.buscarTodos();
        }
        model.addAttribute("listaClientes", listaClientes);
        model.addAttribute("cliente", new ClienteModel()); 
        model.addAttribute("nome", nome); 
        return "clientePage";
    }

    @GetMapping("/novo")
    public String mostrarFormularioNovo(Model model) {
        model.addAttribute("cliente", new ClienteModel());
        model.addAttribute("listaClientes", clienteService.buscarTodos()); 
        return "clientePage";
    }
    @PostMapping("/salvar")
    public String salvarCliente(ClienteModel cliente) {
        clienteService.cadastrar(cliente);
        return "redirect:/clientes";
    }
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        ClienteModel cliente = clienteService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("ID de cliente inválido:" + id));
        model.addAttribute("cliente", cliente);
        model.addAttribute("listaClientes", clienteService.buscarTodos());
        return "clientePage";
    }
    @PostMapping("/editar/{id}")
    public String atualizarCliente(@PathVariable Long id, ClienteModel cliente) {
        clienteService.atualizar(cliente, id);
        return "redirect:/clientes";
    }
    @GetMapping("/deletar/{id}")
    public String deletarCliente(@PathVariable Long id) {
        clienteService.deletar(id);
        return "redirect:/clientes";
    }
}
