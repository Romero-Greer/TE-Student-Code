package com.techelevator.quoteserver.controller;

import com.techelevator.quoteserver.exception.DaoException;
import com.techelevator.quoteserver.model.Quote;
import com.techelevator.quoteserver.service.QuoteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping(path = "/quote")
public class QuoteController {

	private final QuoteService quoteService;

	public QuoteController(QuoteService quoteService) {
		this.quoteService = quoteService;
	}

	@RequestMapping(method = RequestMethod.GET)
	public Quote getRandomQuote(Principal principal) {
		Quote quote;

		try {
			quote = quoteService.getRandomQuote(principal);
			if (quote == null) {
				throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Quote not found");
			}
		} catch (DaoException e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
		}

		return quote;
	}

	@RequestMapping(path = "/{quoteId}", method = RequestMethod.GET)
	public Quote getQuoteById(@PathVariable int quoteId, Principal principal) {
		Quote quote;

		try {
			quote = quoteService.getQuoteById(quoteId, principal);
			if (quote == null) {
				throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Quote not found");
			}
		}
		catch (DaoException e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
		}

		return quote;
	}

	@ResponseStatus(value = HttpStatus.CREATED)
	@PreAuthorize("hasRole('USER')")
	@RequestMapping(method = RequestMethod.POST)
	public Quote addQuote(@Valid @RequestBody Quote quote, Principal principal) {
		Quote newQuote;

		try {
			newQuote = quoteService.createQuote(quote, principal);
		} catch (DaoException e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
		}

		return newQuote;
	}

	@ResponseStatus(value = HttpStatus.NO_CONTENT)
	@PreAuthorize("hasRole('USER')")
	@RequestMapping(path = "/{quoteId}/favorite", method = RequestMethod.PUT)
	public void addFavoriteQuote(@PathVariable int quoteId, Principal principal) {
		try {
			quoteService.addFavoriteQuote(quoteId, principal);
		} catch (DaoException e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
		}
	}

	@ResponseStatus(value = HttpStatus.NO_CONTENT)
	@PreAuthorize("hasRole('USER')")
	@RequestMapping(path = "/{quoteId}/favorite", method = RequestMethod.DELETE)
	public void removeFavoriteQuote(@PathVariable int quoteId, Principal principal) {
		try {
			quoteService.removeFavoriteQuote(quoteId, principal);
		} catch (DaoException e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
		}
	}


	/**
	 * Get the favorite quotes for the authenticated user.
	 * @param principal The authenticated user.
	 * @return A list of favorite quotes.
	 */
	@RequestMapping(path = "/favorites", method = RequestMethod.GET)
	public List<Quote> getUserFavorites(Principal principal) {
		List<Quote> favorites;

		try {
			favorites = quoteService.getUserFavorites(principal);
		}
		catch (DaoException e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
		}

		return favorites;
	}
}
