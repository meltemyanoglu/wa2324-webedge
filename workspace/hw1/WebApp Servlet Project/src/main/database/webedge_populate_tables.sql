-- Populate User table
INSERT INTO User (email, name, surname, username, password) 
VALUES 
    ('johndoe@gmail.com', 'John', 'Doe', 'johndoe', 'J0hnD03!'),
    ('janesmith@hotmail.com', 'Jane', 'Smith', 'janesmith', 'Smithy#123'),
    ('michaeljohnson@yahoo.com', 'Michael', 'Johnson', 'mjohnson', 'Mikey!@#'),
    ('alicejohnson@gmail.com', 'Alice', 'Johnson', 'alicej', 'Alic3!@#'),
    ('bobsmith@hotmail.com', 'Bob', 'Smith', 'bobsmith', 'B0bby!@#'),
    ('emilydavis@yahoo.com', 'Emily', 'Davis', 'emilydavis', '3mily!@#'),
    ('davidbrown@gmail.com', 'David', 'Brown', 'davidbrown', 'Dav1d!@#'),
    ('emmawilson@hotmail.com', 'Emma', 'Wilson', 'emmawilson', '3mm@!@#'),
    ('jamesmartinez@yahoo.com', 'James', 'Martinez', 'jamesmartinez', 'Jam3s!@#'),
    ('oliviaanderson@gmail.com', 'Olivia', 'Anderson', 'oliviaa', 'Ol!via#123'),
    ('williamtaylor@hotmail.com', 'William', 'Taylor', 'williamt', 'Will!@#'),
    ('sophiathomas@yahoo.com', 'Sophia', 'Thomas', 'sophiat', 'Soph!@#'),
    ('benjaminhernandez@gmail.com', 'Benjamin', 'Hernandez', 'benjaminh', 'B3nj!@#'),
    ('avamoore@hotmail.com', 'Ava', 'Moore', 'avam', 'Av@!@#'),
    ('masongarcia@yahoo.com', 'Mason', 'Garcia', 'masong', 'Mas0n!@#'),
    ('charlotteyoung@gmail.com', 'Charlotte', 'Young', 'charlottey', 'Ch@rlotte#'),
    ('ethanking@hotmail.com', 'Ethan', 'King', 'ethank', 'Eth@n!@#'),
    ('ameliascott@yahoo.com', 'Amelia', 'Scott', 'amelias', 'Am3li@!@#'),
    ('alexanderrivera@gmail.com', 'Alexander', 'Rivera', 'alexanderr', 'Al3x@!@#'),
    ('harpergreen@hotmail.com', 'Harper', 'Green', 'harperg', 'Harp3r!@#'),
    ('michaell@yahoo.com', 'Michael', 'Lee', 'michaell', 'Mich@3l!@#'),
    ('evelynadams@gmail.com', 'Evelyn', 'Adams', 'evelyna', 'Ev3lyn!@#'),
    ('danielbaker@hotmail.com', 'Daniel', 'Baker', 'danielb', 'D@niel#123'),
    ('abigailgonzalez@yahoo.com', 'Abigail', 'Gonzalez', 'abigailg', 'Ab!g@!@#'),
    ('matthewnelson@gmail.com', 'Matthew', 'Nelson', 'matthewn', 'M@tt3w#123'),
    ('samanthacarter@hotmail.com', 'Samantha', 'Carter', 'samanthac', 'S@manth@#'),
    ('davidmitchell@yahoo.com', 'David', 'Mitchell', 'davidm', 'Dav!d!@#'),
    ('lillianperez@gmail.com', 'Lillian', 'Perez', 'lillianp', 'L!ll!@n#'),
    ('lucasroberts@hotmail.com', 'Lucas', 'Roberts', 'lucasr', 'Luc@s!@#'),
    ('averyhill@yahoo.com', 'Avery', 'Hill', 'averyh', 'Av3ry!@#');


