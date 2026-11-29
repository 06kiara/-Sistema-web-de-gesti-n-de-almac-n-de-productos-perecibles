package com.upn.perecibles.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.upn.perecibles.dto.LoteDTO;
import com.upn.perecibles.model.Lote;
import com.upn.perecibles.model.Producto;
import com.upn.perecibles.model.Proveedor;
import com.upn.perecibles.service.LoteService;
import com.upn.perecibles.service.ProductoService;
import com.upn.perecibles.service.ProveedorService;

@Controller
@RequestMapping("/lote")
public class LoteController {

	@Autowired
	private LoteService service;
	@Autowired
	private ProductoService productoService;
	@Autowired
	private ProveedorService proveedorService;

	@GetMapping({"", "/", "/index", "/listar"})
	public String index(Model model) {

		List<LoteDTO> lista = service.listar();
		model.addAttribute("lista_lote", lista);
		return "lote/index";

	}

	@GetMapping("/ingresar")
	public String ingresar(Model model) {

		Lote l = new Lote();
		l.setProducto(new Producto());
		l.setProveedor(new Proveedor());
		model.addAttribute("lote", l);
		cargarCombos(model);
		return "lote/form-lote";

	}

	@PostMapping("/procesar")
	public String procesar(@Validated @ModelAttribute("lote") Lote l, BindingResult br,
			Model model, RedirectAttributes ra) {

		if (br.hasErrors()) {
			cargarCombos(model);
			return "lote/form-lote";
		}
		try {
			service.saveLote(l);
		} catch (IllegalArgumentException e) {
			model.addAttribute("error", e.getMessage());
			cargarCombos(model);
			return "lote/form-lote";
		}
		ra.addFlashAttribute("mensaje", "Lote registrado en estado RECIBIDO - PENDIENTE DE INSPECCIÓN.");
		return "redirect:/lote/listar";

	}

	@GetMapping("/aprobar/{id}")
	public String aprobar(@PathVariable("id") int id, RedirectAttributes ra) {

		try {
			service.aprobar(id);
			ra.addFlashAttribute("mensaje", "Lote pasado a inventario (VIGENTE).");
		} catch (IllegalStateException e) {
			ra.addFlashAttribute("mensaje", e.getMessage());
		}
		return "redirect:/lote/listar";

	}

	@GetMapping("/vencidos")
	public String vencidos(Model model) {

		model.addAttribute("lista_vencidos", service.listarVencidos());
		return "lote/vencidos";

	}

	@PostMapping("/bloquear")
	public String bloquear(@RequestParam(name = "ids", required = false) List<Integer> ids,
			RedirectAttributes ra) {

		if (ids == null || ids.isEmpty()) {
			ra.addFlashAttribute("mensaje", "Seleccione al menos un lote.");
			return "redirect:/lote/vencidos";
		}
		try {
			int[] r = service.bloquear(ids);
			ra.addFlashAttribute("mensaje", r[0] + " lote(s) bloqueado(s) y marcado(s) VENCIDO."
					+ (r[1] > 0 ? " " + r[1] + " ya estaba(n) VENCIDO y no se procesó(aron) de nuevo." : ""));
		} catch (IllegalStateException e) {
			ra.addFlashAttribute("mensaje", e.getMessage());
		}
		return "redirect:/lote/vencidos";

	}

	@GetMapping("/despachar/{id}")
	public String despachar(@PathVariable("id") int id, RedirectAttributes ra) {

		try {
			service.despachar(id);
			ra.addFlashAttribute("mensaje", "Despacho autorizado (simulación: aún no existe el módulo de despachos).");
		} catch (IllegalStateException e) {
			ra.addFlashAttribute("mensaje", e.getMessage());
		}
		return "redirect:/lote/listar";

	}

	private void cargarCombos(Model model) {
		model.addAttribute("productos", productoService.listar());
		model.addAttribute("proveedores", proveedorService.listar());
	}

}
