package Entities;

import Interfaces.iUser;

import java.util.ArrayList;
import java.util.UUID;

public class Client implements iUser {
    private UUID userId;
    private String name;
    private Integer age;
    private String address1;
    private ArrayList<UUID> accountNumber;

    public Client(String name, Integer age, String address1){
        this.userId = UUID.randomUUID();
        this.name = name;
        this.age = age;
        this.address1 = address1;
    }
}
