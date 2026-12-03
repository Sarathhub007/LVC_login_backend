package com.example.demo.service;


import com.example.demo.entity.Profile;
import com.example.demo.entity.User;
import com.example.demo.repository.ProfileRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AppService {
    private final UserRepository userRepo;
    private final ProfileRepository profileRepo;

    public AppService(UserRepository userRepo, ProfileRepository profileRepo) {
        this.userRepo = userRepo;
        this.profileRepo = profileRepo;
    }
// we get the data from the controller where it  sends the username and the password through this function
    public User authenticate(String username, String password) {
        Optional<User> userOpt = userRepo.findByUsernameOrEmail(username);
        // if the user is present in the database and the password in the databse and the password given is equal then return
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            return userOpt.get();
        }
        throw new RuntimeException("Invalid credentials");
    }

    public Profile getProfileByUserId(Long userId) {
        return profileRepo.findByUser_UserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    public Profile saveProfile(Long userId, Profile profileData) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        profileData.setUser(user);
        return profileRepo.save(profileData);
    }
}