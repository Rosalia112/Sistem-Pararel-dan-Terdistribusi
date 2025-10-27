/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;
import common.Hello;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalDateTime;

/**
 *
 * @author Rosa
 */
public class HelloImpl extends UnicastRemoteObject implements Hello {

    public HelloImpl() throws RemoteException {
        super(); // mengekspor objek ke RMI runtime
    }

    @Override
    public String sayHello(String name) throws RemoteException {
        return "Hello, " + name + "! (server time: " + LocalDateTime.now() + ")";
    }

    @Override
    public int add(int a, int b) throws RemoteException {
        return a + b;
    }
}
