package com.pablo.pessoal.obd.internal;

import com.pablo.pessoal.obd.internal.events.Event;

import java.util.function.Function;

public enum Command {


    ;

    private final String pid;
    private Class<? extends Event> eventClass;
    private Function<String, ? extends Event> event;

    Command(String pid) {
        this.pid = pid;
    }

    Command(String pid, Function<String, ? extends Event> event) {
        this.pid = pid;
        this.event = event;
    }

    public String getPID() {
        return pid;
    }

    public Event getEvent(String data) {
        return event.apply(data);
    }

    public Class<? extends Event> getEventClass() {
        return eventClass;
    }

    public boolean isEvent(){
        return event!=null;
    }

    public boolean isCommand(String unificationResponse){
        String expectedPrefix = "41" + pid.substring(2);
        return unificationResponse.startsWith(expectedPrefix);
    }

    public String retainResponse(String response){
        return response.replace("41 " + pid.substring(2),"").replace("41" + pid.substring(2),"");
    }

    public static Command getCommand(String response){
        String unificationResponse = response.replace(" ","");
        for (Command command : values()) {
            if(command.isCommand(unificationResponse))return command;
        }
        return null;
    }
}