-- Populate Person table
INSERT INTO Person (personID, name, surname, gender, birthplace, birthdate, photo, role) 
VALUES 
    (100001, 'Steven', 'Spielberg', 'Male', 'Cincinnati, Ohio, USA', '1946-12-18', bytea('D:\image1.jpg'), 'Director'),
    (100002, 'Leonardo', 'DiCaprio', 'Male', 'Los Angeles, California, USA', '1974-11-11', bytea('D:\image2.jpg'), 'Actor'),
    (100003, 'Meryl', 'Streep', 'Female', 'Summit, New Jersey, USA', '1949-06-22', bytea('D:\image3.jpg'), 'Actor'),
    (100004, 'Tom', 'Hanks', 'Male', 'Concord, California, USA', '1956-07-09', bytea('D:\image4.jpg'), 'Actor'),
    (100005, 'Christopher', 'Nolan', 'Male', 'London, England', '1970-07-30', bytea('D:\image5.jpg'), 'Director'),
    (100006, 'Emma', 'Watson', 'Female', 'Paris, France', '1990-04-15', bytea('D:\image6.jpg'), 'Actor'),
    (100007, 'Brad', 'Pitt', 'Male', 'Shawnee, Oklahoma, USA', '1963-12-18', bytea('D:\image7.jpg'), 'Actor'),
    (100008, 'Angelina', 'Jolie', 'Female', 'Los Angeles, California, USA', '1975-06-04', bytea('D:\image8.jpg'), 'Actor'),
    (100009, 'Quentin', 'Tarantino', 'Male', 'Knoxville, Tennessee, USA', '1963-03-27', bytea('D:\image9.jpg'), 'Director'),
    (100010, 'Natalie', 'Portman', 'Female', 'Jerusalem, Israel', '1981-06-09', bytea('D:\image10.jpg'), 'Actor'),
    (100011, 'Johnny', 'Depp', 'Male', 'Owensboro, Kentucky, USA', '1963-06-09', bytea('D:\image11.jpg'), 'Actor'),
    (100012, 'Martin', 'Scorsese', 'Male', 'Queens, New York City, New York, USA', '1942-11-17', bytea('D:\image12.jpg'), 'Director'),
    (100013, 'Scarlett', 'Johansson', 'Female', 'New York City, New York, USA', '1984-11-22', bytea('D:\image13.jpg'), 'Actor'),
    (100014, 'Bradley', 'Cooper', 'Male', 'Philadelphia, Pennsylvania, USA', '1975-01-05', bytea('D:\image14.jpg'), 'Actor'),
    (100015, 'Alfred', 'Hitchcock', 'Male', 'Leytonstone, London, England', '1899-08-13', bytea('D:\image15.jpg'), 'Director'),
    (100016, 'Jennifer', 'Lawrence', 'Female', 'Indian Hills, Kentucky, USA', '1990-08-15', bytea('D:\image16.jpg'), 'Actor'),
    (100017, 'Woody', 'Allen', 'Male', 'The Bronx, New York City, New York, USA', '1935-12-01', bytea('D:\image17.jpg'), 'Director'),
    (100018, 'Emma', 'Stone', 'Female', 'Scottsdale, Arizona, USA', '1988-11-06', bytea('D:\image18.jpg'), 'Actor'),
    (100019, 'Robert', 'De Niro', 'Male', 'New York City, New York, USA', '1943-08-17', bytea('D:\image19.jpg'), 'Actor'),
    (100020, 'Steven', 'Soderbergh', 'Male', 'Atlanta, Georgia, USA', '1963-01-14', bytea('D:\image20.jpg'), 'Director'),
    (100021, 'Cate', 'Blanchett', 'Female', 'Melbourne, Victoria, Australia', '1969-05-14', bytea('D:\image21.jpg'), 'Actor'),
    (100022, 'George', 'Clooney', 'Male', 'Lexington, Kentucky, USA', '1961-05-06', bytea('D:\image22.jpg'), 'Actor'),
    (100023, 'James', 'Cameron', 'Male', 'Kapuskasing, Ontario, Canada', '1954-08-16', bytea('D:\image23.jpg'), 'Director'),
    (100024, 'Charlize', 'Theron', 'Female', 'Benoni, Transvaal Province, South Africa', '1975-08-07', bytea('D:\image24.jpg'), 'Actor'),
    (100025, 'Tim', 'Burton', 'Male', 'Burbank, California, USA', '1958-08-25', bytea('D:\image25.jpg'), 'Director'),
    (100026, 'Nicole', 'Kidman', 'Female', 'Honolulu, Hawaii, USA', '1967-06-20', bytea('D:\image26.jpg'), 'Actor'),
    (100027, 'Ridley', 'Scott', 'Male', 'South Shields, County Durham, England', '1937-11-30', bytea('D:\image27.jpg'), 'Director'), -- Gladiator, Blade Runner
    (100028, 'Julia', 'Roberts', 'Female', 'Smyrna, Georgia, USA', '1967-10-28', bytea('D:\image28.jpg'), 'Actor'),
    (100029, 'Francis', 'Ford Coppola', 'Male', 'Detroit, Michigan, USA', '1939-04-07', bytea('D:\image29.jpg'), 'Director'),
    (100030, 'Anne', 'Hathaway', 'Female', 'Brooklyn, New York City, New York, USA', '1982-11-12', bytea('D:\image30.jpg'), 'Actor');
    (100031, 'Aaron', 'Sorkin', 'Male', 'New York City, New York, USA', '1961-06-09', bytea('D:\image31.jpg'), 'Writer'),
    (100032, 'Emma', 'Thompson', 'Female', 'Paddington, London, England', '1959-04-15', bytea('D:\image32.jpg'), 'Writer'),
    (100033, 'Christopher', 'Nolan', 'Male', 'London, England', '1970-07-30', bytea('D:\image33.jpg'), 'Writer'),
    (100034, 'Greta', 'Gerwig', 'Female', 'Sacramento, California, USA', '1983-08-04', bytea('D:\image34.jpg'), 'Writer'),
    (100035, 'Quentin', 'Tarantino', 'Male', 'Knoxville, Tennessee, USA', '1963-03-27', bytea('D:\image35.jpg'), 'Writer'),
    (100036, 'Kathleen', 'Kennedy', 'Female', 'Berkeley, California, USA', '1953-06-05', bytea('D:\image36.jpg'), 'Producer'),
    (100037, 'Steven', 'Spielberg', 'Male', 'Cincinnati, Ohio, USA', '1946-12-18', bytea('D:\image37.jpg'), 'Producer'),
    (100038, 'Scott', 'Rudin', 'Male', 'Baldwin, New York, USA', '1958-07-14', bytea('D:\image38.jpg'), 'Producer'),
    (100039, 'Denise', 'Di Novi', 'Female', 'Los Angeles, California, USA', '1956-05-21', bytea('D:\image39.jpg'), 'Producer'),
    (100040, 'Brian', 'Grazer', 'Male', 'Los Angeles, California, USA', '1951-07-12', bytea('D:\image40.jpg'), 'Producer')
    (100041, 'Hayao', 'Miyazaki', 'Male', 'Tokyo, Japan', '1941-01-01', bytea('D:\image41.jpg'), 'Director'),  -- Studio Ghibli co-founder
    (100042, 'Bong', 'Joon-ho', 'Male', 'Daegu, South Korea', '1969-09-13', bytea('D:\image42.jpg'), 'Director'),  -- Parasite
    (100043, 'Sidney', 'Lumet', 'Male', 'Philadelphia, Pennsylvania, USA', '1924-06-25', bytea('D:\image43.jpg'), 'Director'),  -- 12 Angry Men
    (100044, 'John', 'Hughes', 'Male', 'Northbrook, Illinois, USA', '1950-02-18', bytea('D:\image44.jpg'), 'Director'),  -- The Breakfast Club
    (100045, 'David', 'Fincher', 'Male', 'Denver, Colorado, USA', '1962-08-29', bytea('D:\image45.jpg'), 'Director'),  -- Fight Club, Se7en
    (100046, 'Frank', 'Darabont', 'Male', 'New Jersey, USA', '1959-01-28', bytea('D:\image46.jpg'), 'Director'),  -- The Shawshank Redemption, The Green Mile
    (100047, 'Stanley', 'Kubrick', 'Male', 'New York City, New York, USA', '1928-07-26', bytea('D:\image47.jpg'), 'Director'),  -- The Shining, 2001: A Space Odyssey 
    (100049, 'Clint', 'Eastwood', 'Male', 'San Francisco, California, USA', '1930-05-31', bytea('D:\image49.jpg'), 'Actor, Director'),
    (100050, 'Morgan', 'Freeman', 'Male', 'Memphis, Tennessee, USA', '1937-06-01', bytea('D:\image50.jpg'), 'Actor'),
    (100051, 'Tom', 'Cruise', 'Male', 'Syracuse, New York, USA', '1962-07-03', bytea('D:\image51.jpg'), 'Actor');


