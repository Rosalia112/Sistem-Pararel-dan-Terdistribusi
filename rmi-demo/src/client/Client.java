/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package client;
import common.Hello;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


/**
 *
 * @author Rosa
 */
public class Client {
    public static void main(String[] args) {
        String host = (args.length > 0) ? args[0] : "localhost";
        try {
            // 1) Hubungi Registry di host:1099
            Registry registry = LocateRegistry.getRegistry(host, 1099);

            // 2) Lookup objek remote
            Hello hello = (Hello) registry.lookup("HelloService");

            // 3) Panggil method jarak jauh
            String greet = hello.sayHello("Rover");
            int sum = hello.add(12, 30);

            System.out.println("Response sayHello: " + greet);
            System.out.println("Response add(12,30): " + sum);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
