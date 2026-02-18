package com.OneRivet.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.OneRivet.Exceptions.UserNotFoundExeption;
import com.OneRivet.Model.Entity.User;

public class UserRepository implements RepositoryInterface<User, String> {

    private Map<String, User> usersById = new HashMap<>();
    private Map<String, User> usersByEmail = new HashMap<>();

    @Override
    public Optional<User> findById(String id) {
        return Optional.ofNullable(usersById.get(id));
    }


    public User findByEmail(String email) {
        return usersByEmail.get(email.toLowerCase());
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(usersById.values());
    }

    @Override
    public User save(User user) {

        if (usersById.containsKey(user.getUserId())) {
            throw new RuntimeException("Duplicate userId");
        }

        if (usersByEmail.containsKey(user.getEmail().toLowerCase())) {
            throw new RuntimeException("Duplicate email");
        }

        usersById.put(user.getUserId(), user);
        usersByEmail.put(user.getEmail().toLowerCase(), user);

        return user;
    }

    @Override
    public boolean delete(String userId) {

        usersById.remove(userId);
        return true;
        
    }
    
    public boolean update(String id,String email,String userName) {
    	Optional<User> userOptional = findById(id);
    	userOptional.get().setEmail(email);
    	userOptional.get().setUserName(userName);
    	return true;
        
        
    }
}
