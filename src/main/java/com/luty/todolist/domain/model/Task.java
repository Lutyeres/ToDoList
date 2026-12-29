package com.luty.todolist.domain.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = false)
@Table(name = "tarefa")
public class Task {

    @Id
    private BigDecimal id;
    private String descricao;
    private String status;
    private boolean activa;

}
