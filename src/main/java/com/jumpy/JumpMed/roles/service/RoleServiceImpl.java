package com.jumpy.JumpMed.roles.service;

import com.jumpy.JumpMed.res.Response;
import com.jumpy.JumpMed.roles.entity.Role;
import com.jumpy.JumpMed.roles.repo.RoleRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleRepo roleRepo;
    @Override
    public Response<Role> createRole(Role roleRequest) {
        Role savedRole = roleRepo.save(roleRequest);
        return Response.<Role>builder()
                .statusCode(200)
                .message("Role saved Successfully")
                .data(savedRole).build();

    }

    @Override
    public Response<Role> updateRole(Role roleRequest) {
        return null;
    }

    @Override
    public Response<List<Role>> getAllRoles() {
        return null;
    }

    @Override
    public Response<Role> getRoleById(int roleId) {
        return null;
    }

    @Override
    public Response<?> deleteRoleById(int roleId) {
        return null;
    }

    @Override
    public Response<Role> deleteRoleByName(String roleName) {
        return null;
    }
}
