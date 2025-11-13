package com.finan.orcamento.model;

import com.finan.orcamento.model.enums.IcmsEstados;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name="orcamento")
@Getter 
@Setter 
public class OrcamentoModel implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private IcmsEstados icmsEstados;
    @NotNull
    @Column(name = "valor_orcamento")
    private BigDecimal valorOrcamento;
    @Column(name = "valor_icms")
    private BigDecimal valorICMS;
    @Column(name = "nome_orcamento")
    private String nomeOrcamento;

  
    @ManyToOne
    @JoinColumn(name = "cliente_id", referencedColumnName = "id")
    private ClienteModel cliente;

  
    @ManyToOne
    @JoinColumn(name = "usuario_id", referencedColumnName = "id")
    private UsuarioModel usuario;

    public OrcamentoModel() {
        this.valorOrcamento = BigDecimal.ZERO;
    }

    
    public OrcamentoModel(Long id, IcmsEstados icmsEstados, @NotNull BigDecimal valorOrcamento, BigDecimal valorICMS, String nomeOrcamento, ClienteModel cliente, UsuarioModel usuario) {
        this.id = id;
        this.cliente = cliente;
        this.valorOrcamento = valorOrcamento;
        this.nomeOrcamento = nomeOrcamento;
        this.usuario = usuario;
        this.valorICMS = valorICMS;
        this.icmsEstados = icmsEstados; 
    }

    public void calcularIcms() {
        this.valorICMS = this.icmsEstados.getStrategy().calcular(this.valorOrcamento);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
        @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrcamentoModel that = (OrcamentoModel) o;
        return Objects.equals(id, that.id);
    }
}