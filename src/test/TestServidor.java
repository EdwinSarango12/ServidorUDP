package test;

import entidades.Servidor;

public class TestServidor {
    public static void main(String[] args) throws Exception {
        Servidor servidor = new Servidor();
        System.out.println("Servidor iniciado...");
        (new Servidor()).operar(5000);

    }
}
