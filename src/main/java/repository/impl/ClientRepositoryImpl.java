package repository.impl;

import infra.ConnectionFactory;
import model.Client;
import repository.interfaces.ClientRepository;

import java.sql.*;
import java.util.List;



public class ClientRepositoryImpl implements ClientRepository {

    @Override
    public void save(Client client) {
        String sql = "INSERT INTO client (name, email, phone_number, cpf, date_of_birth, public_place,"
                + " number, complement, neighborhood, city, state, postal_code, created_at )"
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";



        try (Connection conn = ConnectionFactory.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, client.getName());
            stmt.setString(2, client.getEmail());
            stmt.setString(3, client.getPhoneNumber());
            stmt.setString(4, client.getCpf());
            stmt.setDate(5, Date.valueOf(client.getDateOfBirth()));
            stmt.setString(6, client.getPublicPlace());
            stmt.setString(7, client.getNumber());
            stmt.setString(8, client.getComplement());
            stmt.setString(9, client.getNeighborhood());
            stmt.setString(10, client.getCity());
            stmt.setString(11, client.getState());
            stmt.setString(12, client.getPostalCode());
            stmt.setTimestamp(13, Timestamp.valueOf(client.getCreatedAt()));

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error saving client: " + e.getMessage());
        }
    }

    @Override
    public Client findById(Integer id) {
        return null;
    }

    @Override
    public List<Client> findAll() {
        return null;
    }

    @Override
    public void update(Client client) {

    }

    @Override
    public void delete(Integer id) {

    }
}
