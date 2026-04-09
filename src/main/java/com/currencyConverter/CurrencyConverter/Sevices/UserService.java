package com.currencyConverter.CurrencyConverter.Sevices;

import com.currencyConverter.CurrencyConverter.DTO.LoginDTO;
import com.currencyConverter.CurrencyConverter.DTO.SignUpDTO;
import com.currencyConverter.CurrencyConverter.DTO.UserDTO;
import com.currencyConverter.CurrencyConverter.Entities.UserEntity;
import com.currencyConverter.CurrencyConverter.Repositories.UserRepository;
import org.apache.coyote.BadRequestException;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    UserService(UserRepository userRepository, ModelMapper modelMapper,PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {


        return userRepository.findByUserEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User with email "+ userEmail +" not found"));
    }

    public UserDTO signUp(SignUpDTO signUpDTO) {
        Optional<UserEntity> user = userRepository.findByUserEmail(signUpDTO.getUserEmail());

        if(user.isPresent()){
            throw new BadCredentialsException("User already exist with email "+signUpDTO.getUserEmail());
        }

        UserEntity userToSave = modelMapper.map(signUpDTO,UserEntity.class);


        userToSave.setUserPassword(passwordEncoder.encode(userToSave.getPassword()));
        UserEntity savedUser = userRepository.save(userToSave);

        return modelMapper.map(savedUser,UserDTO.class);
    }


}
