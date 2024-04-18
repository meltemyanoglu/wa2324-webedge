-- Delete pre-existent database instance (if any)
DROP DATABASE IF EXISTS Webedge;

-- Create the database
CREATE DATABASE Webedge ENCODING 'UTF-8';

\connect Webedge

-- Create new domains 
CREATE DOMAIN passwd AS VARCHAR(254) 
 CONSTRAINT properpassword CHECK (((VALUE)::text~* '[A-Za-z0-9._%!]{8,}'::text)); 
 
CREATE DOMAIN emailaddress AS VARCHAR(254) 
 CONSTRAINT properemail CHECK (((VALUE)::text~* '^[A-Za-z0-9._%]+@[A-Za-z0-9.]+[.][A-Za-z]+$'::text)); 

CREATE TYPE role AS ENUM ( 
    'Actor', 
    'Director', 
    'Writer', 
    'Producer'
);

CREATE TYPE gender AS ENUM ( 
    'Male', 
    'Female', 
    'Other', 
    'I prefer not to say'
);

CREATE TABLE User (
	email EMAILADDRESS PRIMARY KEY,
	name CHARACTER VARYING (250),
	surname CHARACTER VARYING (250),
	username CHARACTER VARYING (250) NOT NULL,
	password CHARACTER VARYING (250) NOT NULL,
);

COMMENT ON TABLE User IS 'Represents a user.';
COMMENT ON COLUMN User.email IS 'Unique identifier for the user.';
COMMENT ON COLUMN User.name IS 'Name of the user.';
COMMENT ON COLUMN User.surname IS 'Surname of the user.';
COMMENT ON COLUMN User.username IS 'Username of the user.';
COMMENT ON COLUMN User.password IS 'Password of the user.';


CREATE TABLE Person (
	id serial PRIMARY KEY,
	name CHARACTER VARYING (250) NOT NULL,
	surname CHARACTER VARYING (250) NOT NULL,
	gender GENDER NOT NULL,
	birthplace CHARACTER VARYING (250) NOT NULL,
	birthdate DATE NOT NULL,
	photo bytea, 
	role ROLE NOT NULL
);

COMMENT ON TABLE Person IS 'Represents a celebrity.';
COMMENT ON COLUMN Person.id IS 'Unique identifier for the person.';
COMMENT ON COLUMN Person.name IS 'Name of the person.';
COMMENT ON COLUMN Person.surname IS 'Surname of the person.';
COMMENT ON COLUMN Person.gender IS 'Gender of the person.';
COMMENT ON COLUMN Person.birthplace IS 'Birth place of the person.';
COMMENT ON COLUMN Person.birthdate IS 'Birth date of the person.';
COMMENT ON COLUMN Person.photo IS 'Photo of the person.';
COMMENT ON COLUMN Person.role IS 'Role of the person.';

CREATE TABLE Movie (
	id serial PRIMARY KEY, 
	title CHARACTER VARYING (250) NOT NULL,
	director CHARACTER VARYING (250) NOT NULL, 
	releasedate DATE NOT NULL,
	genre CHARACTER VARYING (250) NOT NULL,
);

CREATE TABLE Award (
	id serial PRIMARY KEY, 
	movieID serial NOT NULL,
	personID serial, 
	winnername CHARACTER VARYING (250) NOT NULL,
	year DATE NOT NULL,
	category CHARACTER VARYING (250) NOT NULL,
	genre CHARACTER VARYING (250) NOT NULL,
	FOREIGN KEY ( movieID ) REFERENCES Movie (id),
	FOREIGN KEY ( personID ) REFERENCES Person (id)
);

CREATE TABLE Rates (
	movieID SERIAL,
	useremail SERIAL,
	score INTEGER NOT NULL,
	review CHARACTER VARYING,
	FOREIGN KEY ( movieID ) REFERENCES Movie (id),
	FOREIGN KEY ( useremail ) REFERENCES User (email),
	PRIMARY KEY ( movieID, useremail )	
);

CREATE TABLE Watchlist (
	id serial PRIMARY KEY, 
	dataadded CHARACTER VARYING (250)
);

CREATE TABLE Belongs (
	movieID serial,
	watchlistID serial, 
	FOREIGN KEY ( movieID ) REFERENCES Movie (id),
	FOREIGN KEY ( watchlistID ) REFERENCES Watchlist (id),
	PRIMARY KEY ( movieID, watchlistID )
);

CREATE TABLE Generates (
	userID serial, 
	watchlistID serial, 
	FOREIGN KEY ( userID ) REFERENCES User (id),
	FOREIGN KEY ( watchlistID ) REFERENCES Watchlist (id),
	PRIMARY KEY ( userID, watchlistID )
);

CREATE TABLE Participates (
	movieID serial,
	personID serial,
	FOREIGN KEY ( movieID ) REFERENCES Movie (id),
	FOREIGN KEY ( personID ) REFERENCES Person (id),
	PRIMARY KEY ( movieID, personID )
);



