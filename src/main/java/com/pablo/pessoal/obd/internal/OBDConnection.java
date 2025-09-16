package com.pablo.pessoal.obd.internal;

import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;

public interface OBDConnection extends Closeable {

    OutputStream getOutput();
    InputStream getInput();

}
