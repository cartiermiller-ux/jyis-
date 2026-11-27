package com.e4.connector.client;

import com.e4.connector.client.impl.websocketapi.WebSocketApiAccount;
import com.e4.connector.client.impl.websocketapi.WebSocketApiGeneral;
import com.e4.connector.client.impl.websocketapi.WebSocketApiMarket;
import com.e4.connector.client.impl.websocketapi.WebSocketApiTrade;
import com.e4.connector.client.impl.websocketapi.WebSocketApiUserDataStream;
import com.e4.connector.client.utils.websocketcallback.WebSocketClosedCallback;
import com.e4.connector.client.utils.websocketcallback.WebSocketClosingCallback;
import com.e4.connector.client.utils.websocketcallback.WebSocketFailureCallback;
import com.e4.connector.client.utils.websocketcallback.WebSocketMessageCallback;
import com.e4.connector.client.utils.websocketcallback.WebSocketOpenCallback;

public interface WebSocketApiClient {
    void connect(WebSocketMessageCallback onMessageCallback);
    void connect(WebSocketOpenCallback onOpenCallback, WebSocketMessageCallback onMessageCallback, WebSocketClosingCallback onClosingCallback, WebSocketClosedCallback onClosedCallback, WebSocketFailureCallback onFailureCallback);
    void close();
    WebSocketApiGeneral general();
    WebSocketApiMarket market();
    WebSocketApiTrade trade();
    WebSocketApiAccount account();
    WebSocketApiUserDataStream userDataStream();
}
