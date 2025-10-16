/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TCP;
import java.net.*;
import java.io.*;


public class tcpclient {
        public static void main(String[] args) throws Exception
        {
            try {
                Socket client = new Socket("localhost",5000);
                System.out.println("Client is connected");
                
                //read data from server 
                BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()));
                while(true){
                    String data = br.readLine();
                    System.out.println("Data from Server: " + data);
                }
                
            }catch(Exception e){
                System.out.println(e);
            }
        }
    
}
