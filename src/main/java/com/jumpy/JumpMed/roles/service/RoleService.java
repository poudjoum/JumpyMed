package com.jumpy.JumpMed.roles.service;

import com.jumpy.JumpMed.res.Response;
import com.jumpy.JumpMed.roles.entity.Role;

import java.util.List;

public interface RoleService {
    Response<Role> createRole(Role roleRequest);
    Response<Role> updateRole(Role roleRequest);
    Response<List<Role>> getAllRoles();
    Response<Role> getRoleById(long roleId);
    Response<?> deleteRoleById(long roleId);
    Response<Role> deleteRoleByName(String roleName);
}
