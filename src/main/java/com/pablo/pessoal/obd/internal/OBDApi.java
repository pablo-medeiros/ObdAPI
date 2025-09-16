package com.pablo.pessoal.obd.internal;

import com.pablo.pessoal.obd.events.CommandResponseEvent;
import com.pablo.pessoal.obd.events.ResponseNotRecordedEvent;
import com.pablo.pessoal.obd.internal.events.Cancellable;
import com.pablo.pessoal.obd.internal.events.Event;
import com.pablo.pessoal.obd.internal.events.EventManager;

import java.io.IOException;
import java.util.PrimitiveIterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class OBDApi {

    private final OBDConnection connection;
    private final EventManager eventManager;
    private final BlockingQueue<String> queue = new LinkedBlockingQueue<>();
    private volatile boolean running;

    public OBDApi(OBDConnection connection){
        this.connection = connection;
        this.eventManager = new EventManager();
        runQueue();
    }

    public void sendCommand(Command cmd){

    }

    public void start(){
        if(running)return;
        running = true;
        Thread thread = new Thread(()->{
            byte[] buff = new byte[1024];
            int len;
            try {
                while ((len = connection.getInput().read(buff)) > 0) {
                    String response = new String(buff, 0, len).replace("\r", "").replace("\n", "").trim();
                    queue.add(response);
                }
            }catch (Exception e){
                e.printStackTrace(System.err);
                running=false;
            }finally {
                queue.add("STOP");
            }
        },"OBDApi-Main");
        thread.setDaemon(true);
        thread.start();
    }

    private void runQueue(){
        Thread thread = new Thread(()->{
            try {
                while (true) {
                    String response = queue.take();
                    if(response.equals("STOP"))break;
                    Command cmd = Command.getCommand(response);
                    if(cmd!=null){
                        String data = cmd.retainResponse(response);
                        CommandResponseEvent commandResponseEvent = new CommandResponseEvent(cmd,data,response);
                        eventManager.call(commandResponseEvent);
                        if(cmd.isEvent()){
                            Event event = cmd.getEvent(data);
                            if(event instanceof Cancellable)((Cancellable) event).setCancelled(commandResponseEvent.isCancelled());
                            eventManager.call(event);
                        }
                    }else {
                        ResponseNotRecordedEvent responseNotRecordedEvent = new ResponseNotRecordedEvent(response);
                        eventManager.call(responseNotRecordedEvent);
                    }
                }
            }catch (Exception e){
                e.printStackTrace(System.err);
            }
        },"OBDApi-Queue");
        thread.setDaemon(true);
        thread.start();
    }

    public void stop() throws IOException {
        running=false;
        connection.close();
    }

    public EventManager getEventManager() {
        return eventManager;
    }
}
