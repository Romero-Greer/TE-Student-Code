package com.techelevator.quoteserver.controller;

import com.techelevator.quoteserver.exception.DaoException;
import com.techelevator.quoteserver.model.User;
import com.techelevator.quoteserver.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;

@RestController
@CrossOrigin
@PreAuthorize("isAuthenticated()")
@RequestMapping( path = "/users")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@RequestMapping(path = "/{userId}", method = RequestMethod.GET)
	public User getById(@PathVariable int userId, Principal principal) {
		User user;

		try {
			user = userService.getUserById(userId, principal);
		}
		catch (DaoException e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
		}

		return user;
	}
}
