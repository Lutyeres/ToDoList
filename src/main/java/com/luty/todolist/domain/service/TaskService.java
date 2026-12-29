package com.luty.todolist.domain.service;

import com.luty.todolist.domain.exception.EntidadeNaoEncontradaException;
import com.luty.todolist.domain.exception.NegocioException;
import com.luty.todolist.domain.model.Task;
import com.luty.todolist.domain.repository.TaskRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@AllArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    @Transactional
    public Task create(Task task){
        task.setId(null);
        task.setStatus("ABERTA");
        return taskRepository.save(task);
    }

    public List<Task> listAllOrderByIdDesc(){
        return taskRepository.findAllByOrderByIdDesc();
    }

    public Task findTaskById(BigDecimal id){
        return taskRepository.findById(id).orElseThrow(() -> new EntidadeNaoEncontradaException("Tarefa não encontrada"));
    }

    @Transactional
    public Task update(BigDecimal id, Task task){
        Task existing = findTaskById(id);

        existing.setDescricao(task.getDescricao());
        existing.setStatus(task.getStatus());
        return existing;
    }

    @Transactional
    public void finish(BigDecimal id){
        Task task = findTaskById(id);

        if(task.getStatus() == "FINALIZADA"){
            throw new NegocioException("Está tarefa já está finalizada");
        }

        task.setStatus("FINALIZADA");
        task.setActiva(false);
    }

    @Transactional
    public void delete(BigDecimal id){
        Task task = findTaskById(id);
        taskRepository.deleteById(id);
    }
}
