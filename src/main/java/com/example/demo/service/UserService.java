package com.example.demo.service;
import com.example.demo.repository.User;
import com.example.demo.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public List<User> aa() {
        return userRepository.findAll();
    }

    public User create(User user){
        Optional<User> optionalUser=userRepository.findByEmail(user.getEmail());
        if (optionalUser.isPresent()){
            throw new IllegalStateException("юзер с таким емаил ужу существует");
        }
        user.setAge(Period.between(user.getBirth(),LocalDate.now()).getYears());
        return userRepository.save(user);
    }

    public void delete(Long id) {
        Optional<User> optionalUser=userRepository.findById(id);
        if (optionalUser.isEmpty()){
            throw new IllegalStateException("юзера с таким ид не существует");
        }
        userRepository.deleteById(id);
    }
    @Transactional
    public void update(Long id, String email, String name) {
        Optional<User> optionalUser=userRepository.findById(id);
        if (optionalUser.isEmpty()){
            throw new IllegalStateException("юзера с таким ид не существует");
        }
        User user = optionalUser.get();

        if(email !=null && !email.equals(user.getEmail())){
            Optional<User> foundByEmail=userRepository.findByEmail(email);
            if (foundByEmail.isPresent()){
                throw new IllegalStateException("юзер с таким емаил ужу существует");
            }
            user.setEmail(email);
        }
        if (name!=null && !name.equals(user.getName())){
            user.setName(name);
        }
        //userRepository.save(user); // если стоит аннотация @Transactional можно не писать сохранение данных
    }
}


//List.of(
//        new User(1l, "Sergey", "ser@mail.com", LocalDate.of(1990, 1, 1), 35),
//        new User(2l, "Mary", "mary@mail.com", LocalDate.of(1991, 2, 2), 34),
//        new User(3l, "Ivan", "ivan@mail.com", LocalDate.of(1992,3,3),33)
//        );
