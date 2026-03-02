package Springprjt.demo.service;


import Springprjt.demo.models.User;
import Springprjt.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
private UserRepository userRepository;
@SuppressWarnings("null")
public User createUser(User user)
{
    return userRepository.save(user);
}
@SuppressWarnings("null")
public User getUserById(Long id){
    return userRepository.findById(id).orElseThrow(()-> new RuntimeException("Todo NotFound"));
}

}
