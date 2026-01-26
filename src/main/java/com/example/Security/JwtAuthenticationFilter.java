package com.example.Security;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.Service.CustomUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private static final Logger LOGGER = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

	@Autowired private JwtTokenProvider jwtTokenProvider;
	@Autowired private CustomUserDetailsService customUserDetailsService;
	
	
	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
		String path = request.getRequestURI();

		return path.startsWith("/auth/**") ||
    			path.startsWith("/v3/api-docs") ||
    			path.startsWith("/swagger-ui") || 
    			path.startsWith("/swagger-ui.html") || 
    			path.startsWith("/webjars");
	}
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {	
		
		String jwtToken = getJwtTokenFromrequest(request);
		
		if(org.springframework.util.StringUtils.hasText(jwtToken) && jwtTokenProvider.validateJwtToken(jwtToken)) {
			
			int userId = jwtTokenProvider.getUserIdFromJWT(jwtToken);
			UserDetails userDetails = customUserDetailsService.loadUserById(userId);
			UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
			authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
			
			SecurityContextHolder.getContext().setAuthentication(authenticationToken);
			
			System.err.printf("Request path: " + request.getServletPath());
			LOGGER.info("Request path: {}", request.getServletPath());
		}
		
		filterChain.doFilter(request, response);				
	}

	private String getJwtTokenFromrequest(HttpServletRequest request) {
		String header = request.getHeader("Authorization");
		if(org.springframework.util.StringUtils.hasText(header) && header.startsWith("Bearer ")) {	
			return header.substring(7);
		}
		return null;
	}

}
