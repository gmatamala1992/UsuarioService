package com.usuario.usuarioservice.services.Impl;

import com.usuario.usuarioservice.repository.UsuarioRepository;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link UsuarioServiceImpl}.
 */
@Generated
public class UsuarioServiceImpl__TestContext001_BeanDefinitions {
  /**
   * Get the bean instance supplier for 'usuarioServiceImpl'.
   */
  private static BeanInstanceSupplier<UsuarioServiceImpl> getUsuarioServiceImplInstanceSupplier() {
    return BeanInstanceSupplier.<UsuarioServiceImpl>forConstructor(UsuarioRepository.class)
            .withGenerator((registeredBean, args) -> new UsuarioServiceImpl(args.get(0)));
  }

  /**
   * Get the bean definition for 'usuarioServiceImpl'.
   */
  public static BeanDefinition getUsuarioServiceImplBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(UsuarioServiceImpl.class);
    beanDefinition.setInstanceSupplier(getUsuarioServiceImplInstanceSupplier());
    return beanDefinition;
  }
}