-- Populate Movie table
INSERT INTO Movie (movieID, title, director, releasedate, genre) 
VALUES 
    (200001, 'Inception', 'Christopher Nolan', '2010-07-16', 'Action, Sci-Fi, Thriller'),
    (200002, 'Titanic', 'James Cameron', '1997-12-19', 'Drama, Romance'),
    (200003, 'The Shawshank Redemption', 'Frank Darabont', '1994-10-14', 'Drama'),
    (200004, 'The Godfather', 'Francis Ford Coppola', '1972-03-24', 'Crime, Drama'),
    (200005, 'The Dark Knight', 'Christopher Nolan', '2008-07-18', 'Action, Crime, Drama'),
    (200006, 'Pulp Fiction', 'Quentin Tarantino', '1994-10-14', 'Crime, Drama'),
    (200007, 'Forrest Gump', 'Robert Zemeckis', '1994-07-06', 'Drama, Romance'),
    (200008, 'The Lord of the Rings: The Return of the King', 'Peter Jackson', '2003-12-17', 'Adventure, Drama, Fantasy'),
    (200009, 'Fight Club', 'David Fincher', '1999-10-15', 'Drama'),
    (200010, 'The Matrix', 'Lana Wachowski, Lilly Wachowski', '1999-03-31', 'Action, Sci-Fi'),
    (200011, 'Goodfellas', 'Martin Scorsese', '1990-09-21', 'Biography, Crime, Drama'),
    (200012, 'The Lord of the Rings: The Fellowship of the Ring', 'Peter Jackson', '2001-12-19', 'Adventure, Drama, Fantasy'),
    (200013, 'The Silence of the Lambs', 'Jonathan Demme', '1991-02-14', 'Crime, Drama, Thriller'),
    (200014, 'The Departed', 'Martin Scorsese', '2006-10-06', 'Crime, Drama, Thriller'),
    (200015, 'Schindler''s List', 'Steven Spielberg', '1993-12-15', 'Biography, Drama, History'),
    (200016, 'Inglourious Basterds', 'Quentin Tarantino', '2009-08-21', 'Adventure, Drama, War'),
    (200017, 'The Lord of the Rings: The Two Towers', 'Peter Jackson', '2002-12-18', 'Adventure, Drama, Fantasy'),
    (200018, 'The Green Mile', 'Frank Darabont', '1999-12-10', 'Crime, Drama, Fantasy'),
    (200019, 'The Dark Knight Rises', 'Christopher Nolan', '2012-07-20', 'Action, Thriller'),
    (200020, 'Se7en', 'David Fincher', '1995-09-22', 'Crime, Drama, Mystery'),
    (200021, 'Gladiator', 'Ridley Scott', '2000-05-05', 'Action, Adventure, Drama'),
    (200022, 'The Godfather: Part II', 'Francis Ford Coppola', '1974-12-20', 'Crime, Drama'),
    (200023, 'Saving Private Ryan', 'Steven Spielberg', '1998-07-24', 'Drama, War'),
    (200024, 'The Prestige', 'Christopher Nolan', '2006-10-20', 'Drama, Mystery, Sci-Fi'),
    (200025, 'The Shawshank Redemption', 'Frank Darabont', '1994-10-14', 'Drama'),
    (200026, 'The Usual Suspects', 'Bryan Singer', '1995-09-15', 'Crime, Mystery, Thriller'),
    (200027, 'American History X', 'Tony Kaye', '1998-10-30', 'Drama'),
    (200028, 'The Godfather: Part III', 'Francis Ford Coppola', '1990-12-25', 'Crime, Drama'),
    (200029, 'The Sixth Sense', 'M. Night Shyamalan', '1999-08-06', 'Drama, Mystery, Thriller'),
    (200030, 'The Truman Show', 'Peter Weir', '1998-06-05', 'Comedy, Drama, Sci-Fi'),
    (200031, 'Whiplash', 'Damien Chazelle', '2014-10-10', 'Drama, Music'),
    (200032, '12 Angry Men', 'Sidney Lumet', '1957-04-11', 'Drama'),
    (200033, 'The Big Lebowski', 'Joel Coen, Ethan Coen', '1998-03-06', 'Comedy, Crime'),
    (200034, 'Blade Runner', 'Ridley Scott', '1982-06-25', 'Neo-Noir, Sci-Fi'),
    (200035, 'Spirited Away', 'Hayao Miyazaki', '2001-07-20', 'Animation, Adventure, Family'),
    (200036, 'Parasite', 'Bong Joon-ho', '2019-05-30', 'Black Comedy, Crime, Thriller'),
    (200037, 'Good Will Hunting', 'Gus Van Sant', '1997-12-10', 'Drama'),
    (200038, 'The Princess Bride', 'Rob Reiner', '1987-09-25', 'Adventure, Comedy, Fantasy'),
    (200039, 'The Shining', 'Stanley Kubrick', '1980-05-23', 'Horror, Mystery, Psychological'),
    (200040, 'Raiders of the Lost Ark', 'Steven Spielberg', '1981-06-12', 'Action, Adventure'),
    (200041, 'The Grand Budapest Hotel', 'Wes Anderson', '2014-02-21', 'Comedy, Crime'),
    (200031, 'Whiplash', 'Damien Chazelle', '2014-10-10', 'Drama, Music'),
    (200032, '12 Angry Men', 'Sidney Lumet', '1957-04-11', 'Drama'),
    (200033, 'The Big Lebowski', 'Joel Coen, Ethan Coen', '1998-03-06', 'Comedy, Crime'),
    (200034, 'Blade Runner', 'Ridley Scott', '1982-06-25', 'Neo-Noir, Sci-Fi'),
    (200035, 'Spirited Away', 'Hayao Miyazaki', '2001-07-20', 'Animation, Adventure, Family'),
    (200036, 'Parasite', 'Bong Joon-ho', '2019-05-30', 'Black Comedy, Crime, Thriller'),
    (200037, 'Good Will Hunting', 'Gus Van Sant', '1997-12-10', 'Drama'),
    (200038, 'The Princess Bride', 'Rob Reiner', '1987-09-25', 'Adventure, Comedy, Fantasy'),
    (200039, 'The Shining', 'Stanley Kubrick', '1980-05-23', 'Horror, Mystery, Psychological'),
    (200040, 'Raiders of the Lost Ark', 'Steven Spielberg', '1981-06-12', 'Action, Adventure'),
    (200041, 'The Grand Budapest Hotel', 'Wes Anderson', '2014-02-21', 'Comedy, Crime'),
    (200042, 'Kill Bill: Vol. 1', 'Quentin Tarantino', '2003-10-10', 'Action, Crime'),
    (200043, 'Casablanca', 'Michael Curtiz', '1942-01-23', 'Drama, Romance, War'),
    (200044, '2001: A Space Odyssey', 'Stanley Kubrick', '1968-04-02', 'Sci-Fi'),
    (200045, 'The Breakfast Club', 'John Hughes', '1985-02-15', 'Comedy, Drama'),
    (200046, 'The Thing', 'John Carpenter', '1982-06-25', 'Horror, Sci-Fi'),
    (200047, 'Back to the Future', 'Robert Zemeckis', '1985-07-03', 'Adventure, Comedy, Sci-Fi'),
    (200048, 'The Big Lebowski', 'Joel Coen, Ethan Coen', '1998-03-06', 'Comedy, Crime'),  -- Duplicate entry for demonstration purposes
    (200049, 'The Big Lebowski (Special Edition)', 'Joel Coen, Ethan Coen', '1998-03-06', 'Comedy, Crime'),  -- Variation to show handling duplicates
    (200050, 'Inception (Directors Cut)', 'Christopher Nolan', '2010-07-16', 'Action, Sci-Fi, Thriller'),  -- Variation to show handling duplicates
    (200051, 'The Good, the Bad and the Ugly', 'Sergio Leone', '1966-12-16', 'Western'),
    (200052, 'Seven Samurai', 'Akira Kurosawa', '1954-04-26', 'Drama, Historical, War');
    
   
