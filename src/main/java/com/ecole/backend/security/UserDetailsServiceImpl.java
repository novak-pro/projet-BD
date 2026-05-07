package com.ecole.backend.security;

import com.ecole.backend.entity.Admin;
import com.ecole.backend.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AdminRepository adminRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé : " + username));

        String role = switch (admin.getTypeAdmin()) {
            case 0 -> "ROLE_ROOT";
            case 1 -> "ROLE_ADMIN";
            case 2 -> "ROLE_FONDATEUR";
            case 3 -> "ROLE_DIRECTEUR";
            default -> "ROLE_ADMIN";
        };

        return new User(admin.getUsername(), admin.getPassword(),
                List.of(new SimpleGrantedAuthority(role)));
    }
}
