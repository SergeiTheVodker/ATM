package Controllers;

import Interfaces.iController;
import Services.AdministratorServices;
import Services.ClientServices;

/*
* Primary entry point for application. has access to all control flow objects.
* */
public class Runner implements iController {
    private final AdministratorServices adminServ = new AdministratorServices();
    private final ClientServices clientServ = new ClientServices();
    private final ScreenController screenController = new ScreenController();

    public void runProgram(){
        screenController.mainScreen();

    }

}
