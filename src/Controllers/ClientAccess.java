package Controllers;

import Entities.Client;
import Interfaces.iService;
import Services.ClientServices;

public class ClientAccess {
    private ClientServices clientServices;

    public ClientAccess(ClientServices clientService){
        this.clientServices = clientService;
    }

    public void runClientFlow(){
        // ask for user name and password
        // Client service authenticate
        // if ok proceed to flow else request retry max of 3
        // if ok
        // display choices:
        // [1] View balance
        // [2] Withdraw
        // [3] Deposit
        // switch statement
        // 1 view balance from client services
        // 2 withdraw from client services
        // 3 Deposit from client services
    }
}
