package com.company.transcritor.tarefas.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value = "/jason",produces = MediaType.APPLICATION_JSON_VALUE)
public class tarefasAPI {
    @Autowired
    private tarefasFacet tarefasFacet;

    @PostMapping
    public tarefasDTO criar(tarefasDTO tarefasDTO){
        return tarefasFacet.criar(tarefasDTO);
    }
}
