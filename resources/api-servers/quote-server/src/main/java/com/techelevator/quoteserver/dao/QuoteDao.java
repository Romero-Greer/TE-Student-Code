package com.techelevator.quoteserver.dao;

import com.techelevator.quoteserver.model.Quote;

import java.util.List;

public interface QuoteDao {

	Quote getRandomQuote();

	Quote getQuoteById(int quoteId);

	Quote createQuote(Quote quote);

	void linkQuoteUser(int quoteId, int userId);

	List<Integer> getFavoriteQuoteIds(int userId);

	void unlinkQuoteUser(int quoteId, int userId);

	List<Quote> getUserFavorites(int userId);
}
