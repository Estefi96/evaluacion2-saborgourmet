package cl.evaluacion2.controller;

import cl.evaluacion2.model.Mesa;
import cl.evaluacion2.services.MesaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping({"/mesas"})
public class MesaController {

    @Autowired
    private MesaService mesaService;

    @GetMapping
    public String mesas(Model model) {
        List<Mesa> mesas = this.mesaService.findAll();

        model.addAttribute("titulo", "Listado de Mesas");
        model.addAttribute("mesas", mesas);

        return "mesa/list";
    }

    @GetMapping("{id}")
    public String mesasById(@PathVariable Long id, Model model) {
        Mesa mesa = this.mesaService.findById(id);
        String title = "Mesa N° " + id;

        model.addAttribute("titulo", title);
        model.addAttribute("id", id);
        model.addAttribute("mesa", mesa);

        return "mesa/index";
    }

    @GetMapping("/new")
    public String nuevaMesa(Model model) {
        model.addAttribute("mesa", new Mesa());
        return "mesa/create";
    }

    @PostMapping({"/create"})
    public String crearMesa(Mesa mesa, RedirectAttributes redirectAttributes) {
      mesaService.save(mesa);
      return "redirect:/mesas";
    }

    @GetMapping({"/delete/{id}"})
    public String deleteMesa(@PathVariable Long id) {
        mesaService.delete(id);
        return "redirect:/mesas";
    }
}
