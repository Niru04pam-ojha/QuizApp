package com.Nirupam.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.Nirupam.Dao.UserDataDao;
import com.Nirupam.util.UserData;


import java.util.List;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private final UserDataDao userDataDao;

    @Autowired
    public MyUserDetailsService(UserDataDao userDataDao) {
        this.userDataDao = userDataDao;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserData user = userDataDao.findByUsername(username);

        if (user == null) {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }

        // Convert role from UserData into GrantedAuthority
        List<SimpleGrantedAuthority> authorities =
                List.of(new SimpleGrantedAuthority(user.getRole()));

        return new User(
                user.getUsername(),
                user.getPassword(),
                authorities
        );
    }
}

