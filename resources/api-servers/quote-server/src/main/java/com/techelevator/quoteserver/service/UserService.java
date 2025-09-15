package com.techelevator.quoteserver.service;

import com.techelevator.quoteserver.dao.UserDao;
import com.techelevator.quoteserver.model.User;
import org.springframework.stereotype.Component;

import java.security.Principal;

@Component
public class UserService {

	private final UserDao userDao;

	public UserService(UserDao userDao) {
		this.userDao = userDao;
	}

	public User getUserById(int userId, Principal principal) {
		User user = getUser(principal);
		if (user.getId() != userId) {
			throw new IllegalArgumentException("User ID in path does not match authenticated user ID");
		}
		return userDao.getUserById(userId);
	}

	/*
	 * Helper method to get the User object from the Principal.
	 */
	private User getUser(Principal principal) {
		if (principal == null) {
			return null;
		}
		String username = principal.getName();
		return userDao.getUserByUsername(username);
	}
}
