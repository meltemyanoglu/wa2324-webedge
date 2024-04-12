/*
 * Copyright 2018-2023 University of Padua, Italy
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package it.unipd.dei.webapp.database;

import it.unipd.dei.webapp.resource.Rating;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Creates a new rate into the database.
 * @author Nicola Ferro (ferro@dei.unipd.it)
 * @author Kejsi Bimaj
 * @version 1.00
 * @since 1.00
 */
public final class CreateRatingDAO extends AbstractDAO {

    /**
     * The SQL statement to be executed
     */
    private static final String STATEMENT = "INSERT INTO movie.Rating (movieId, username, rating, review, data) VALUES (?, ?, ?, ?, ?)";

    /**
     /**
     * The employee to be stored into the database
     */
    private final Rating rating;

    /**
     * Creates a new object for storing an employee into the database.
     *
     * @param con
     *            the connection to the database.
     * @param rating
     *            the employee to be stored into the database.
     */
    public CreateRatingDAO(final Connection con, final Rating rating) {
        super(con);

        if (rating == null) {
            LOGGER.error("The rating cannot be null.");
            throw new NullPointerException("The rating cannot be null.");
        }

        this.rating = rating;
    }

    @Override
    protected final void doAccess() throws SQLException {

        PreparedStatement pstmt = null;

        try {
            pstmt = con.prepareStatement(STATEMENT);
            pstmt.setInt(1, rating.getMovieId());
            pstmt.setString(2, rating.getUsername());
            pstmt.setInt(3, rating.getRating());
            pstmt.setString(4, rating.getReview());
            pstmt.setInt(5, rating.getData());

            pstmt.execute();

            LOGGER.info("Rating %d successfully stored in the database.", rating.getMovieId(), rating.getUsername());
        } finally {
            if (pstmt != null) {
                pstmt.close();
            }
        }

    }
}