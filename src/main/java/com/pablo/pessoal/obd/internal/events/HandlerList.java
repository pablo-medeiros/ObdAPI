package com.pablo.pessoal.obd.internal.events;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;

public class HandlerList<T extends Event> {

    private final Set<RegisteredListener<T>> listeners = new TreeSet<>(Comparator.comparingInt(a -> a.getPriority().getHeight()));

    protected void register(Listener listener, Method method){
        listeners.add(new RegisteredListener<>(listener, method));
    }

    public void call(T event) throws InvocationTargetException, IllegalAccessException {
        for(RegisteredListener<T> listener : listeners){
            listener.dispatch(event);
        }
    }

}
