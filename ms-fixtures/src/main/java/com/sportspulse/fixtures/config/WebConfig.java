package com.sportspulse.fixtures.config;

import com.sportspulse.fixtures.utils.Status;
import java.util.Arrays;
import java.util.Locale;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuración de Web MVC para la aplicación.
 *
 * <p>Esta clase se encarga de registrar convertidores y formateadores personalizados para la
 * aplicación.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

  /**
   * Agrega convertidores y formateadores a la configuración de Spring.
   *
   * @param registry el registro de formateadores de Spring
   */
  @Override
  public void addFormatters(FormatterRegistry registry) {
    registry.addConverter(
        String.class,
        Status.class,
        source -> {
          try {
            return Status.valueOf(source.toUpperCase(Locale.ROOT));
          } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                "Invalid transport type: '%s'. Valid values: %s"
                    .formatted(source, Arrays.toString(Status.values())));
          }
        });
  }
}
