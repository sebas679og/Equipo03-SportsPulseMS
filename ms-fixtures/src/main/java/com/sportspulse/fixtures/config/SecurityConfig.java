package com.sportspulse.fixtures.config;

import com.sportspulse.fixtures.config.constants.ApiPaths;
import com.sportspulse.fixtures.exceptions.JsonWriter;
import com.sportspulse.fixtures.filters.BearerAuthenticationFilter;
import com.sportspulse.fixtures.integration.msauth.AuthClient;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Configuración de seguridad para la aplicación.
 *
 * <p>Esta clase configura los filtros de seguridad, las políticas de sesión y las reglas de
 * autorización para las solicitudes HTTP entrantes.
 */
@Configuration
@EnableMethodSecurity(securedEnabled = true)
@RequiredArgsConstructor
public class SecurityConfig {

  private final JsonWriter writer;
  private final AuthClient authClient;

  /**
   * Configura el filtro de seguridad para la aplicación.
   *
   * @param http la configuración de seguridad HTTP
   * @return el filtro de seguridad configurado
   * @throws Exception si ocurre un error al configurar la seguridad
   */
  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.csrf(AbstractHttpConfigurer::disable)
        .sessionManagement(
            session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(
            auth ->
                auth.requestMatchers(ApiPaths.Docs.SWAGGER_UI, ApiPaths.Docs.API_DOCS)
                    .permitAll()
                    .requestMatchers(HttpMethod.GET, ApiPaths.Fixtures.ACTUATOR_HEALTH)
                    .permitAll()
                    .requestMatchers(HttpMethod.GET, ApiPaths.Fixtures.FIXTURES)
                    .hasAuthority("AUTH_JWT")
                    .anyRequest()
                    .authenticated())
        .addFilterAfter(bearerAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class)
        .exceptionHandling(
            ex ->
                ex.authenticationEntryPoint(unauthorizedEntryPoint())
                    .accessDeniedHandler(accessDeniedHandler()));

    return http.build();
  }

  /**
   * Proporciona el filtro de autenticación Bearer.
   *
   * @return el filtro de autenticación Bearer
   */
  @Bean
  public BearerAuthenticationFilter bearerAuthenticationFilter() {
    return new BearerAuthenticationFilter(authClient);
  }

  /**
   * Proporciona el punto de entrada no autorizado.
   *
   * @return el punto de entrada no autorizado
   */
  @Bean
  public AuthenticationEntryPoint unauthorizedEntryPoint() {
    return (request, response, authException) ->
        writer.sendError(response, HttpStatus.UNAUTHORIZED, "Authentication required");
  }

  /**
   * Proporciona el controlador de acceso denegado.
   *
   * @return el controlador de acceso denegado
   */
  @Bean
  public AccessDeniedHandler accessDeniedHandler() {
    return (request, response, ex) ->
        writer.sendError(response, HttpStatus.NOT_FOUND, "The requested resource does not exist");
  }
}