-- Populate Award table
INSERT INTO Award (awardID, movieID, personID, winnername, year, category, genre) 
VALUES 
    (300001, 200001, 100002, 'Leonardo DiCaprio', '2011-01-01', 'Best Actor', 'Action, Sci-Fi, Thriller'),
    (300002, 200002, 100003, 'Meryl Streep', '1998-01-01', 'Best Actress', 'Drama, Romance'),
    (300003, 200001, NULL, 'Inception', '2011-01-01', 'Best Picture', 'Action, Sci-Fi, Thriller'),
    (300004, 200002, NULL, 'Titanic', '1998-01-01', 'Best Picture', 'Drama, Romance'),
    (300005, 200003, NULL, 'The Shawshank Redemption', '1995-01-01', 'Best Picture', 'Drama'),
    (300006, 200004, NULL, 'The Godfather', '1973-01-01', 'Best Picture', 'Crime, Drama'),
    (300007, 200005, NULL, 'The Dark Knight', '2009-01-01', 'Best Picture', 'Action, Crime, Drama'),
    (300008, 200006, NULL, 'Pulp Fiction', '1995-01-01', 'Best Picture', 'Crime, Drama'),
    (300009, 200007, NULL, 'Forrest Gump', '1995-01-01', 'Best Picture', 'Drama, Romance'),
    (300010, 200008, NULL, 'The Lord of the Rings: The Return of the King', '2004-01-01', 'Best Picture', 'Adventure, Drama, Fantasy'),
    (300011, 200009, NULL, 'Fight Club', '2000-01-01', 'Best Picture', 'Drama'),
    (300012, 200010, NULL, 'The Matrix', '2000-01-01', 'Best Visual Effects', 'Action, Sci-Fi'),
    (300013, 200011, NULL, 'Goodfellas', '1991-01-01', 'Best Picture', 'Biography, Crime, Drama'),
    (300014, 200012, NULL, 'The Lord of the Rings: The Fellowship of the Ring', '2002-01-01', 'Best Picture', 'Adventure, Drama, Fantasy'),
    (300015, 200013, NULL, 'The Silence of the Lambs', '1992-01-01', 'Best Picture', 'Crime, Drama, Thriller'),
    (300016, 200014, NULL, 'The Departed', '2007-01-01', 'Best Picture', 'Crime, Drama, Thriller'),
    (300017, 200015, NULL, 'Schindler''s List', '1994-01-01', 'Best Picture', 'Biography, Drama, History'),
    (300018, 200016, NULL, 'Inglourious Basterds', '2010-01-01', 'Best Picture', 'Adventure, Drama, War'),
    (300019, 200017, NULL, 'The Lord of the Rings: The Two Towers', '2003-01-01', 'Best Picture', 'Adventure, Drama, Fantasy'),
    (300020, 200018, NULL, 'The Green Mile', '2000-01-01', 'Best Picture', 'Crime, Drama, Fantasy'),
    (300021, 200019, NULL, 'The Dark Knight Rises', '2013-01-01', 'Best Picture', 'Action, Thriller'),
    (300022, 200020, NULL, 'Se7en', '1996-01-01', 'Best Picture', 'Crime, Drama, Mystery'),
    (300023, 200021, NULL, 'Gladiator', '2001-01-01', 'Best Picture', 'Action, Adventure, Drama'),
    (300024, 200022, NULL, 'The Godfather: Part II', '1975-01-01', 'Best Picture', 'Crime, Drama'),
    (300025, 200023, NULL, 'Saving Private Ryan', '1999-01-01', 'Best Picture', 'Drama, War'),
    (300026, 200024, NULL, 'The Prestige', '2007-01-01', 'Best Picture', 'Drama, Mystery, Sci-Fi'),
    (300027, 200025, NULL, 'The Shawshank Redemption', '1995-01-01', 'Best Picture', 'Drama'),
    (300028, 200026, NULL, 'The Usual Suspects', '1996-01-01', 'Best Picture', 'Crime, Mystery, Thriller'),
    (300029, 200001, NULL, 'Inception', '2011-01-01', 'Best Visual Effects', 'Action, Sci-Fi, Thriller'),
    (300030, 200010, NULL, 'The Matrix', '2000-01-01', 'Best Visual Effects', 'Action, Sci-Fi'),
    (300031, 200007, 100004, 'Tom Hanks', '1995-01-01', 'Best Actor', 'Drama, Romance'),
    (300032, 200021, 100007, 'Brad Pitt', '2001-01-01', 'Best Supporting Actor', 'Action, Adventure, Drama'),
    (300033, 200015, 100001, 'Steven Spielberg', '1994-01-01', 'Best Director', 'Biography, Drama, History'),
    (300034, 200020, 100008, 'Angelina Jolie', '1996-01-01', 'Best Actress', 'Crime, Drama, Mystery'),
    (300035, 200006, 100009, 'Quentin Tarantino', '1995-01-01', 'Best Director', 'Crime, Drama'),
    (300036, 200019, 100006, 'Emma Watson', '2014-01-01', 'Best Supporting Actress', 'Action, Thriller'),
    (300037, 200015, 100015, 'Alfred Hitchcock', '1994-01-01', 'Best Director', 'Biography, Drama, History'),
    (300038, 200008, 100010, 'Natalie Portman', '2004-01-01', 'Best Actress', 'Adventure, Drama, Fantasy'),
    (300039, 200011, 100011, 'Johnny Depp', '1992-01-01', 'Best Actor', 'Biography, Crime, Drama'),
    (300040, 200014, 100012, 'Martin Scorsese', '2007-01-01', 'Best Director', 'Crime, Drama, Thriller'),
    (300041, 200001, 100013, 'Scarlett Johansson', '2011-01-01', 'Best Actress', 'Action, Sci-Fi, Thriller'),
    (300042, 200020, 100014, 'Bradley Cooper', '1996-01-01', 'Best Actor', 'Crime, Drama, Mystery'),
    (300043, 200026, 100016, 'Jennifer Lawrence', '1997-01-01', 'Best Actress', 'Crime, Drama, Mystery'),
    (300044, 200024, 100018, 'Emma Stone', '2007-01-01', 'Best Actress', 'Drama, Mystery, Sci-Fi'),
    (300045, 200004, 100019, 'Robert De Niro', '1973-01-01', 'Best Actor', 'Crime, Drama'),
    (300046, 200022, 100021, 'Cate Blanchett', '1975-01-01', 'Best Actress', 'Crime, Drama'),
    (300047, 200027, 100022, 'George Clooney', '1999-01-01', 'Best Actor', 'Drama'),
    (300048, 200002, 100023, 'James Cameron', '1998-01-01', 'Best Director', 'Drama, Romance'),
    (300049, 200027, 100024, 'Charlize Theron', '1999-01-01', 'Best Actress', 'Drama'),
    (300050, 200010, 100025, 'Tim Burton', '2000-01-01', 'Best Director', 'Action, Sci-Fi');
	
   
