package com.example.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.example.GlobalException.NotFoundException;
import com.example.Model.Users;
import com.example.Repository.UsersRepository;
import com.example.Security.UserPrincipal;
import com.example.Utils.ErrorMessages;

@Component
public class CustomUserDetailsService implements UserDetailsService{
	
	@Autowired private UserPrincipal principal;
	@Autowired private UsersRepository usersRepository;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		Users users = usersRepository.findByEmail(email);
		return UserPrincipal.create(users);
	}
	
	public UserDetails loadUserById(Integer id) throws UsernameNotFoundException {
		Users users = usersRepository.findById(id).orElseThrow(()-> new NotFoundException(ErrorMessages.ID_NOT_FOUND));
		return UserPrincipal.create(users);
	}

}
