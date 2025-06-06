CREATE TABLE member (
member_id SERIAL PRIMARY KEY,
name VARCHAR (100) NOT NULL,
email VARCHAR (100) UNIQUE NOT NULL,
phone_number INT,
date_of_birth DATE NOT NULL,
wants_reminders BOOLEAN NOT NULL
);

CREATE TABLE interest_group (
group_id SERIAL PRIMARY KEY,
name VARCHAR (50) UNIQUE NOT NULL
);

CREATE TABLE event (
event_id SERIAL PRIMARY KEY,
name VARCHAR (50) UNIQUE NOT NULL,
description TEXT,
start_datetime TIMESTAMP NOT NULL,
duration_minutes INT NOT NULL CHECK (duration_minutes >= 30),
group_id INT NOT NULL,
FOREIGN KEY (group_id) REFERENCES Interest_Group(group_id)
);

CREATE TABLE member_group (
    member_id INT NOT NULL,
    group_id INT NOT NULL,
    PRIMARY KEY (member_id, group_id),
    FOREIGN KEY (member_id) REFERENCES Member(member_id),
    FOREIGN KEY (group_id) REFERENCES Interest_Group(group_id)
);

CREATE TABLE member_event (
    member_id INT NOT NULL,
    event_id INT NOT NULL,
    PRIMARY KEY (member_id, event_id),
    FOREIGN KEY (member_id) REFERENCES Member(member_id),
    FOREIGN KEY (event_id) REFERENCES Event(event_id)
);