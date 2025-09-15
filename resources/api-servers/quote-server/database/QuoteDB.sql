BEGIN TRANSACTION;

DROP TABLE IF EXISTS quotes_users_favorites, users, quotes;

CREATE TABLE users (
    user_id serial,
    username varchar(50) NOT NULL UNIQUE,
    password_hash varchar(200) NOT NULL,
    role varchar(50) NOT NULL,
    CONSTRAINT PK_user PRIMARY KEY (user_id),
	CONSTRAINT UQ_username UNIQUE (username)
);

CREATE TABLE quotes (
    quote_id serial,
    quote_text varchar(200) NOT NULL,
    author varchar(50) NOT NULL,
    user_id integer NOT NULL,
    CONSTRAINT PK_quote PRIMARY KEY (quote_id),
    CONSTRAINT FK_users_user_id FOREIGN KEY(user_id) REFERENCES users(user_id)
);

CREATE TABLE quotes_users_favorites (
    quote_id integer NOT NULL,
    user_id integer NOT NULL,
    CONSTRAINT FK_quotes_quote_id FOREIGN KEY(quote_id) REFERENCES quotes(quote_id),
    CONSTRAINT FK_users_user_id FOREIGN KEY(user_id) REFERENCES users(user_id)
);

-- Users - all have password: 'password'
INSERT INTO users (username, password_hash, role) VALUES
    ('admin', '$2a$08$UkVvwpULis18S19S5pZFn.YHPZt3oaqHZnDwqbCW9pft6uFtkXKDC', 'ROLE_ADMIN'),
    ('quote_fan', '$2a$08$UkVvwpULis18S19S5pZFn.YHPZt3oaqHZnDwqbCW9pft6uFtkXKDC', 'ROLE_USER'),
    ('historian', '$2a$08$UkVvwpULis18S19S5pZFn.YHPZt3oaqHZnDwqbCW9pft6uFtkXKDC', 'ROLE_USER');

INSERT INTO quotes (quote_text, author, user_id) VALUES
    ('The only way to do great work is to love what you do.', 'Steve Jobs', 2),
    ('The best way to predict the future is to invent it.', 'Alan Kay', 2),
    ('Objective evidence is the ultimate authority. Recorders may lie, but Nature is incapable of it.', 'Walter M. Miller, Jr.', 2),
    ('There is no real ending. It''s just the place where you stop the story.', 'Frank Herbert', 2),
    ('I like quoting Einstein. Know why? Because nobody dares contradict you.', 'Studs Terkel', 3),
    ('Understanding is a two-way street.', 'Eleanor Roosevelt', 3),
    ('Everything was so new—the whole idea of going into space was new and daring. There were no textbooks, so we had to write them.', 'Katherine Johnson', 3),
    ('Be less curious about people and more curious about ideas.', 'Marie Curie', 3),
    ('The only thing we have to fear is fear itself.', 'Franklin D. Roosevelt', 3),
    ('Compassion and tolerance are not a sign of weakness, but a sign of strength.', 'Tenzin Gyatso, 14th Dalai Lama', 3);

-- historian has favorites, quote_fan does not
INSERT INTO quotes_users_favorites (quote_id, user_id) VALUES
    (2, 3),
    (4, 3),
    (6, 3),
    (8, 3),
    (10, 3);

COMMIT TRANSACTION;
