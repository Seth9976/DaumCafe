package android.support.v4.media;

import android.content.ComponentName;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat.Token;

public interface h {
    void connect();

    void disconnect();

    Bundle getExtras();

    void getItem(String arg1, g arg2);

    Bundle getNotifyChildrenChangedOptions();

    String getRoot();

    ComponentName getServiceComponent();

    MediaSessionCompat.Token getSessionToken();

    boolean isConnected();

    void search(String arg1, Bundle arg2, u arg3);

    void sendCustomAction(String arg1, Bundle arg2, e arg3);

    void subscribe(String arg1, Bundle arg2, z arg3);

    void unsubscribe(String arg1, z arg2);
}

