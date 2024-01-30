package app.rentice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

@Service
public class LocaleServiceImpl implements LocaleService {

	@Autowired
	private MessageSource messageSource;
	
	@Override
	public String showTranslateMessage(String message)
	{
		return messageSource.getMessage(message, null, LocaleContextHolder.getLocale()); 
	}

}
