package cl.evaluacion2.services;

import cl.evaluacion2.model.Mesa;
import cl.evaluacion2.repositories.MesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MesaService {
    @Autowired
    private MesaRepository mesaRepository;

    public List<Mesa> findAll(){
        return mesaRepository.findAll();
    }

    public Mesa findById(Long id){
        return mesaRepository.findById(id).orElse(null);
    }

    public Mesa save(Mesa mesa){
        return this.mesaRepository.save(mesa);
    }

    public void delete(Long id){
        this.mesaRepository.deleteById(id);
    }
}

