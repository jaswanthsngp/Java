package org.example.springsecuritybasic;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Value("${spring.datasource.url}")
    private String url;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    @Value("${spring.datasource.driver-class-name}")
    private String driverClassName;

    @Bean
    // PasswordEncoder for encrypting the passwords
    public PasswordEncoder passwordEncoder() {
        // return NoOpPasswordEncoder.getInstance(); // for test
        return new BCryptPasswordEncoder(); // for prod
    }


//    @Bean
//    // in-memory user details manager - backup if database config is not ready, only for test
//    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
//        return new InMemoryUserDetailsManager();
//    }

    @Bean
    // Initialize a datasource for JDBC Auth
    public DataSource dataSource() {

        DriverManagerDataSource dataSource =
                new DriverManagerDataSource();

        dataSource.setDriverClassName(driverClassName);
        dataSource.setUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        return dataSource;
    }

    @Bean
    // using JDBC
    public UserDetailsService userDetailsService(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    }

    @Bean
    // to create users
    public CommandLineRunner createInitialUser(
            UserDetailsManager userDetailsManager,
            PasswordEncoder passwordEncoder) {

        return args -> {
            if (!userDetailsManager.userExists("admin")) {

                UserDetails user = User.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("admin123"))
                        .roles("ADMIN", "USER")
                        .build();

                userDetailsManager.createUser(user);
            }
            if (!userDetailsManager.userExists("user")) {

                UserDetails user = User.builder()
                        .username("user")
                        .password(passwordEncoder.encode("user123"))
                        .roles("USER")
                        .build();

                userDetailsManager.createUser(user);
            }
        };
    }

    @Bean
    // this is authorization
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
                        authorizationManagerRequestMatcherRegistry
                                .requestMatchers("/admin").hasRole("ADMIN")
                                .requestMatchers("/user").hasAnyRole("USER", "ADMIN")
                                .requestMatchers("/**").permitAll()
                                .anyRequest().authenticated()
                ).formLogin(Customizer.withDefaults());
        return http.build();
    }
}

