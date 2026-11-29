package com.upn.perecibles.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.upn.perecibles.dto.ProductoDTO;
import com.upn.perecibles.service.ProductoService;

@Controller
@RequestMapping("/producto")
public class ProductoController {

	@Autowired
	private ProductoService service;

	@GetMapping({"", "/", "/index", "/listar"})
	public String index(Model model) {

		List<ProductoDTO> lista = service.listar();
		model.addAttribute("lista_producto", lista);
		return "producto/index";

	}

}
