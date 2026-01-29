package com.encomiendas.app.repositorios;

import com.encomiendas.app.entidades.RoleEntity;
import com.encomiendas.app.enums.RoleEnum;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleRepository extends CrudRepository<RoleEntity, Long> {
    List<RoleEntity> findRoleEntitiesByRoleEnumIn(List<RoleEnum> roleEnums);
}
