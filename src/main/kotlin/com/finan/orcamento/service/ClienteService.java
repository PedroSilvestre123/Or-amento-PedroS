package com.finan.orcamento.service;

import com.finan.orcamento.model.ClienteModel;
import com.finan.orcamento.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<ClienteModel> buscarTodos() {
        return clienteRepository.findAll();
    }

    public Optional<ClienteModel> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    public ClienteModel cadastrar(ClienteModel clienteModel) {
        return clienteRepository.save(clienteModel);
    }

    public ClienteModel atualizar(ClienteModel clienteModel, Long id) {
        ClienteModel cliente = buscarPorId(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        cliente.setNome(clienteModel.getNome());
        cliente.setCpf(clienteModel.getCpf());
        return clienteRepository.save(cliente);
    }

    public void deletar(Long id) {
        clienteRepository.deleteById(id);
    }

    public List<ClienteModel> buscarClientePorNome(String nome) {
        return clienteRepository.findByNomeContaining(nome);
    }
}
