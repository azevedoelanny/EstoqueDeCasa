package br.com.estoquedecasa.estoquedecasa.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "produto")
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private Double  quantidade;
    private LocalDate validade;
    @ManyToOne(cascade = CascadeType.PERSIST)
    private TipoProduto tipo;
    @ManyToOne(cascade = CascadeType.PERSIST)
    private Marca marca;

    @Getter
    @Setter
    @Entity
    @Table(name = "tipo")
    public static class Tipo {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String nome;
        private Double  quantidade;
        private LocalDate validade;
        @ManyToOne(cascade = CascadeType.PERSIST)
        private TipoProduto tipo;
        @ManyToOne(cascade = CascadeType.PERSIST)
        private Marca marca;
    }
}
