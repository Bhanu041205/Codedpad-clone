package com.example.myapp.controller;

import com.example.myapp.model.Pad;
import com.example.myapp.service.PadService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class PageController {
	private final PadService padService;

	public PageController(PadService padService) {
		this.padService = padService;
	}

	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("pads", padService.listPads());
		return "index";
	}

	@PostMapping("/pads")
	public String createPad(@RequestParam String title, @RequestParam String language) {
		Pad pad = padService.createPad(title, language, "");
		return "redirect:/pad/" + pad.getId();
	}

	@GetMapping("/pad/{id}")
	public String pad(@PathVariable String id, Model model) {
		Pad pad = padService.getPad(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		model.addAttribute("pad", pad);
		return "pad";
	}
}