-- Populate Rates table (assuming some user rates some movies)
INSERT INTO Rates (movieID, useremail, score, review) 
VALUES 
    (200001, 'johndoe@gmail.com', 5, 'Mind-blowing!'),
    (200001, 'janesmith@hotmail.com', 4, 'Stunning!'),
    (200003, 'michaeljohnson@yahoo.com', 5, NULL),
    (200003, 'alicejohnson@gmail.com', 5, 'Brilliant!'),
    (200004, 'bobsmith@hotmail.com', 4, 'Awesome!'),
    (200004, 'emilydavis@yahoo.com', 5, NULL),
    (200005, 'oliviaanderson@gmail.com', 5, 'Iconic!'),
    (200005, 'williamtaylor@hotmail.com', 4, 'Wonderful!'),
    (200007, 'sophiathomas@yahoo.com', 5, 'Epic!'),
    (200007, 'benjaminhernandez@gmail.com', 4, 'Fantastic!'),
    (200018, 'avamoore@hotmail.com', 1, NULL),
    (200018, 'masongarcia@yahoo.com', 4, 'Impressive!'),
    (200009, 'charlotteyoung@gmail.com', 5, 'Spectacular!'),
    (200009, 'johndoe@gmail.com', 2, NULL),
    (200010, 'janesmith@hotmail.com', 5, 'Excellent!'),
    (200001, 'michaeljohnson@yahoo.com', 4, 'Phenomenal!'),
    (200011, 'alicejohnson@gmail.com', 5, NULL),
    (200011, 'bobsmith@hotmail.com', 4, 'Gripping!'),
    (200012, 'emilydavis@yahoo.com', 5, 'Terrific!'),
    (200012, 'oliviaanderson@gmail.com', 4, NULL),
    (200013, 'williamtaylor@hotmail.com', 5, 'Awe-inspiring!'),
    (200013, 'sophiathomas@yahoo.com', 4, 'Brilliant!'),
    (200015, 'benjaminhernandez@gmail.com', 5, NULL),
    (200015, 'avamoore@hotmail.com', 4, 'Iconic!'),
    (200003, 'masongarcia@yahoo.com', 5, 'Awesome!'),
    (200003, 'charlotteyoung@gmail.com', 4, 'Brilliant!'),
    (200018, 'johndoe@gmail.com', 5, NULL),
    (200018, 'janesmith@hotmail.com', 4, 'Wonderful!'),
    (200021, 'michaeljohnson@yahoo.com', 5, 'Epic!'),
    (200021, 'alicejohnson@gmail.com', 2, NULL),
    (200024, 'bobsmith@hotmail.com', 5, 'Impressive!'),
    (200024, 'emilydavis@yahoo.com', 4, 'Spectacular!'),
    (200026, 'oliviaanderson@gmail.com', 5, NULL),
    (200026, 'williamtaylor@hotmail.com', 4, 'Phenomenal!'),
    (200009, 'sophiathomas@yahoo.com', 5, 'Superb!'),
    (200001, 'benjaminhernandez@gmail.com', 4, 'Gripping!');
	

