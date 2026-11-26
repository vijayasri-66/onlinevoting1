package com.example.onlinevoting1;



	import org.springframework.stereotype.Service;

	@Service
	public class UserService {

	    private final UserRepository repo;

	    public UserService(UserRepository repo) {
	        this.repo = repo;
	    }

	    public User login(String email, String password) {
	        User user = repo.findByEmail(email);

	        if (user != null && user.getPassword().equals(password)) {
	            return user;
	        }
	        return null;
	    }

	    public String register(User user) {

	        if (repo.findByEmail(user.getEmail()) != null) {
	            return "EMAIL_ALREADY_EXISTS";
	        }

	        user.setRole("USER");
	        repo.save(user);

	        return "SUCCESS";
	    }
	}

