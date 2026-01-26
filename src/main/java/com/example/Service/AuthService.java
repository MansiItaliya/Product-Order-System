package com.example.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.GlobalException.UserAuthenticationException;
import com.example.Model.Users;
import com.example.Repository.UsersRepository;
import com.example.Request.AuthRequest;
import com.example.Response.AuthResponse;
import com.example.Security.JwtTokenProvider;
import com.example.Utils.ErrorMessages;
import com.example.Utils.SuccessMessages;
import com.example.Utils.Utils;

@Service
public class AuthService {
	
	@Autowired private UsersRepository usersRepository;
	@Autowired private CustomUserDetailsService customUserDetailsService;
	@Autowired private JwtTokenProvider jwtTokenProvider;
	@Autowired private PasswordEncoder passwordEncoder;

	public String register(AuthRequest authRequest) throws Exception {
		
		Users usersExist = usersRepository.findByEmail(authRequest.getEmail());
		if(usersExist != null) {
			throw new UserAuthenticationException(ErrorMessages.USER_ALREADY_REGISTERED);
		}
		
		if(authRequest.getEmail() != null && authRequest.getPassword() != null) {
			Users users = new Users();
			users.setEmail(authRequest.getEmail());
			users.setPassword(Utils.encode(authRequest.getEmail() ,authRequest.getPassword()));
			usersRepository.save(users);	
		}		
		return SuccessMessages.REGISTER_SUCCESS;
	}

	public AuthResponse login(AuthRequest authRequest) throws Exception {
		
		Users usersExist = usersRepository.findByEmail(authRequest.getEmail());
		if(usersExist == null) {
			throw new UserAuthenticationException(ErrorMessages.EMAIL_NOT_REGISTERED);
		}
		if(!authRequest.getPassword().equals(Utils.decode(authRequest.getEmail(),usersExist.getPassword()))) {
			throw new UserAuthenticationException(ErrorMessages.INVALID_PASSWORD);
		}
		
		AuthResponse authResponse = new AuthResponse();
		authResponse=AuthResponse.getResponse(usersExist);
		authResponse.setToken(
				AuthService.getJwtToken(usersExist,customUserDetailsService,jwtTokenProvider,passwordEncoder));
		return authResponse;
	}

	private static String getJwtToken(Users users, CustomUserDetailsService customUserDetailsService,
			JwtTokenProvider jwtTokenProvider, PasswordEncoder passwordEncoder) {
		
		UserDetails userDetails=customUserDetailsService.loadUserById(users.getId());
		UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(userDetails,passwordEncoder.encode(users.getPassword()));
		
		SecurityContextHolder.getContext().setAuthentication(authenticationToken);
		return jwtTokenProvider.generateJwtToken(authenticationToken);
	}
	
	

}
