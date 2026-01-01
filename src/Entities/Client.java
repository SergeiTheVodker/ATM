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
}
