package com.finan.orcamento.controller;

import com.finan.orcamento.model.ClienteModel; 
import com.finan.orcamento.model.OrcamentoModel;
import com.finan.orcamento.model.enums.IcmsEstados;
import com.finan.orcamento.service.ClienteService; 
import com.finan.orcamento.service.OrcamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/orcamentos-view")

public class OrcamentoPageController {

     @Autowired
    private ClienteService clienteService; 
    @Autowired
    private OrcamentoService orcamentoService;

   
    @GetMapping
    public String getOrcamentoPage(Model model) {
        List<OrcamentoModel> orçamentos = orcamentoService.buscarCadastro();
        model.addAttribute("orcamentos", orçamentos);

        List<ClienteModel> listaClientes = clienteService.buscarTodos(); 
        model.addAttribute("listaClientes", listaClientes); 
        model.addAttribute("novoOrcamento", new OrcamentoModel());

        model.addAttribute("icmsEstados", IcmsEstados.values());
        return "orcamentoPage";
    }

    @PostMapping("/salvar")
    public String salvarOrcamento(OrcamentoModel orcamento) {
        orcamentoService.cadastrarOrcamento(orcamento);
        return "redirect:/orcamentos-view"; 
    }

}