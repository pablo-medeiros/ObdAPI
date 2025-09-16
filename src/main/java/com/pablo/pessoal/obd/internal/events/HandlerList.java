package com.pablo.pessoal.obd.internal.events;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;

public class HandlerList {

    private final Set<RegisteredListener> listeners = new TreeSet<>(Comparator.comparingInt(a -> a.getPriority().getHeight()));

    protected void register(Listener listener, Method method){
        listeners.add(new RegisteredListener(listener, method));
    }

    public <T extends Event> void call(T event) throws InvocationTargetException, IllegalAccessException {
        for(RegisteredListener listener : listeners){
            listener.dispatch(event);
        }
    }

}
