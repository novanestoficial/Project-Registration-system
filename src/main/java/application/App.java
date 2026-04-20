package application;

import model.Client;
import repository.impl.ClientRepositoryImpl;
import repository.interfaces.ClientRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Hello world!
 *
 */
public class App  {
    public static void main( String[] args ) {


        Client client = new Client();
        client.setName("João Silva");
        client.setEmail("joao@email.com");
        client.setPhoneNumber("31999999999");
        client.setCpf("123.456.789-00");
        client.setDateOfBirth(LocalDate.of(1990, 5, 20));
        client.setPublicPlace("Rua das Flores");
        client.setNumber("123");
        client.setComplement("Apto 2");
        client.setNeighborhood("Centro");
        client.setCity("Belo Horizonte");
        client.setState("MG");
        client.setPostalCode("30000-000");
        client.setCreatedAt(LocalDateTime.now());

        ClientRepository repository = new ClientRepositoryImpl();
        repository.save(client);

        System.out.println("Cliente salvo com sucesso!");




    }
}
