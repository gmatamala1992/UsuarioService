package com.usuario.usuarioservice.repository;

import com.usuario.usuarioservice.dto.RespuestaSingUp;
import com.usuario.usuarioservice.entity.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.lang.String;
import org.springframework.aot.generate.Generated;
import org.springframework.data.jpa.repository.aot.AotRepositoryFragmentSupport;
import org.springframework.data.jpa.repository.query.QueryEnhancerSelector;
import org.springframework.data.repository.core.support.RepositoryFactoryBeanSupport;

/**
 * AOT generated JPA repository implementation for {@link UsuarioRepository}.
 */
@Generated
public class UsuarioRepositoryImpl__TestContext001_AotRepository extends AotRepositoryFragmentSupport {
  private final RepositoryFactoryBeanSupport.FragmentCreationContext context;

  private final EntityManager entityManager;

  public UsuarioRepositoryImpl__TestContext001_AotRepository(EntityManager entityManager,
      RepositoryFactoryBeanSupport.FragmentCreationContext context) {
    super(QueryEnhancerSelector.DEFAULT_SELECTOR, context);
    this.entityManager = entityManager;
    this.context = context;
  }

  /**
   * AOT generated implementation of {@link UsuarioRepository#findAllResumen()}.
   */
  public RespuestaSingUp findAllResumen() {
    String queryString = "SELECT new com.usuario.usuarioservice.dto.RespuestaSingUp(u.id,u.created,u.lastLogin,u.token,u.isActive) FROM Usuario u";
    Query query = this.entityManager.createQuery(queryString);

    return (RespuestaSingUp) convertOne(query.getSingleResultOrNull(), false, RespuestaSingUp.class);
  }

  /**
   * AOT generated implementation of {@link UsuarioRepository#findByEmail(java.lang.String)}.
   */
  public Usuario findByEmail(String email) {
    String queryString = "SELECT u FROM Usuario u WHERE u.email = :email";
    Query query = this.entityManager.createQuery(queryString);
    query.setParameter("email", email);

    return (Usuario) convertOne(query.getSingleResultOrNull(), false, Usuario.class);
  }

  /**
   * AOT generated implementation of {@link UsuarioRepository#findTopByOrderByCreatedDesc()}.
   */
  public RespuestaSingUp findTopByOrderByCreatedDesc() {
    String queryString = "SELECT new com.usuario.usuarioservice.dto.RespuestaSingUp(u.id,u.created,u.lastLogin,u.token,u.isActive) FROM Usuario u WHERE u.created = (SELECT MAX(u2.created) FROM Usuario u2)";
    Query query = this.entityManager.createQuery(queryString);

    return (RespuestaSingUp) convertOne(query.getSingleResultOrNull(), false, RespuestaSingUp.class);
  }
}
