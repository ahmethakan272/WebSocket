
package com.mycompany.websocket;

import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;

@ServerEndpoint("/siparis")
public class SiparisEndpoint {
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
       
        //Bağlı olan tüm aktif istemcilere gönder:
        for (Session s : session.getOpenSessions()) {
            if(s.isOpen()){
                s.getAsyncRemote().sendText(msj);
            }
        }
    }
    
}
