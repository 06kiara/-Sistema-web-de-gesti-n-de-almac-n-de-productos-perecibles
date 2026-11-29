package com.upn.perecibles.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.upn.perecibles.service.BitacoraService;

@Controller
@RequestMapping("/bitacora")
public class BitacoraController {

    @Autowired
    private BitacoraService service;

    @GetMapping({"", "/", "/index", "/listar"})
    public String index(Model model) {
        model.addAttribute("lista_bitacora", service.listar());
        return "bitacora/index";
    }
}