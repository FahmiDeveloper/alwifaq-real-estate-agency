package com.alwifaq.agency.repository;

import com.alwifaq.agency.domain.Property;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Property entity.
 *
 * When extending this class, extend PropertyRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface PropertyRepository
    extends PropertyRepositoryWithBagRelationships, JpaRepository<Property, Long>, JpaSpecificationExecutor<Property> {
    @Query("select property from Property property where property.createdBy.login = ?#{authentication.name}")
    List<Property> findByCreatedByIsCurrentUser();

    default Optional<Property> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<Property> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<Property> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select property from Property property left join fetch property.city left join fetch property.district left join fetch property.createdBy",
        countQuery = "select count(property) from Property property"
    )
    Page<Property> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select property from Property property left join fetch property.city left join fetch property.district left join fetch property.createdBy"
    )
    List<Property> findAllWithToOneRelationships();

    @Query(
        "select property from Property property left join fetch property.city left join fetch property.district left join fetch property.createdBy where property.id =:id"
    )
    Optional<Property> findOneWithToOneRelationships(@Param("id") Long id);
}