-- Populate Watchlist table
INSERT INTO Watchlist (watchlistID, useremail, movielist) 
VALUES 
    (400001, 'johndoe@gmail.com', '{200001, 200002, 200003}'),
    (400002, 'janesmith@hotmail.com', '{200004, 200005}'),
    (400003, 'michaeljohnson@yahoo.com', '{200006, 200007}'),
    (400004, 'alicejohnson@gmail.com', '{200008, 200009, 200010}'),
    (400005, 'bobsmith@hotmail.com', '{200011}'),
    (400006, 'emilydavis@yahoo.com', '{200012, 200013, 200014}'),
    (400007, 'davidbrown@gmail.com', '{200015}'),
    (400008, 'emmawilson@hotmail.com', '{200016, 200017}'),
    (400009, 'jamesmartinez@yahoo.com', '{200018, 200019}'),
    (400010, 'oliviaanderson@gmail.com', '{200020, 200021, 200022}'),
    (400011, 'williamtaylor@hotmail.com', '{200023, 200024}'),
    (400012, 'sophiathomas@yahoo.com', '{200025}'),
    (400013, 'benjaminhernandez@gmail.com', '{200026, 200027, 200028}'),
    (400014, 'avamoore@hotmail.com', '{200029}'),
    (400015, 'masongarcia@yahoo.com', '{200030, 200031}'),
    (400016, 'charlotteyoung@gmail.com', '{200032, 200033}'),
    (400017, 'ethanking@hotmail.com', '{200034, 200035, 200036}'),
    (400018, 'ameliascott@yahoo.com', '{200037}'),
    (400019, 'alexanderrivera@gmail.com', '{200038, 200039}'),
    (400020, 'harpergreen@hotmail.com', '{200040, 200041}'),
    (400021, 'michaell@yahoo.com', '{200042, 200043, 200044}'),
    (400022, 'evelynadams@gmail.com', '{200045}'),
    (400023, 'danielbaker@hotmail.com', '{200046, 200047}'),
    (400024, 'abigailgonzalez@yahoo.com', '{200048, 200049}'),
    (400025, 'matthewnelson@gmail.com', '{200050, 200051}'),
    (400026, 'samanthacarter@hotmail.com', '{200052}'),
    (400027, 'davidmitchell@yahoo.com', '{200001, 200002, 200003}'),
    (400028, 'lillianperez@gmail.com', '{200004, 200005}'),
    (400029, 'lucasroberts@hotmail.com', '{200006, 200007}'),
    (400030, 'averyhill@yahoo.com', '{200008, 200009, 200010}'),
    (400031, 'johndoe@gmail.com', '{200011}'),
    (400032, 'janesmith@hotmail.com', '{200012, 200013, 200014}'),
    (400033, 'michaeljohnson@yahoo.com', '{200015}'),
    (400034, 'alicejohnson@gmail.com', '{200016, 200017}'),
    (400035, 'bobsmith@hotmail.com', '{200018, 200019}'),
    (400036, 'emilydavis@yahoo.com', '{200020, 200021, 200022}'),
    (400037, 'davidbrown@gmail.com', '{200023, 200024}'),
    (400038, 'emmawilson@hotmail.com', '{200025}'),
    (400039, 'jamesmartinez@yahoo.com', '{200026, 200027, 200028}'),
    (400040, 'oliviaanderson@gmail.com', '{200029}');


