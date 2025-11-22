package cl.evaluacion2.controller;

import cl.evaluacion2.model.Cliente;
import cl.evaluacion2.model.Mesa;
import cl.evaluacion2.model.Reserva;
import cl.evaluacion2.services.ClienteService;
import cl.evaluacion2.services.MesaService;
import cl.evaluacion2.services.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping({"/reservas"})
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private MesaService mesaService;

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public String mesas(Model model) {
        List<Reserva> reservas = this.reservaService.findAll();

        model.addAttribute("titulo", "Listado de Reservas");
        model.addAttribute("reservas", reservas);

        return "reserva/list";
    }

    @GetMapping("{id}")
    public String reservaById(@PathVariable Long id, Model model) {
        Reserva reserva = this.reservaService.findById(id);
        String title = "Reserva N° " + id;

        model.addAttribute("titulo", title);
        model.addAttribute("id", id);
        model.addAttribute("reserva", reserva);

        return "reserva/index";
    }

    @GetMapping("/new")
    public String reservas(Model model){
        List<Cliente> clientes = clienteService.findAll();
        List<Mesa> mesas = mesaService.findAll();

        model.addAttribute("mesas", mesas);
        model.addAttribute("clientes", clientes);
        model.addAttribute("reserva", new Reserva());

        return "reserva/create";
    }

    @PostMapping({"/create"})
    public String crearReserva(Reserva reserva, RedirectAttributes redirectAttributes) {
        reservaService.save(reserva);
        return "redirect:/reservas";
    }

    @GetMapping({"/delete/{id}"})
    public String deleteReserva(@PathVariable Long id) {
        reservaService.delete(id);
        return "redirect:/reservas";
    }

    @GetMapping("/edit/{id}")
    public String editReserva(@PathVariable Long id, Model model) {
        Reserva reserva = reservaService.findById(id);

        reserva.setFechaReserva(LocalDate.of(2025, 11, 20));
        // o LocalDate.now()

        List<Cliente> clientes = clienteService.findAll();
        List<Mesa> mesas = mesaService.findAll();

        model.addAttribute("reserva", reserva);
        model.addAttribute("clientes", clientes);
        model.addAttribute("mesas", mesas);

        return "reserva/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateReserva(@PathVariable Long id, Reserva reserva, RedirectAttributes redirectAttributes) {
        reserva.setId(id);
        reservaService.save(reserva);
        return "redirect:/reservas";
    }
}
