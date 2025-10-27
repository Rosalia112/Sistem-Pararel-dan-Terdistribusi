/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import common.Hello;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try {
            // 1) Start/ambil RMI Registry di port 1099
            Registry registry;
            try {
                registry = LocateRegistry.createRegistry(1099);
                System.out.println("RMI Registry started at 1099");
            } catch (Exception e) {
                registry = LocateRegistry.getRegistry(1099);
                System.out.println("RMI Registry already running at 1099");
            }

            // 2) Buat instance remote object
            Hello helloService = new HelloImpl();

            // 3) Bind dengan nama "HelloService"
            registry.rebind("HelloService", helloService);
            System.out.println("HelloService bound. Server ready ✨");

            // Biarkan proses hidup
            Thread.sleep(Long.MAX_VALUE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}