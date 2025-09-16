package com.pablo.pessoal.obd.internal.events;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class RegisteredListener<T extends Event> {

    private final Listener listener;
    private final Method method;
    private final EventPriority priority;
    private final boolean ignoreCancelled;
    private final Class<T> aClass;

    public RegisteredListener(Listener listener, Method method){
        this.listener = listener;
        this.method = method;
        EventHandler handler = method.getAnnotation(EventHandler.class);
        this.priority = handler.priority();
        this.ignoreCancelled = handler.ignoreCancelled();
        this.aClass = (Class<T>) method.getParameterTypes()[0];
    }

    public void dispatch(T event) throws InvocationTargetException, IllegalAccessException {
        if(event instanceof Cancellable&&((Cancellable) event).isCancelled()&&ignoreCancelled)return;
        method.invoke(listener,event);
    }

    public EventPriority getPriority() {
        return priority;
    }

    public Method getMethod() {
        return method;
    }

    public Listener getListener() {
        return listener;
    }

    public boolean isIgnoreCancelled() {
        return ignoreCancelled;
    }

    public Class<T> getEventClass() {
        return aClass;
    }
}
