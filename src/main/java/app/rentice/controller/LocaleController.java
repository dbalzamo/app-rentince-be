package app.rentice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/locale")
public class LocaleController {

	@Autowired
	private MessageSource messageSource;	
	
	@GetMapping("/language")
	public String testText() {
		return messageSource.getMessage("benvenuto", null, LocaleContextHolder.getLocale());
	}
}
