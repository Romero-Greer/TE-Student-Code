package com.techelevator.quoteserver.dao;

import com.techelevator.quoteserver.exception.DaoException;
import com.techelevator.quoteserver.model.Quote;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcQuoteDao implements QuoteDao {

	private final JdbcTemplate jdbcTemplate;

	public JdbcQuoteDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public Quote getQuoteById(int quoteId) {
		Quote quote = null;
		String sql = "SELECT quote_id, quote_text, author, user_id FROM quotes WHERE quote_id = ?;";
		try {
			SqlRowSet results = jdbcTemplate.queryForRowSet(sql, quoteId);
			if (results.next()) {
				quote = mapRowToQuote(results);
			}
		} catch (CannotGetJdbcConnectionException e) {
			throw new DaoException("Unable to connect to server or database", e);
		}
		return quote;
	}

	@Override
	public Quote getRandomQuote() {
		Quote quote = null;
		String sql = "SELECT quote_id, quote_text, author, user_id FROM quotes ORDER BY RANDOM() LIMIT 1;";
		try {
			SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
			if (results.next()) {
				quote = mapRowToQuote(results);
			}
		} catch (CannotGetJdbcConnectionException e) {
			throw new DaoException("Unable to connect to server or database", e);
		}
		return quote;
	}

	@Override
	public Quote createQuote(Quote quote) {
		String sql = "INSERT INTO quotes (quote_text, author, user_id) VALUES (?, ?, ?) RETURNING quote_id;";
		try {
			int newQuoteId = jdbcTemplate.queryForObject(sql, Integer.class, quote.getText(), quote.getAuthor(), quote.getUserId());
			quote.setId(newQuoteId);
		} catch (CannotGetJdbcConnectionException e) {
			throw new DaoException("Unable to connect to server or database", e);
		}
		return quote;
	}

	@Override
	public void linkQuoteUser(int quoteId, int userId) {
		String sql = "INSERT INTO quotes_users_favorites (quote_id, user_id) VALUES (?, ?);";
		try {
			jdbcTemplate.update(sql, quoteId, userId);
		} catch (CannotGetJdbcConnectionException e) {
			throw new DaoException("Unable to connect to server or database", e);
		}
	}

	@Override
	public List<Integer> getFavoriteQuoteIds(int userId) {
		List<Integer> favoriteQuoteIds;
		String sql = "SELECT quote_id FROM quotes_users_favorites WHERE user_id = ?;";
		try {
			favoriteQuoteIds = jdbcTemplate.queryForList(sql, Integer.class, userId);
		} catch (CannotGetJdbcConnectionException e) {
			throw new DaoException("Unable to connect to server or database", e);
		}
		return favoriteQuoteIds;
	}

	@Override
	public void unlinkQuoteUser(int quoteId, int userId) {
		String sql = "DELETE FROM quotes_users_favorites WHERE quote_id = ? AND user_id = ?;";
		try {
			jdbcTemplate.update(sql, quoteId, userId);
		} catch (CannotGetJdbcConnectionException e) {
			throw new DaoException("Unable to connect to server or database", e);
		}
	}

	@Override
	public List<Quote> getUserFavorites(int userId) {
		List<Quote> favorites = new ArrayList<>();
		String sql = "SELECT q.quote_id, q.quote_text, q.author, q.user_id " +
				"FROM quotes q " +
				"JOIN quotes_users_favorites qf ON q.quote_id = qf.quote_id " +
				"WHERE qf.user_id = ?;";
		try {
			SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);
			while (results.next()) {
				Quote quote = mapRowToQuote(results);
				favorites.add(quote);
			}
		} catch (CannotGetJdbcConnectionException e) {
			throw new DaoException("Unable to connect to server or database", e);
		}
		return favorites;
	}

	private Quote mapRowToQuote(SqlRowSet results) {
		Quote quote = new Quote();
		quote.setId(results.getInt("quote_id"));
		quote.setText(results.getString("quote_text"));
		quote.setAuthor(results.getString("author"));
		quote.setUserId(results.getInt("user_id"));
		return quote;
	}

}
