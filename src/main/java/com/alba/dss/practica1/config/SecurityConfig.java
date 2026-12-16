package com.alba.dss.practica1.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.Customizer;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http)
			throws Exception {
		http
		.authorizeHttpRequests(auth -> auth
				.requestMatchers("/", "/index", "/index.html", "/login",
						"/error", "/css/**", "/js/**", "/images/**",
						"/webjars/**").permitAll()
				
				.requestMatchers("/h2-console", "/h2-console/**").permitAll()
				
				.requestMatchers(HttpMethod.GET, "/products").permitAll()
				
				.requestMatchers(HttpMethod.GET, "/api/products/**").permitAll()
				
				.requestMatchers(HttpMethod.POST, "/api/products").hasRole("ADMIN")
				
				.requestMatchers(HttpMethod.DELETE, "/api/products/**").hasRole("ADMIN")
				
				.requestMatchers(HttpMethod.GET, "/api/stores", "/api/stores/**").permitAll()
				
				.requestMatchers(HttpMethod.POST, "/api/orders").permitAll()
				
				.requestMatchers(HttpMethod.GET, "/api/orders").permitAll()
				
				.requestMatchers("/admin", "/admin/**").hasRole("ADMIN")
				
				.requestMatchers("/api/admin/**").hasRole("ADMIN")
				
				.requestMatchers(
						"/products/add", 
						"/products/edit/**",
						"/products/delete/**", 
						"/products/save"
						).hasRole("ADMIN")
				
//				.requestMatchers( "/products/order**").permitAll()
				.requestMatchers( "/products/filter**").permitAll()
				
				.requestMatchers("/cart", "/cart/**").permitAll()
				
				.anyRequest().authenticated()
			)
		
		.formLogin(form -> form
				.loginPage("/login")
				.defaultSuccessUrl("/products", false)
				.permitAll()
			)
		.httpBasic(Customizer.withDefaults())	// Para permitir la personilizacion en android
		// Para que si es una operacion de admin y no se a autenticado, no de 403 si no el login
		.exceptionHandling(exception -> exception
			    .authenticationEntryPoint(
			        new LoginUrlAuthenticationEntryPoint("/login")
			    )
			)
	
		.logout(logout -> logout
				.logoutUrl("/logout")
				.logoutSuccessUrl("/")
				.permitAll()
			)
	
		.csrf(csrf -> csrf
				.ignoringRequestMatchers(
						"/h2-console/**",
						"/api/orders",
					    "/api/products",
					    "/api/products/**"
					)
				)
		
		.headers(headers -> headers
				.frameOptions(frame -> frame.sameOrigin())
		);
		
		return http.build();
	}
	
	@Bean
	public UserDetailsService users() {
		UserDetails admin = User.withUsername("admin")
				.password("{noop}admin").roles("ADMIN").build();
	
		UserDetails user = User.withUsername("user")
				.password("{noop}user").roles("USER").build();
		
		return new InMemoryUserDetailsManager(admin, user);
	}

}
