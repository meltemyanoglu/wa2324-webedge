/*
 * Copyright 2023 University of Padua, Italy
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

package GroupCreation.dao;

import GroupCreation.resource.*;

import javax.naming.directory.NoSuchAttributeException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.MissingResourceException;

/**
 * Loads the photo of an Employee.
 *
 * @author Nicola Ferro (ferro@dei.unipd.it)
 * @version 1.00
 * @since 1.00
 */
public final class LoadingLogoDAO extends AbstractDAO<Group> {

    /**
     * The SQL statement to be executed
     */
    private static final String STATEMENT_LOAD_LOGO = "SELECT * FROM assessment.group WHERE name = ? and courseid = 11";

    /**
     * The nane of the group
     */
    private final String group;

    /**
     * Creates a new object for loading employee photos.
     *
     * @param con   the connection to the database.
     * @param group the name of the group.
     */
    public LoadingLogoDAO(final Connection con, final String group) {
        super(con);
        this.group = group;
    }

    @Override
    public final void doAccess() throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // the results of the search
        Group e = null;

        try {
            pstmt = con.prepareStatement(STATEMENT_LOAD_LOGO);
            pstmt.setString(1, group);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                e = new Group(rs.getLong("courseid"),rs.getString("name"),rs.getString("description"),
                        rs.getBytes("logo"), rs.getString("logomediatype"));

                LOGGER.info("Photo for group {} successfully loaded.", group);
            } else {
                LOGGER.warn("Employee {} not found.", group);
                throw new SQLException(String.format("Group %d not found.", group), "NOT_FOUND");
            }


        } finally {
            if (rs != null) {
                rs.close();
            }

            if (pstmt != null) {
                pstmt.close();
            }

        }

        this.outputParam = e;
    }
}
