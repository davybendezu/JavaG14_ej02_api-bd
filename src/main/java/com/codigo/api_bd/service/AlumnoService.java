package com.codigo.api_bd.service;

import com.codigo.api_bd.dto.AlumnoCreateRequest;
import com.codigo.api_bd.dto.AlumnoResponse;
import com.codigo.api_bd.model.Alumno;
import com.codigo.api_bd.repository.AlumnoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AlumnoService {
    private final AlumnoRepository repository;

    public AlumnoService(AlumnoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public AlumnoResponse crear(AlumnoCreateRequest request){
        Alumno a = new Alumno(request.nombre(),request.edad());
        Alumno saved = repository.save(a);

        return new AlumnoResponse(saved.getId(),saved.getNombre(),saved.getEdad());
    }

    @Transactional(readOnly = true)
    public AlumnoResponse consultar(java.util.UUID id){
        Alumno a = repository.findById(id)
                .orElseThrow();
        return new AlumnoResponse(a.getId(), a.getNombre(), a.getEdad());
    }

    @Transactional(readOnly = true)
    public java.util.List<AlumnoResponse> listar(){
        return repository.findAll()
                .stream()
                .map(a -> new AlumnoResponse(a.getId(), a.getNombre(), a.getEdad()))
                .toList();
    }

    @Transactional
    public AlumnoResponse actualizar(java.util.UUID id, AlumnoCreateRequest request){
        Alumno a = repository.findById(id)
                .orElseThrow();
        a.setNombre(request.nombre());
        a.setEdad(request.edad());
        Alumno saved = repository.save(a);
        return new AlumnoResponse(saved.getId(), saved.getNombre(), saved.getEdad());
    }

    @Transactional
    public void eliminar(java.util.UUID id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Alumno no encontrado con id: " + id);
        }
        repository.deleteById(id);
    }
}
