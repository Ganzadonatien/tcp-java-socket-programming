


package TCP;
import java.net.*;
import java.io.*;
import java.util.*;

 class tcpserver {
        public static void main(String[] args) 
        {
            try {
                ServerSocket ss = new ServerSocket(5000);
                System.out.println("Waiting for client");
                Socket server = ss.accept();
                
                System.out.println("Server is connected");
                
                //send data to client
                
                Scanner sc = new Scanner(System.in);
                PrintWriter pw = new PrintWriter(server.getOutputStream());
                while(true){
                    System.out.println("Enter Data: ");
                    String data = sc.nextLine();
                    pw.println(data);
                    pw.flush();
                }
                
            }catch(Exception e){
                System.out.println(e);
            }
            
        }
}
