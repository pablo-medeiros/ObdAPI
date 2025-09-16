package com.pablo.pessoal.obd;

public class Main {

    public static void main(String[] args) throws Exception {
        OBDServer obdServer = new OBDServer(5000);
        OBDConnection connection = new OBDConnection(obdServer.getInputStream(), obdServer.getOutputStream());

    }
}