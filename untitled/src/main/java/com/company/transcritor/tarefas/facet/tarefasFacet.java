package com.company.transcritor.tarefas.facet;

import com.company.transcritor.tarefas.dto.tarefasDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class tarefasFacet {
    private  static  final Map<Long, tarefasDTO> tarefas = new HashMap<>();
    public tarefasDTO criar(tarefasDTO tarefaDTO){
        Long proximoId = (long) (tarefas.keySet().size() + 1);
        tarefaDTO.setId(proximoId);
        tarefas.put(proximoId,tarefaDTO);
        return tarefaDTO;
    }

    public tarefasDTO atualizar(tarefasDTO tarefaDTO, Long tarefaId){
        tarefas.put(tarefaId,tarefaDTO);
        return tarefaDTO;
    }

    public tarefasDTO recuperar(Long tarefaId){
        return tarefas.get(tarefaId);
    }

    public List<tarefasDTO> recuperarTarefas(){
        return new ArrayList<>(tarefas.values());
    }

    public String delete(Long tarefaId){
        tarefas.remove(tarefaId);
        return "excluido";
    }

}
