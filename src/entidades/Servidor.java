package entidades;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Servidor {
    private Modelo modelo = new Modelo();



    public void operar(int puerto) throws Exception{
        //Crear el socket para datagrama

        DatagramSocket socket= new DatagramSocket(puerto);
        System.out.println("Servidor correindo en el puerto: " + puerto);


        //recibir peticion del cliente
        while (true) {
            byte[] buffer = new byte[1024];
            DatagramPacket entrada = new DatagramPacket(buffer, buffer.length);
            socket.receive(entrada);


            //procesar
            String recibido = new String(entrada.getData(), 0, entrada.getLength());
            System.out.println("Mensaje recibido: " + recibido);
            String[] partes = recibido.trim().split(",");

            double n1 = Double.parseDouble(partes[0]);
            double n2 = Double.parseDouble(partes[1]);
            String operacion = partes[2];
            double resultado= 0.0;
            if (operacion.equals("+")){resultado = modelo.sumar(n1,n2);
            } else if (operacion.equals("-")){resultado = modelo.restar(n1,n2);
            } else if (operacion.equals("*")){resultado = modelo.multiplicar(n1,n2);
            } else if (operacion.equals("/")){resultado = modelo.dividir(n1,n2);
            } else {
                System.out.println("Operación no válida");
            }





            //devolver la solicitud
            byte[] bufferS = String.valueOf(resultado).getBytes();
            DatagramPacket salida = new DatagramPacket(bufferS, bufferS.length, entrada.getAddress(), entrada.getPort());
            socket.send(salida);
        }
    }

}
