package android.support.v4.media;

import android.os.Bundle;
import android.os.Messenger;
import android.support.v4.media.session.MediaSessionCompat.Token;
import java.util.List;

public interface s {
    void onConnectionFailed(Messenger arg1);

    void onLoadChildren(Messenger arg1, String arg2, List arg3, Bundle arg4, Bundle arg5);

    void onServiceConnected(Messenger arg1, String arg2, MediaSessionCompat.Token arg3, Bundle arg4);
}

