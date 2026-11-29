package com.upn.perecibles.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.upn.perecibles.dto.ProductoDTO;
import com.upn.perecibles.model.Producto;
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

	@GetMapping("/ingresar")
	public String ingresar(Model model) {

		Producto p = new Producto();
		p.setUmbralDias(7);
		model.addAttribute("producto", p);
		return "producto/form-producto";

	}

	@GetMapping("/modificar/{id}")
	public String modificar(Model model, @PathVariable("id") int id) {

		Producto p = service.getProducto(id);
		model.addAttribute("producto", p);
		return "producto/form-producto";

	}

	@PostMapping("/procesar")
	public String procesar(@Validated Producto p) {

		service.saveProducto(p);
		return "redirect:/producto/listar";

	}

}
