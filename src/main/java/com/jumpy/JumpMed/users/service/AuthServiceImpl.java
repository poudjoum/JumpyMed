package com.jumpy.JumpMed.users.service;

import com.jumpy.JumpMed.doctor.entity.Doctor;
import com.jumpy.JumpMed.doctor.repo.DoctorRepo;
import com.jumpy.JumpMed.exceptions.BadRequestException;
import com.jumpy.JumpMed.exceptions.NotFoundException;
import com.jumpy.JumpMed.notification.dto.NotificationDto;
import com.jumpy.JumpMed.notification.service.NotificationService;
import com.jumpy.JumpMed.patient.entity.Patient;
import com.jumpy.JumpMed.patient.repo.PatientRepo;
import com.jumpy.JumpMed.res.Response;
import com.jumpy.JumpMed.roles.entity.Role;
import com.jumpy.JumpMed.roles.repo.RoleRepo;
import com.jumpy.JumpMed.security.JwtService;
import com.jumpy.JumpMed.users.dto.LoginRequest;
import com.jumpy.JumpMed.users.dto.LoginResponse;
import com.jumpy.JumpMed.users.dto.PasswordResetRequest;
import com.jumpy.JumpMed.users.dto.RegistrationRequest;
import com.jumpy.JumpMed.users.entity.User;
import com.jumpy.JumpMed.users.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepo roleRepo;
    private final PatientRepo patientRepo;
    private final DoctorRepo doctorRepo;
    private final JwtService jwtService;
    private final NotificationService notificationService;
    @Value("${password.reset.link}")
    private String resetLink;
    @Value("${login.link}")
    private String loginLink;



    @Override
    public Response<String> register(RegistrationRequest request) {

        //1-check if user exists
        if(userRepo.findByEmail(request.getEmail()).isPresent()){
            throw new BadRequestException("Email already exists");
        }
        // determine the role to assign. Default to PATIENT if none are provided
        List<String> requestedRoles = (request.getRoles()!=null && !request.getRoles().isEmpty())
                ?request.getRoles().stream().map(String::toUpperCase).toList()
                :List.of("PATIENT");
        boolean isDoctor=requestedRoles.contains("DOCTOR");
        if(isDoctor &&(request.getLicenseNumber()==null ||request.getLicenseNumber().isBlank())){
            throw new BadRequestException("Licence number is required to register a doctor  ");

        }
        //-2. Load and validate role from Database
        List<Role> roles = requestedRoles.stream()
                .map(roleRepo::findByName)
                .flatMap(Optional::stream)
                .toList();
        if(roles.isEmpty()){
            throw new NotFoundException("Registration failed :Requested roles not found in database.");
        }
        /// 3- Create and save user entity
        User newUser = User.builder()
                        .email(request.getEmail())
                                .password(passwordEncoder.encode(request.getPassword()))
                                        .name(request.getName())
                                                .roles(roles)
                                                        .build();

        User savedUser = userRepo.save(newUser);
        log.info("New user registered successfully :{} with roles :{}.",savedUser.getEmail(),roles.size());
      ///4-proccess profile creation
        for(Role role : roles){
            String roleName = role.getName();
            switch (roleName){
                case "PATIENT":
                    createPatientProfile(savedUser);
                    log.info("Patient profile created successfully :{}",savedUser.getEmail());
                    break;
                    case "DOCTOR":
                        createDoctorProfile(request,savedUser);
                        log.info("Doctor profile created successfully :{}",savedUser.getEmail());
                        break;
                    case "ADMIN":
                        log.info("Admin profile created successfully :{}",savedUser.getEmail());
                        break;
                        default:
                            log.warn("Assigned role '{}' has no corresponding role",roleName);
            }
        }
        ///5 - Send welcome email out
        sendRegistrationEmail(request,savedUser);
        /// 6 Return success
        return Response.<String>builder()
                .statusCode(200)
                .message("Registration successfully. A welcome email has been sent to you")
                .data(savedUser.getEmail())
                .build();
    }

    @Override
    public Response<LoginResponse> login(LoginRequest request) {
        return null;
    }

    @Override
    public Response<?> forgetPassword(String email) {
        return null;
    }

    @Override
    public Response<?> updatePasswordViaResetCode(PasswordResetRequest request) {
        return null;
    }
    private void createPatientProfile(User savedUser){
        Patient patient= Patient.builder()
                .user(savedUser)
                .build();
        patientRepo.save(patient);
        log.info("Patient profile created.");
    }
    private void createDoctorProfile(RegistrationRequest request,User savedUser){
        Doctor doctor= Doctor.builder()
                .specialization(request.getSpecialization())
                .licenseNumber(request.getLicenseNumber())
                .user(savedUser)
                .build();
        doctorRepo.save(doctor);
        log.info("Doctor profile created.");
    }
    private void sendRegistrationEmail(RegistrationRequest request,User savedUser){

        NotificationDto welcomeEmail= NotificationDto.builder()
                .recipient(savedUser.getEmail())
                .subject("Welcome to JumpMed")
                .templateName("welcome")
                .message("Thank you for registering your account is ready. ")
                .templateVariables(Map.of(
                        "name",request.getName(),
                        "loginlink",loginLink
                ))
                .build();
        notificationService.sendEmail(welcomeEmail,savedUser);
    }
}
