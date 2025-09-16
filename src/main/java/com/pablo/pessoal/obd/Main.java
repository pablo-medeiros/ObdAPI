package com.pablo.pessoal.obd;

import com.pablo.pessoal.obd.internal.OBDApi;
import com.pablo.pessoal.obd.internal.OBDConnection;

import java.io.InputStream;
import java.io.OutputStream;

public class Main {

    public static void main(String[] args) throws Exception {
        try(OBDServer obdServer = new OBDServer(5000)){
            OBDApi api = new OBDApi(obdServer);
            api.start();
        }

    }
}