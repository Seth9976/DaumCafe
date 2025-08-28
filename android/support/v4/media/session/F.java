package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.view.KeyEvent;
import java.util.List;

public interface f extends IInterface {
    void addQueueItem(MediaDescriptionCompat arg1);

    void addQueueItemAt(MediaDescriptionCompat arg1, int arg2);

    void adjustVolume(int arg1, int arg2, String arg3);

    void fastForward();

    Bundle getExtras();

    long getFlags();

    PendingIntent getLaunchPendingIntent();

    MediaMetadataCompat getMetadata();

    String getPackageName();

    PlaybackStateCompat getPlaybackState();

    List getQueue();

    CharSequence getQueueTitle();

    int getRatingType();

    int getRepeatMode();

    Bundle getSessionInfo();

    int getShuffleMode();

    String getTag();

    ParcelableVolumeInfo getVolumeAttributes();

    boolean isCaptioningEnabled();

    boolean isShuffleModeEnabledRemoved();

    boolean isTransportControlEnabled();

    void next();

    void pause();

    void play();

    void playFromMediaId(String arg1, Bundle arg2);

    void playFromSearch(String arg1, Bundle arg2);

    void playFromUri(Uri arg1, Bundle arg2);

    void prepare();

    void prepareFromMediaId(String arg1, Bundle arg2);

    void prepareFromSearch(String arg1, Bundle arg2);

    void prepareFromUri(Uri arg1, Bundle arg2);

    void previous();

    void rate(RatingCompat arg1);

    void rateWithExtras(RatingCompat arg1, Bundle arg2);

    void registerCallbackListener(c arg1);

    void removeQueueItem(MediaDescriptionCompat arg1);

    void removeQueueItemAt(int arg1);

    void rewind();

    void seekTo(long arg1);

    void sendCommand(String arg1, Bundle arg2, MediaSessionCompat.ResultReceiverWrapper arg3);

    void sendCustomAction(String arg1, Bundle arg2);

    boolean sendMediaButton(KeyEvent arg1);

    void setCaptioningEnabled(boolean arg1);

    void setPlaybackSpeed(float arg1);

    void setRepeatMode(int arg1);

    void setShuffleMode(int arg1);

    void setShuffleModeEnabledRemoved(boolean arg1);

    void setVolumeTo(int arg1, int arg2, String arg3);

    void skipToQueueItem(long arg1);

    void stop();

    void unregisterCallbackListener(c arg1);
}

