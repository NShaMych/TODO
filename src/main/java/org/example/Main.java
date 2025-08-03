package org.example;

import org.example.Controller.Controller;
import org.example.Repository.Repository;
import org.example.Service.Service;

public class Main {
    public static void main(String[] args) {
        Repository repository = new Repository();
        Service service = new Service (repository);
        Controller controller = new Controller (service);
        controller.start();

    }
}