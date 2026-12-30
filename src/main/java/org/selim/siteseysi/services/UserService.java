package org.selim.siteseysi.services;

import org.selim.siteseysi.User;
import org.selim.siteseysi.repositories.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> showUsers(){
        return repository.findAll();
    }
    public User createUser(User user){
            if (user==null){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
            }
        return repository.save(user);
    }
    public User updateUser(int id, User user){
            if (user==null){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
            }
            User existingUser = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
            existingUser.setName(user.getName());
            existingUser.setAge(user.getAge());

            return repository.save(existingUser);
    }
    public void deleteUser(int id){
        if (!repository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        repository.deleteById(id);
    }

    public User getUser(int id){
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
