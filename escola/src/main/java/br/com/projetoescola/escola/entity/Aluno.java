package br.com.projetoescola.escola.entity;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Aluno {
    @Id
    @GeneratedValue( strategy = GenerationType.AUTO)

    @Column(nullable = false, length = 40)
    private Integer idAluno;
    @Column(nullable = false, length = 40)
   private String nomeAluno;
   @Column(nullable = false, length = 11)
   private String telefoneAluno;
   @Column(nullable = false, length = 40)
   private String endecoAluno;
   @Column(nullable = false )
   private String rmAluno;
   @Column(nullable = false, length = 11)
   private String cpfsString;
}
