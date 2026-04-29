package com.gopi.user_service.service.impl;

import com.gopi.user_service.dto.UserRequest;
import com.gopi.user_service.entity.User;
import com.gopi.user_service.repository.UserRepository;
import com.gopi.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j

public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RedisTemplate<String, Object> redisTemplate;
    private static final String USER_CACHE_KEY = "user:";
    // user:1, user:2, user:3 etc
    @Override
    public User registerUser(UserRequest request) {
        log.info("Registering user with email: {}", request.getEmail());


        if (userRepository.existsByEmail(request.getEmail())) {
            log.error("Email already exists: {}", request.getEmail());
            throw new RuntimeException("Email already exists: " + request.getEmail());
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setPhone(request.getPhone());
        user.setCreatedAt(LocalDateTime.now().toString());

        User savedUser = userRepository.save(user);
        log.info("User registered successfully with id: {}", savedUser.getId());

        // Save to Redis after saving to MySQL
        String cacheKey = USER_CACHE_KEY + savedUser.getId();
        redisTemplate.opsForValue().set(
                cacheKey,      // key = "user:1"
                savedUser,     // value = User object (stored as JSON)
                10,            // expire after 10
                TimeUnit.MINUTES  // minutes
        );
        log.info("User cached in Redis with key: {}", cacheKey);


        return savedUser;
    }

    @Override
    public User getUserById(Long id) {
        String cacheKey = USER_CACHE_KEY + id; //user:1

        // Check Redis first

        User cachedUser = (User) redisTemplate.opsForValue().get(cacheKey);

        if (cachedUser != null) {
            // Cache HIT
            log.info("Cache HIT for key: {} — returning from Redis", cacheKey);
            return cachedUser;
        }

        //Cache MISS — go to MySQL
        log.info("Cache MISS for key: {} — fetching from MySQL", cacheKey);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));


        // Save in Redis for next time
        redisTemplate.opsForValue().set(
                cacheKey,
                user,
                10,
                TimeUnit.MINUTES
        );
        log.info("User saved in Redis with key: {}", cacheKey);

        return user;
    }

    @Override
    public List<User> getAllUsers() {
        log.info("Fetching all users");
        return userRepository.findAll();
    }
}
