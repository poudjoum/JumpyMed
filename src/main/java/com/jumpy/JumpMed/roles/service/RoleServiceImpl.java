package com.jumpy.JumpMed.roles.service;

import com.jumpy.JumpMed.exceptions.NotFoundException;
import com.jumpy.JumpMed.res.Response;
import com.jumpy.JumpMed.roles.entity.Role;
import com.jumpy.JumpMed.roles.repo.RoleRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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

        Role role=roleRepo.findById(roleRequest.getId()).
                orElseThrow(()-> new NotFoundException("Role not found"));
        role.setName(roleRequest.getName());
        Role updateRole=roleRepo.save(role);
        return  Response.<Role>builder()
                .statusCode(200).
                message("role updated successfully").
                data(updateRole).
                build();

    }

    @Override
    public Response<List<Role>> getAllRoles() {
        List<Role> roles=roleRepo.findAll();
        return Response.<List<Role>>builder()
                .statusCode(200)
                .message("Roles retrieved successfully")
                .data(roles).build();
    }

    @Override
    public Response<Role> getRoleById(long roleId) {
        return null;
    }

    @Override
    public Response<?> deleteRoleById(long roleId) {
        if(!roleRepo.existsById(roleId)){
            throw new NotFoundException("Role not found");
        }
        roleRepo.deleteById(roleId);
        return Response.builder()
                .statusCode(HttpStatus.OK.value())
                .message("Role deleted successfully")
                .build();
    }

    @Override
    public Response<Role> deleteRoleByName(String roleName) {
        return null;
    }
}
