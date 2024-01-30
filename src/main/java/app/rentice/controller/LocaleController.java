package app.rentice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.rentice.service.LocaleService;

@RestController
@RequestMapping("/locale")
public class LocaleController {
	
	@Autowired
	private LocaleService localeService;
	
	@GetMapping("/language/{message}")
	public String testText(@PathVariable("message") String message) {
		return localeService.showTranslateMessage(message);
	}
}
