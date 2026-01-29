package com.encomiendas.app;

import com.encomiendas.app.entidades.PermissionEntity;
import com.encomiendas.app.entidades.RoleEntity;
import com.encomiendas.app.entidades.UserEntity;
import com.encomiendas.app.enums.RoleEnum;
import com.encomiendas.app.repositorios.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Set;

@SpringBootApplication
public class EncomiendasAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(EncomiendasAppApplication.class, args);
	}

	@Bean
	CommandLineRunner init(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			/* Create PERMISSIONS */
			PermissionEntity createPermission = PermissionEntity.builder()
					.name("CREATE")
					.build();

			PermissionEntity readPermission = PermissionEntity.builder()
					.name("READ")
					.build();

			PermissionEntity updatePermission = PermissionEntity.builder()
					.name("UPDATE")
					.build();

			PermissionEntity deletePermission = PermissionEntity.builder()
					.name("DELETE")
					.build();

			/* Create ROLES */
			RoleEntity roleAdmin = RoleEntity.builder()
					.roleEnum(RoleEnum.ADMINISTRADOR)
					.permissionList(Set.of(createPermission, readPermission, updatePermission, deletePermission))
					.build();

			RoleEntity roleAgente = RoleEntity.builder()
					.roleEnum(RoleEnum.AGENTE)
					.permissionList(Set.of(createPermission, readPermission, updatePermission))
					.build();

			RoleEntity roleOperador = RoleEntity.builder()
					.roleEnum(RoleEnum.OPERADOR_ALMACEN)
					.permissionList(Set.of(readPermission, updatePermission))
					.build();

			RoleEntity roleTransporte = RoleEntity.builder()
					.roleEnum(RoleEnum.TRANSPORTE)
					.permissionList(Set.of(readPermission))
					.build();

			RoleEntity roleCliente = RoleEntity.builder()
					.roleEnum(RoleEnum.CLIENTE)
					.permissionList(Set.of(readPermission))
					.build();

			RoleEntity roleSupervisor = RoleEntity.builder()
					.roleEnum(RoleEnum.SUPERVISOR)
					.permissionList(Set.of(readPermission))
					.build();

			/* CREATE USERS */
			UserEntity userAdmin = UserEntity.builder()
					.username("admin")
					.password(passwordEncoder.encode("admin123"))
					.isEnabled(true)
					.accountNoExpired(true)
					.accountNoLocked(true)
					.credentialNoExpired(true)
					.roles(Set.of(roleAdmin))
					.build();

			UserEntity userAgente = UserEntity.builder()
					.username("agente")
					.password(passwordEncoder.encode("agente123"))
					.isEnabled(true)
					.accountNoExpired(true)
					.accountNoLocked(true)
					.credentialNoExpired(true)
					.roles(Set.of(roleAgente))
					.build();

			if (userRepository.findUserEntityByUsername("admin").isEmpty()) {
				userRepository.saveAll(List.of(userAdmin, userAgente));
			}
		};
	}

}