package com.techelevator.bookmark.services;

import com.techelevator.bookmark.model.AuthenticatedUser;
import com.techelevator.bookmark.model.UserCredentials;
import com.techelevator.util.BasicLogger;
import org.springframework.http.MediaType;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

/**
 * AuthenticationService is a class for managing requests made to the server REST API for user login.
 *
 * By encapsulating this logic into a separate class, it becomes easier to manage, maintain, and
 * test the interactions with the server REST API separate from the other application logic.
 **/
public class AuthenticationService {

    private final String API_BASE_URL;
    private final RestClient restClient = RestClient.create();

    /**
     * Constructor - The only outside dependency is for the base url used to access the server. Using dependency injection
     * for this value allows it to be more easily changed. It is common for this URL to change for development, testing,
     * and for live deployment.
     *
     * @param url Base URL for the server REST API
     */
    public AuthenticationService(String url) {
        this.API_BASE_URL = url;
    }

    /**
     * Sends a login request to the server REST API.
     * @param credentials user credentials
     * @return the AuthenticatedUser, or null if login failed
     */
    public AuthenticatedUser login(UserCredentials credentials) {

        AuthenticatedUser user = null;
        try {
            user = restClient.post()
                    .uri(API_BASE_URL + "login")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(credentials)
                    .retrieve()
                    .body(AuthenticatedUser.class);

        } catch (RestClientResponseException | ResourceAccessException e) {
            BasicLogger.log(e.getMessage());
        }
        return user;
    }

}
