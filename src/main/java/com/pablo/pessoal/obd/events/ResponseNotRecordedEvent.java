package com.pablo.pessoal.obd.events;

import com.pablo.pessoal.obd.internal.events.Event;
import com.pablo.pessoal.obd.internal.events.HandlerList;

public class ResponseNotRecordedEvent extends Event {

    private static final HandlerList handlerList = new HandlerList();

    private final String response;

    public ResponseNotRecordedEvent(String response) {
        this.response = response;
    }

    public String getResponse() {
        return response;
    }

    public static HandlerList getHandlers(){
        return handlerList;
    }
}
