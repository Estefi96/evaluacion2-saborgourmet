package cl.evaluacion2.controller;

import cl.evaluacion2.model.Cliente;
import cl.evaluacion2.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping({"/clientes"})
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public String clientes(Model model) {
        List<Cliente> clientes = clienteService.findAll();

        model.addAttribute("title", "Listado de Clientes");
        model.addAttribute("clientes", clientes);

        return "cliente/list";
    }

    @GetMapping("{id}")
    public String clienteById(@PathVariable Long id, Model model) {
        Cliente cliente = this.clienteService.findById(id);
        String title = "Cliente " + cliente.getNombre() + " " + cliente.getApellido();

        model.addAttribute("titulo", title);
        model.addAttribute("cliente", cliente);

        return "cliente/index";
    }

    @GetMapping("/new")
    public String nuevoCliente(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "cliente/create";
    }

    @PostMapping({"/create"})
    public String crearCliente(Cliente cliente, RedirectAttributes redirectAttributes) {
        this.clienteService.save(cliente);
        return "redirect:/clientes";
    }

    @GetMapping({"/delete/{id}"})
    public String deleteCliente(@PathVariable Long id) {
        this.clienteService.delete(id);
        return "redirect:/clientes";
    }
}
