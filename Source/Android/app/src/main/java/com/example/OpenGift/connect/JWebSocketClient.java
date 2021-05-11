package com.example.OpenGift.connect;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.drafts.Draft_6455;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;

/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :WebSocket服务
 * filename : JWebSocketClient.java
 */
public class JWebSocketClient extends WebSocketClient {
    public JWebSocketClient(URI serverUri) {
        super(serverUri, new Draft_6455());
    }

    @Override
    public void onOpen(ServerHandshake handshakedata) {
        //Log.e("JWebSocketClient", "onOpen()");
        System.out.println("java-websocket连接成功");
    }

    @Override
    public void onMessage(String message) {
        //Log.e("JWebSocketClient", "onMessage()");
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
        //Log.e("JWebSocketClient", "onClose()");
    }

    @Override
    public void onError(Exception ex) {
        //Log.e("JWebSocketClient", "onError()");
    }
}
