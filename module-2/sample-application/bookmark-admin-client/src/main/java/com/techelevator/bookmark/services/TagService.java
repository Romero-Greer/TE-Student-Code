package com.techelevator.bookmark.services;

import com.techelevator.bookmark.model.Tag;
import com.techelevator.util.BasicLogger;
import org.springframework.http.MediaType;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * TagService is a class for managing requests made to the server REST API for tags.
 *
 * By encapsulating this logic into a separate class, it becomes easier to manage, maintain, and
 * test the interactions with the server REST API separate from the other application logic.
 **/
public class TagService {

    private final String API_BASE_URL;
    private final RestClient restClient = RestClient.create();

    // credential token for the currently logged-in user
    private String authToken = null;

    /**
     * Constructor - The only outside dependency is for the base url used to access the server. Using dependency injection
     * for this value allows it to be more easily changed. It is common for this URL to change for development, testing,
     * and for live deployment.
     *
     * @param url Base URL for the server REST API
     */
    public TagService(String url) {
        this.API_BASE_URL = url;
    }

    /**
     * This method is used by the controller to update the authToken following the user login.
     *
     * @param authToken - credential token for the currently logged-in user.
     */
    public void setAuthToken(String authToken) {
        this.authToken = authToken;
    }

    /**
     * Gets all tags from the server REST API.
     * @return the list of tags, or null if an error occurred
     */
    public List<Tag> getAllTags() {
        try {
            Tag[] tags = restClient.get()
                    .uri(API_BASE_URL + "tags")
                    .header("Authorization", "Bearer " + authToken)
                    .retrieve()
                    .body(Tag[].class);

            return new ArrayList<>(Arrays.asList(tags));
        } catch (RestClientResponseException | ResourceAccessException e) {
            BasicLogger.log(e.getMessage());
        }
        return null;
    }

    /**
     * Creates a new tag using the server REST API.
     * @param newTag the information for the new tag
     * @return the newly created tag, or null if an error occurred
     */
    public Tag add(Tag newTag) {
        try {
            Tag returnedTag = restClient.post()
                    .uri(API_BASE_URL + "tags")
                    .header("Authorization", "Bearer " + authToken)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(newTag)
                    .retrieve()
                    .body(Tag.class);

            return returnedTag;
        } catch (RestClientResponseException | ResourceAccessException e) {
            BasicLogger.log(e.getMessage());
        }
        return null;
    }


    /**
     * Saves updates to a tag to the server REST API.
     * @param updatedTag the updated tag information to save
     * @return The updated tag, or null if an error occurred
     */
    public Tag update(Tag updatedTag) {
        try {
            Tag tag = restClient.put()
                    .uri(String.format("%s/tags/%d", API_BASE_URL, updatedTag.getId()))
                    .header("Authorization", "Bearer " + authToken)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(updatedTag)
                    .retrieve()
                    .body(Tag.class);

            return tag;
        }  catch (RestClientResponseException | ResourceAccessException e) {
            BasicLogger.log(e.getMessage());
        }
        return null;
    }

    /**
     * Deletes a tag from the server REST API.
     * @param id the id of the tag to delete
     * @return true if successful, false if an error occurred
     */
    public boolean delete(int id) {
        try {
            restClient.delete()
                    .uri(String.format("%s/tags/%d", API_BASE_URL, id))
                    .header("Authorization", "Bearer " + authToken)
                    .retrieve()
                    .toBodilessEntity();

            return true;
        } catch (RestClientResponseException | ResourceAccessException e) {
            BasicLogger.log(e.getMessage());
        }
        return false;
    }

}
