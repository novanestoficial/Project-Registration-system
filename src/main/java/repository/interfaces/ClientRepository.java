package repository.interfaces;

import model.Client;
import java.util.List;

public interface ClientRepository {
    void save(Client client);
    Client findById(Integer id);
    List<Client> findAll();
    void update(Client client);
    void delete(Integer id);
}