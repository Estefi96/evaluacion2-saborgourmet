package cl.evaluacion2.services;

import cl.evaluacion2.model.Cliente;
import cl.evaluacion2.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> findAll(){
        return clienteRepository.findAll();
    }

    public Cliente findById(Long id){
        return clienteRepository.findById(id).orElse(null);
    }

    public Cliente save(Cliente cliente){
        return this.clienteRepository.save(cliente);
    }

    public void delete(Long id){
        this.clienteRepository.deleteById(id);
    }

}
