package android.support.v4.media.session;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.view.KeyEvent;
import java.util.List;

public interface k {
    void addQueueItem(MediaDescriptionCompat arg1);

    void addQueueItem(MediaDescriptionCompat arg1, int arg2);

    void adjustVolume(int arg1, int arg2);

    boolean dispatchMediaButtonEvent(KeyEvent arg1);

    Bundle getExtras();

    long getFlags();

    Object getMediaController();

    MediaMetadataCompat getMetadata();

    String getPackageName();

    n getPlaybackInfo();

    PlaybackStateCompat getPlaybackState();

    List getQueue();

    CharSequence getQueueTitle();

    int getRatingType();

    int getRepeatMode();

    PendingIntent getSessionActivity();

    Bundle getSessionInfo();

    int getShuffleMode();

    o getTransportControls();

    boolean isCaptioningEnabled();

    boolean isSessionReady();

    void registerCallback(j arg1, Handler arg2);

    void removeQueueItem(MediaDescriptionCompat arg1);

    void sendCommand(String arg1, Bundle arg2, ResultReceiver arg3);

    void setVolumeTo(int arg1, int arg2);

    void unregisterCallback(j arg1);
}

