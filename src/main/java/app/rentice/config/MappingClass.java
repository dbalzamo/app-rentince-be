package app.rentice.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class MappingClass
{
    @Bean
    public ModelMapper getModelMapper()
    {
        return new ModelMapper();
    }
}
