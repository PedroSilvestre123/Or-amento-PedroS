package com.finan.orcamento.controller;

import com.finan.orcamento.model.UsuarioModel;
import com.finan.orcamento.repositories.UsuarioRepository;
import com.finan.orcamento.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private UsuarioService usuarioService;

    @ResponseBody 
    @GetMapping("/search") 
   
    public List<UsuarioModel> searchUsuarios(@RequestParam("searchTerm") String searchTerm) {
        return usuarioService.buscarPorNome(searchTerm);
    }
  @GetMapping 

    public String listarUsuarios(@RequestParam(value = "nomeUsuario", required = false) String nomeUsuario, Model model) {
        List<UsuarioModel> usuarios;

        if (nomeUsuario != null && !nomeUsuario.isEmpty()) {
            
            
            usuarios = usuarioService.buscarPorNome(nomeUsuario);
        } else {
         
            
            usuarios = usuarioService.buscarUsuario();
        }

        model.addAttribute("usuarios", usuarios); 

        model.addAttribute("nomeUsuario", nomeUsuario); 
        
        model.addAttribute("usuarioModel", new UsuarioModel()); 

        return "usuarioPage";
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)

    public ResponseEntity<UsuarioModel> cadastraUsuario(@RequestBody UsuarioModel usuarioModel) {
        UsuarioModel usuarioSalvo = usuarioService.cadastrarUsuario(usuarioModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioSalvo);
    }

  


}

