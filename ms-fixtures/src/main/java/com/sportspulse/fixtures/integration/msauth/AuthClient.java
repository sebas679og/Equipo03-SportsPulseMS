package com.sportspulse.fixtures.integration.msauth;

import com.sportspulse.fixtures.integration.msauth.dto.UserResponse;

/** Interfaz para la autenticación de usuarios. */
public interface AuthClient {

  /**
   * Verifica si el token es válido.
   *
   * @param token el token a verificar
   * @return información del usuario si el token es válido, {@code null} en caso contrario
   */
  UserResponse isTokenValid(String token);
}