-- Populate Belongs table (assigning movies to watchlists)
INSERT INTO Belongs (watchlistID, movieID) 
VALUES
    (400001, 200001),
    (400001, 200002),
    (400001, 200003),
    (400002, 200004),
    (400002, 200005),
    (400003, 200006),
    (400003, 200007),
    (400004, 200008),
    (400004, 200009),
    (400004, 200010),
    (400005, 200011),
    (400006, 200012),
    (400006, 200013),
    (400006, 200014),
    (400007, 200015),
    (400008, 200016),
    (400008, 200017),
    (400009, 200018),
    (400009, 200019),
    (400010, 200020),
    (400010, 200021),
    (400010, 200022),
    (400011, 200023),
    (400011, 200024),
    (400012, 200025),
    (400013, 200026),
    (400013, 200027),
    (400013, 200028),
    (400014, 200029),
    (400015, 200030),
    (400015, 200031),
    (400016, 200032),
    (400016, 200033),
    (400017, 200034),
    (400017, 200035),
    (400017, 200036),
    (400018, 200037),
    (400019, 200038),
    (400019, 200039),
    (400020, 200040),
    (400020, 200041),
    (400021, 200042),
    (400021, 200043),
    (400021, 200044),
    (400022, 200045),
    (400023, 200046),
    (400023, 200047),
    (400024, 200048),
    (400024, 200049),
    (400025, 200050),
    (400025, 200051),
    (400026, 200052);
	

