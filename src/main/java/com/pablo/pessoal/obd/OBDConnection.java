package com.pablo.pessoal.obd;

import java.io.InputStream;
import java.io.OutputStream;

public class OBDConnection {

    private InputStream in;
    private OutputStream out;

    public OBDConnection(InputStream in, OutputStream out) {
        this.in = in;
        this.out = out;
    }


    public void setIn(InputStream in) {
        this.in = in;
    }

    public void setOut(OutputStream out) {
        this.out = out;
    }
}
