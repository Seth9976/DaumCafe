package android.support.v4.media.session;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.media.MediaMetadataCompat;
import java.util.List;
import r1.j;
import r1.r;

public interface v {
    u getCallback();

    String getCallingPackage();

    j getCurrentControllerInfo();

    Object getMediaSession();

    PlaybackStateCompat getPlaybackState();

    Object getRemoteControlClient();

    MediaSessionCompat.Token getSessionToken();

    boolean isActive();

    void release();

    void sendSessionEvent(String arg1, Bundle arg2);

    void setActive(boolean arg1);

    void setCallback(u arg1, Handler arg2);

    void setCaptioningEnabled(boolean arg1);

    void setCurrentControllerInfo(j arg1);

    void setExtras(Bundle arg1);

    void setFlags(int arg1);

    void setMediaButtonReceiver(PendingIntent arg1);

    void setMetadata(MediaMetadataCompat arg1);

    void setPlaybackState(PlaybackStateCompat arg1);

    void setPlaybackToLocal(int arg1);

    void setPlaybackToRemote(r arg1);

    void setQueue(List arg1);

    void setQueueTitle(CharSequence arg1);

    void setRatingType(int arg1);

    void setRepeatMode(int arg1);

    void setSessionActivity(PendingIntent arg1);

    void setShuffleMode(int arg1);
}

