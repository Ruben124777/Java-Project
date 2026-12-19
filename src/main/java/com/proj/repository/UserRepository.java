
package com.proj.repository;

import com.proj.enums.State;
import com.proj.model.user;
import com.proj.util.DataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository {

    public static void save(user user) {

        String sql = "INSERT INTO user VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, user.getId());
            statement.setString(2, user.getName());
            statement.setString(3, user.getSurname());
            statement.setInt(4, user.getYear());
            statement.setString(5, user.getEmail());
            statement.setString(6, user.getPassword());
            statement.setString(7, user.getVerificationCode());
            statement.setString(8, String.valueOf(user.getState()));
            statement.setString(9, user.getResetToken());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static user getUserByEmail(String email) {

        String sql = "SELECT * FROM user WHERE email = ?";

        try (Connection connection = DataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    user user = new user();

                    user.setId(resultSet.getInt("id"));
                    user.setName(resultSet.getString("name"));
                    user.setSurname(resultSet.getString("surname"));
                    user.setYear(resultSet.getInt("year"));
                    user.setEmail(resultSet.getString("email"));
                    user.setPassword(resultSet.getString("password"));
                    user.setVerificationCode(resultSet.getString("verification_code"));
                    String state = resultSet.getString("state");
                    user.setState(Enum.valueOf(State.class , state));
                    user.setResetToken(resultSet.getString("reset_token"));

                    return user;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }
}
