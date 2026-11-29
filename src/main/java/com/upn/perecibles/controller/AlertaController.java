package com.upn.perecibles.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.upn.perecibles.dto.AlertaDTO;
import com.upn.perecibles.service.AlertaService;

@Controller
@RequestMapping("/alerta")
public class AlertaController {

	@Autowired
	private AlertaService service;

	@GetMapping({"", "/", "/index", "/listar"})
	public String index(Model model,
			@RequestParam(name = "estado", required = false) String estado,
			@RequestParam(name = "criticidad", required = false) String criticidad) {

		List<AlertaDTO> lista = service.listar(estado, criticidad);
		model.addAttribute("lista_alerta", lista);
		model.addAttribute("f_estado", estado);
		model.addAttribute("f_criticidad", criticidad);
		return "alerta/index";

	}

	@PostMapping("/generar")
	public String generar(RedirectAttributes ra) {

		int n = service.generar();
		ra.addFlashAttribute("mensaje", n == 0
				? "Ningún lote está próximo a vencer: no hay alertas nuevas."
				: n + " alerta(s) de vencimiento generada(s).");
		return "redirect:/alerta/listar";

	}

	@GetMapping("/atender/{id}")
	public String atender(@PathVariable("id") int id, Model model) {

		model.addAttribute("alerta", service.getAlerta(id));
		return "alerta/form-atencion";

	}

	@PostMapping("/procesar")
	public String procesar(@RequestParam("id") int id, @RequestParam("accion") String accion,
			RedirectAttributes ra) {

		try {
			service.atender(id, accion);
			ra.addFlashAttribute("mensaje", "Alerta atendida.");
		} catch (IllegalArgumentException | IllegalStateException e) {
			ra.addFlashAttribute("mensaje", e.getMessage());
		}
		return "redirect:/alerta/listar";

	}

}
