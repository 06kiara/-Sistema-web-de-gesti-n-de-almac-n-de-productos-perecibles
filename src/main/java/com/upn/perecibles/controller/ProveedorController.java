package com.upn.perecibles.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.upn.perecibles.dto.ProveedorDTO;
import com.upn.perecibles.model.Proveedor;
import com.upn.perecibles.service.ProveedorService;

@Controller
@RequestMapping("/proveedor")
public class ProveedorController {

    @Autowired
    private ProveedorService service;

    @GetMapping({"", "/", "/index", "/listar"})
    public String index(Model model) {
        List<ProveedorDTO> lista = service.listar();
        model.addAttribute("lista_proveedor", lista);
        return "proveedor/index";
    }

    @GetMapping("/ingresar")
    public String ingresar(Model model) {
        model.addAttribute("proveedor", new Proveedor());
        return "proveedor/form-proveedor";
    }

    @PostMapping("/procesar")
    public String procesar(@Validated Proveedor p) {
        service.saveProveedor(p);
        return "redirect:/proveedor/listar";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(Model model, @PathVariable("id") int id) {
        model.addAttribute("proveedor", service.getProveedor(id));
        return "proveedor/form-proveedor";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") int id, RedirectAttributes ra) {
        try {
            service.deleteProveedor(id);
        } catch (DataIntegrityViolationException e) {
            ra.addFlashAttribute("mensaje", "No se puede eliminar: el proveedor tiene lotes registrados.");
        }
        return "redirect:/proveedor/listar";
    }
}