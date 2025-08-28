package android.support.v4.media.session;

import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.RatingCompat;

public abstract class o {
    public static final String EXTRA_LEGACY_STREAM_TYPE = "android.media.session.extra.LEGACY_STREAM_TYPE";

    public abstract void fastForward();

    public abstract void pause();

    public abstract void play();

    public abstract void playFromMediaId(String arg1, Bundle arg2);

    public abstract void playFromSearch(String arg1, Bundle arg2);

    public abstract void playFromUri(Uri arg1, Bundle arg2);

    public abstract void prepare();

    public abstract void prepareFromMediaId(String arg1, Bundle arg2);

    public abstract void prepareFromSearch(String arg1, Bundle arg2);

    public abstract void prepareFromUri(Uri arg1, Bundle arg2);

    public abstract void rewind();

    public abstract void seekTo(long arg1);

    public abstract void sendCustomAction(CustomAction arg1, Bundle arg2);

    public abstract void sendCustomAction(String arg1, Bundle arg2);

    public abstract void setCaptioningEnabled(boolean arg1);

    public void setPlaybackSpeed(float f) {
    }

    public abstract void setRating(RatingCompat arg1);

    public abstract void setRating(RatingCompat arg1, Bundle arg2);

    public abstract void setRepeatMode(int arg1);

    public abstract void setShuffleMode(int arg1);

    public abstract void skipToNext();

    public abstract void skipToPrevious();

    public abstract void skipToQueueItem(long arg1);

    public abstract void stop();
}

