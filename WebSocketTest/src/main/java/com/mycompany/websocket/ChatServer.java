/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.websocket;

import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;

// Orjinal Taste
@ServerEndpoint("/chat")
public class ChatServer {
    
    @OnOpen
    public void onOpen(Session session){
        System.out.println("İstemci bağlandı."+session.getId());
    }
    
    @OnClose
    public void onClose(Session session){
        System.out.println("İstemci bağlantısı kapandı."+session.getId());
    }
    
    @OnError
    public void onError(Session session,Throwable th){
        System.out.println("Hata:"+th.getMessage());
    }
    
    @OnMessage
    public void onMessage(String msg,Session session) throws IOException{
        System.out.println("Mesaj geldi."+session.getId()+":"+msg);
        session.getBasicRemote().sendText(msg);
    }
}
