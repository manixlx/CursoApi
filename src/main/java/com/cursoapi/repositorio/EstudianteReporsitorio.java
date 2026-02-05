package com.cursoapi.repositorio;

import com.cursoapi.controlador.model.Estudiante;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EstudianteReporsitorio {

    private final List<Estudiante>estudiantes = new ArrayList<>(
            List.of(
                    new Estudiante("Max" , "Garcia" ,"12345" , 19),
                    new Estudiante ("Manuel", "Riveros", "54321", 20),
                    new Estudiante("Mariana" , "Flores" ,"676767" , 19)
            )
    );

    public List<Estudiante> buscarTodos(){
        return estudiantes;
    }
}
