package apigateway;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.userdetails.MapReactiveUserDetailsService;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.web.reactive.function.client.WebClient;

import api.dtos.UserDTO;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

	
//	@Bean public MapReactiveUserDetailsService userDetailsService() { 
//		UserDetails
//	  user = User.withUsername("user") .password("{noop}1234") // {noop} = noencoding 
//	  .roles("USER") .build();
	  
//	  UserDetails admin = User.withUsername("admin") .password("{noop}admin123")
//	  .roles("ADMIN") .build();
	  
//	  return new MapReactiveUserDetailsService(user, admin); 
//	  }
	 

	
	@Bean
	ReactiveUserDetailsService reactiveUserDetailsService(WebClient.Builder webClientBuilder) {

		WebClient client = webClientBuilder.baseUrl("http://localhost:8765").build();

		return user -> client.get()
				.uri(uriBuilder -> uriBuilder/* .scheme("lb").host("user-service").path("/users/user-details") */
						.path("/users/user-details").queryParam("emailAddress", user).build())
				.retrieve().bodyToMono(UserDTO.class).map(dto -> User.withUsername(dto.getEmailAddress())
						.password(dto.getPassword()).roles(dto.getRole()).build());

	}
	 

	@Bean
	public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
		http.csrf(ServerHttpSecurity.CsrfSpec::disable)
				.authorizeExchange(auth -> auth.pathMatchers("/users/user-details/**").permitAll()
						.pathMatchers("/crypto-exchange-service/exchange-rate/**").permitAll()
						.pathMatchers("/currency-exchange/exchange-rate").permitAll()
						.pathMatchers("/users/user-details/**").
						permitAll().pathMatchers("/users/**").hasAnyRole("OWNER")
						.pathMatchers("/users/create-user/**",
								"/users/update-user/**"/* , "/users/user-details/**" */).hasAnyRole("ADMIN")
						.pathMatchers("/currency-conversion/**").hasRole("USER")
						.pathMatchers("/bank-service/account-details/**").hasRole("USER")
						.pathMatchers("/bank-service/**").hasRole("ADMIN")
						.pathMatchers("/crypto-wallet/wallet-details").hasRole("USER")
						.pathMatchers("/crypto-wallet/**").hasRole("ADMIN")
						.pathMatchers("/crypto-conversion/**").hasRole("USER")
						.pathMatchers("/trade-service/**").hasRole("USER")
						
						.anyExchange().authenticated())
				.httpBasic(Customizer.withDefaults()); // enable basic auth
		return http.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return NoOpPasswordEncoder.getInstance();
	}

}
