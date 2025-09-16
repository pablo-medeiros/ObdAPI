package com.pablo.pessoal.obd.internal.events;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class EventManager {

    public void register(Listener listener){
        for(Method method : listener.getClass().getDeclaredMethods()){
            method.setAccessible(true);
            if(method.getParameterCount()!=1||!method.isAnnotationPresent(EventHandler.class)||!Event.class.isAssignableFrom(method.getParameterTypes()[0]))continue;
            Class<? extends Event> aClass = (Class<? extends Event>) method.getParameterTypes()[0];
            try {
                HandlerList<?> handlerList = (HandlerList<?>) aClass.getMethod("getHandlers").invoke(null);
                handlerList.register(listener,method);
            } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
                new RuntimeException("Evento sem getHandlers: "+aClass.getCanonicalName(),e).printStackTrace(System.err);
            }
        }
    }


    public <T extends Event> void call(T event){
        try {
            HandlerList<T> handlerList = (HandlerList<T>) event.getClass().getMethod("getHandlers").invoke(null);
            handlerList.call(event);
        } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            new RuntimeException("Evento sem getHandlers: "+event.getClass().getCanonicalName(),e).printStackTrace(System.err);
        }
    }
}
