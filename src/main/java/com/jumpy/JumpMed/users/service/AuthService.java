package com.jumpy.JumpMed.users.service;

import com.jumpy.JumpMed.res.Response;
import com.jumpy.JumpMed.users.dto.LoginRequest;
import com.jumpy.JumpMed.users.dto.LoginResponse;
import com.jumpy.JumpMed.users.dto.PasswordResetRequest;
import com.jumpy.JumpMed.users.dto.RegistrationRequest;

public interface AuthService {
    Response<String> register(RegistrationRequest request);
    Response<LoginResponse> login(LoginRequest request);
    Response<?> forgetPassword(String email);
    Response<?> updatePasswordViaResetCode(PasswordResetRequest request);

}
