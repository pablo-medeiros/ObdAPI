package com.pablo.pessoal.obd.internal.events;

public interface Cancellable {

    void setCancelled(boolean b);
    boolean isCancelled();
}
