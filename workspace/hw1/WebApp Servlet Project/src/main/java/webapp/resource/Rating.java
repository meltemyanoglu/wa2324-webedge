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

package it.unipd.dei.webapp.resource;

/**
 * Represents the data about a rating.
 *@author Nicola Ferro (ferro@dei.unipd.it)
 * @author Kejsi Bimaj
 * @version 1.00
 * @since 1.00
 */
public class Rating {

    /**
     * The username of the user who gave the rating.
     */
    private final String username;

    /**
     * The ID of the movie being rated.
     */
    private final int movieId;

    /**
     * The rating given by the user.
     */
    private final int rating;

    /**
     * The review given by the user.
     */
    private final String review;

    /**
     * The date of the review and rating.
     */
    private final int data;

    /**
     * Creates a new rating.
     *
     * @param username the username of the user.
     * @param movieId the ID of the movie.
     * @param rating the rating given by the user.
     * @param review the review given by the user.
     * @param data the date of the review and rating.
     */
    public Rating(final String username, final int movieId, final int rating, final String review, final int data) {
        this.username = username;
        this.movieId = movieId;
        this.rating = rating;
        this.review = review;
        this.data = data;
    }

    /**
     * Returns the username of the user who gave the rating.
     *
     * @return the username of the user.
     */
    public final String getUsername() {
        return username;
    }

    /**
     * Returns the ID of the movie being rated.
     *
     * @return the ID of the movie.
     */
    public final int getMovieId() {
        return movieId;
    }

    /**
     * Returns the rating given by the user.
     *
     * @return the rating given by the user.
     */
    public final int getRating() {
        return rating;
    }

    /**
     * Returns the review given by the user.
     *
     * @return the review given by the user.
     */
    public final String getReview() {
        return review;
    }

    /**
     * Returns the date of the review and rating.
     *
     * @return the date of the review and rating.
     */
    public final int getData() {
        return data;
    }
}