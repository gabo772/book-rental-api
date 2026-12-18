package com.gabrieldev.gateway.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.context.NoOpServerSecurityContextRepository;

import reactor.core.publisher.Mono;

import static org.springframework.security.config.Customizer.withDefaults;

import java.util.Collection;
import java.util.stream.Collectors;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) throws Exception {

        return http
                .authorizeExchange(authz -> {
                    authz
                        .pathMatchers(
                        		"/authorized",
                            "/logout",
                            "/oauth2/**",
                            "/login/**"
                        ).permitAll()

                        .pathMatchers(
                            HttpMethod.GET,
                            "/api/v1.0/users",
                            "/api/v1.0/books"
                        ).permitAll()

                        .pathMatchers(
                            HttpMethod.GET,
                            "/api/v1.0/users/{id}",
                            "/api/v1.0/books/{id}"
                        ).hasAnyRole("ADMIN", "LIBRARIAN")

                        .pathMatchers(
                            "/api/v1.0/users/**",
                            "/api/v1.0/books/**"
                        ).hasRole("ADMIN")

                        .anyExchange().authenticated();
                })
                .oauth2Login(withDefaults())
                .oauth2Client(withDefaults())
                .oauth2ResourceServer(oauth2 ->
                    oauth2.jwt(jwt->jwt.jwtAuthenticationConverter(new Converter<Jwt,Mono<AbstractAuthenticationToken>>(){

						@Override
						public Mono<AbstractAuthenticationToken> convert(Jwt source) {
							// TODO Auto-generated method stub
							Collection<String> roles = source.getClaimAsStringList("roles");
							Collection<GrantedAuthority> authorities = roles.stream().map(role->new SimpleGrantedAuthority("ROLE_" + role)).collect(Collectors.toList());
							return Mono.just(new JwtAuthenticationToken(source,authorities));
						}
                    	
                    }))
                )
                .csrf(csrf -> csrf.disable())
                .build();
    }
}
