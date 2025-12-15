package com.jumpy.JumpMed.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.jumpy.JumpMed.exceptions.CustomAccessDenialHandler;
import com.jumpy.JumpMed.exceptions.CustomAuthenticationEntryPoint;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityFilter {
	
	private final AuthFilter authFilter;
	private CustomAuthenticationEntryPoint customAuthenticationEntryPoint;
	private final CustomAccessDenialHandler customAccessDenialhandler;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
		httpSecurity.csrf(AbstractHttpConfigurer::disable)
		.cors(Customizer.withDefaults())
		.exceptionHandling(ex-> 
			ex.accessDeniedHandler(customAccessDenialhandler)
			 	.authenticationEntryPoint(customAuthenticationEntryPoint))
		.authorizeHttpRequests(req->
				req.requestMatchers("/swagger-ui.html","/swagger-ui/**","/v3/api-docs","/v3/api-docs/**","/api/auth/**","/api/doctors/**").permitAll()
					.anyRequest().authenticated())
		.sessionManagement(mag->
				mag.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class);
		
		return httpSecurity.build();
		
	}
	
	@Bean
	public BCryptPasswordEncoder PasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
	@Bean
	public AuthenticationManager authenticationManger(AuthenticationConfiguration authenticationConfigurer) {
	
		return authenticationConfigurer.getAuthenticationManager();
	}

}
