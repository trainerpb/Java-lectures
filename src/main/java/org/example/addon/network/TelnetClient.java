package org.example.addon.network;

import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class TelnetClient {

    public static void main(String[] args) throws IOException {
      if(args.length!=2 ){
          throw new IllegalArgumentException("I need ip and port");
      }
        String ip=args[0];
      int port=Integer.parseInt(args[1]);
      Socket socket=new Socket(ip,port);
        System.out.println("I am good! I can connect");

    }
}
