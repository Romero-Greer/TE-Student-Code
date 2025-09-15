package com.techelevator.quoteserver.service;

import com.techelevator.quoteserver.dao.QuoteDao;
import com.techelevator.quoteserver.dao.UserDao;
import com.techelevator.quoteserver.model.Quote;
import com.techelevator.quoteserver.model.User;
import org.springframework.stereotype.Component;

import java.security.Principal;
import java.util.List;

@Component
public class QuoteService {

	private final QuoteDao quoteDao;
	private final UserDao userDao;

	public QuoteService(QuoteDao quoteDao, UserDao userDao) {
		this.quoteDao = quoteDao;
		this.userDao = userDao;
	}

	public Quote getRandomQuote(Principal principal) {
		Quote quote = quoteDao.getRandomQuote();
		User user = getUser(principal);
		if (user != null) {
			List<Integer> favoriteQuoteIds = quoteDao.getFavoriteQuoteIds(user.getId());
			if (favoriteQuoteIds.contains(quote.getId())) {
				quote.setUserFavorite(true);
			}
		}
		return quote;
	}

	public Quote getQuoteById(int quoteId, Principal principal) {
		Quote quote = quoteDao.getQuoteById(quoteId);
		User user = getUser(principal);
		if (user != null) {
			List<Integer> favoriteQuoteIds = quoteDao.getFavoriteQuoteIds(user.getId());
			if (favoriteQuoteIds.contains(quote.getId())) {
				quote.setUserFavorite(true);
			}
		}
		return quote;
	}

	public Quote createQuote(Quote newQuote, Principal principal) {
		User user = getUser(principal);
		newQuote.setUserId(user.getId());

		return quoteDao.createQuote(newQuote);
	}

	public void addFavoriteQuote(int quoteId, Principal principal) {
		User user = getUser(principal);
		quoteDao.linkQuoteUser(quoteId, user.getId());
	}

	public void removeFavoriteQuote(int quoteId, Principal principal) {
		User user = getUser(principal);
		quoteDao.unlinkQuoteUser(quoteId, user.getId());
	}

	public List<Quote> getUserFavorites(Principal principal) {
		User user = getUser(principal);
		if (user == null) {
			return null;
		}
		List<Quote> favorites = quoteDao.getUserFavorites(user.getId());
		for (Quote quote : favorites) {
			quote.setUserFavorite(true);
		}
		return favorites;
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
