package com.cursoapi.servicio;

import com.cursoapi.controlador.model.Estudiante;
import com.cursoapi.repositorio.EstudianteReporsitorio;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EstudianteServicio {
    private final EstudianteReporsitorio estudianteReporsitorio;

    public EstudianteServicio(EstudianteReporsitorio estudianteReporsitorio){
        this.estudianteReporsitorio = estudianteReporsitorio;
    }

    public List<Estudiante> buscarTodos(){
        return estudianteReporsitorio.buscarTodos();

    }
}