-- Populate Participates table (assigning persons to movies)
INSERT INTO Participates (movieID, personID) 
VALUES 
    (200021, 100027), -- Ridley Scott directed Gladiator
    (200021, 100007), -- Brad Pitt acted in Gladiator
    (200022, 100004), -- Francis Ford Coppola directed The Godfather: Part II
    (200022, 100019), -- Robert De Niro acted in The Godfather: Part II
    (200023, 100015), -- Steven Spielberg directed Saving Private Ryan
    (200023, 100004), -- Tom Hanks acted in Saving Private Ryan
    (200024, 100005), -- Christopher Nolan directed The Prestige
    (200024, 100002), -- Leonardo DiCaprio acted in The Prestige
    (200025, 100007), -- Robert Zemeckis directed The Shawshank Redemption
    (200025, 100004), -- Tom Hanks acted in The Shawshank Redemption
    (200026, 100027), -- Bryan Singer directed The Usual Suspects
    (200026, 100011), -- Johnny Depp acted in The Usual Suspects
    (200027, 100028), -- Tony Kaye directed American History X
    (200027, 100024), -- Charlize Theron acted in American History X
    (200028, 100027), -- Francis Ford Coppola directed The Godfather: Part III
    (200028, 100019), -- Robert De Niro acted in The Godfather: Part III
    (200029, 100029), -- M. Night Shyamalan directed The Sixth Sense
    (200029, 100026), -- Nicole Kidman acted in The Sixth Sense
    (200030, 100030), -- Peter Weir directed The Truman Show
    (200030, 100028); -- Julia Roberts acted in The Truman Show
