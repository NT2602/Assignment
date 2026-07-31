package com.example.demo.Security;

import com.example.demo.entity.Authority;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
        throws UsernameNotFoundException{
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: "));

        Set<GrantedAuthority> granted = new HashSet<>();

        if(user.getRoles()!= null){
            for (Role role : user.getRoles()) {
                if(role.getName() != null){
                    granted.add(new SimpleGrantedAuthority("ROLE_" + role.getName()));
                }

                if(role.getAuthorities() != null){
                    for(Authority a : role.getAuthorities()){
                        if(a != null && a.getName() != null){
                            granted.add(new SimpleGrantedAuthority(a.getName()));
                        }
                    }
                }
            }
        }
        return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), granted);
    }
}
