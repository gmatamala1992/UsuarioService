package com.usuario.usuarioservice.security;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.InstanceSupplier;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link JwtAuthFilter}.
 */
@Generated
public class JwtAuthFilter__TestContext001_BeanDefinitions {
  /**
   * Get the bean definition for 'jwtAuthFilter'.
   */
  public static BeanDefinition getJwtAuthFilterBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(JwtAuthFilter.class);
    InstanceSupplier<JwtAuthFilter> instanceSupplier = InstanceSupplier.using(JwtAuthFilter::new);
    instanceSupplier = instanceSupplier.andThen(JwtAuthFilter__TestContext001_Autowiring::apply);
    beanDefinition.setInstanceSupplier(instanceSupplier);
    return beanDefinition;
  }
}
