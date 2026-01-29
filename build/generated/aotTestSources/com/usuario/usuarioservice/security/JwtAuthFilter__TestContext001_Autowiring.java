package com.usuario.usuarioservice.security;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.AutowiredFieldValueResolver;
import org.springframework.beans.factory.support.RegisteredBean;

/**
 * Autowiring for {@link JwtAuthFilter}.
 */
@Generated
public class JwtAuthFilter__TestContext001_Autowiring {
  /**
   * Apply the autowiring.
   */
  public static JwtAuthFilter apply(RegisteredBean registeredBean, JwtAuthFilter instance) {
    AutowiredFieldValueResolver.forRequiredField("jwtUtil").resolveAndSet(registeredBean, instance);
    return instance;
  }
}
