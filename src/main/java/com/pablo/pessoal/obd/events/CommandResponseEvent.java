package com.pablo.pessoal.obd.events;

import com.pablo.pessoal.obd.internal.Command;
import com.pablo.pessoal.obd.internal.events.Cancellable;
import com.pablo.pessoal.obd.internal.events.Event;
import com.pablo.pessoal.obd.internal.events.HandlerList;

public class CommandResponseEvent extends Event implements Cancellable {

    private static final HandlerList handlerList = new HandlerList();

    private boolean cancel;
    private final Command command;
    private final String response;
    private final String fullResponse;

    public CommandResponseEvent(Command command, String response, String fullResponse) {
        this.command = command;
        this.response = response;
        this.fullResponse = fullResponse;
    }

    public Command getCommand() {
        return command;
    }

    public String getResponse() {
        return response;
    }

    public String getFullResponse() {
        return fullResponse;
    }

    @Override
    public void setCancelled(boolean b) {
        this.cancel = b;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    public static HandlerList getHandlers(){
        return handlerList;
    }

}
