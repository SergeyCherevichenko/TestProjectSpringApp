package uz.cherevichenkosn.cafeordersystem.entity;


public class ClientBuilder {

    public Client build(String name, String phoneNumber, String email, String password) {
        Client client =  new Client(name, phoneNumber,email,password);

        return client;

    }


}

