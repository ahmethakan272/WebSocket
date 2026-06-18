
package com.mycompany.websocket;

import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;

@ServerEndpoint("/chat")
public class ChatEndpoint {
    @OnOpen
    public void onOpen(Session session){
        System.out.println("İstemci bağlandı."+session.getId());
    }
    @OnClose
    public void onClose(Session session){
        System.out.println("İstemci bağlantısı kapandı.");
    }
    @OnError
    public void onError(Session session,Throwable err){
        System.out.println("İstemci bağlandı."+err.getMessage());
    }
    
    @OnMessage
    public void onMessage(String msj,Session session) throws IOException{
        System.out.println("İstemci id ve mesajı:"+session.getId()+"-"+msj);
        
        //Sadece gönderen istemciye iletilecekse:
        //session.getBasicRemote().sendText(msj.toUpperCase());
        
        //Bağlı olan tüm istemcilere gönder:
        for (Session s : session.getOpenSessions()) {
            if(s.isOpen()){
                s.getAsyncRemote().sendText(msj);
            }
        }
    }
    
}
