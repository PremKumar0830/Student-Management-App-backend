package org.example.studentmanagementandacademicrecordsystemapi.entity;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {

    private final String username;
    private final String password;
    private final boolean active;
    private final List<GrantedAuthority> authorities;
    public CustomUserDetails(StudentSignUp studentSignUp) {
        this.username = studentSignUp.getEmail();
        this.password = studentSignUp.getPassword();
        this.active = true;
        this.authorities = List.of(new SimpleGrantedAuthority("ROLE_STUDENT"));
    }

    public CustomUserDetails(Admin admin) {
        this.username = admin.getEmail();
        this.password = admin.getPassword();
        this.active = Boolean.TRUE.equals(admin.getIsActive());
        this.authorities = List.of(new SimpleGrantedAuthority("ROLE_ADMIN"));
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isEnabled() {
        return active;
    }
}