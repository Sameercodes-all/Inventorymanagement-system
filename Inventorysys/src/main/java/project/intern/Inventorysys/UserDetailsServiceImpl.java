package project.intern.Inventorysys;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import project.intern.Inventorysys.models.User;
import project.intern.Inventorysys.repository.UserRepository;
import java.util.List;
@Service
@RequiredArgsConstructor

public class UserDetailsServiceImpl implements UserDetailsService
{
    private final UserRepository userRepository;
    @Override public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException
    {
        User user = userRepository.findByEmail(email) .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
        return new org.springframework.security.core.userdetails.User( user.getEmail(), user.getPassword(), List.of(new SimpleGrantedAuthority(user.getRole())) );

    } }