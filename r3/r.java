package r3;

import Q3.F;
import android.os.Looper;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.t;

public interface r extends T {
    @Override  // r3.T
    void addListener(O arg1);

    W createMessage(V arg1);

    @Override  // r3.T
    Looper getApplicationLooper();

    @Override  // r3.T
    N getAudioComponent();

    @Override  // r3.T
    int getBufferedPercentage();

    @Override  // r3.T
    long getBufferedPosition();

    @Override  // r3.T
    long getContentBufferedPosition();

    @Override  // r3.T
    long getContentDuration();

    @Override  // r3.T
    long getContentPosition();

    @Override  // r3.T
    int getCurrentAdGroupIndex();

    @Override  // r3.T
    int getCurrentAdIndexInAdGroup();

    @Override  // r3.T
    Object getCurrentManifest();

    @Override  // r3.T
    int getCurrentPeriodIndex();

    @Override  // r3.T
    long getCurrentPosition();

    @Override  // r3.T
    Object getCurrentTag();

    @Override  // r3.T
    j0 getCurrentTimeline();

    @Override  // r3.T
    TrackGroupArray getCurrentTrackGroups();

    @Override  // r3.T
    t getCurrentTrackSelections();

    @Override  // r3.T
    int getCurrentWindowIndex();

    @Override  // r3.T
    long getDuration();

    @Override  // r3.T
    P getMetadataComponent();

    @Override  // r3.T
    int getNextWindowIndex();

    @Override  // r3.T
    boolean getPlayWhenReady();

    @Override  // r3.T
    ExoPlaybackException getPlaybackError();

    Looper getPlaybackLooper();

    @Override  // r3.T
    L getPlaybackParameters();

    @Override  // r3.T
    int getPlaybackState();

    @Override  // r3.T
    int getPlaybackSuppressionReason();

    @Override  // r3.T
    int getPreviousWindowIndex();

    @Override  // r3.T
    int getRendererCount();

    @Override  // r3.T
    int getRendererType(int arg1);

    @Override  // r3.T
    int getRepeatMode();

    b0 getSeekParameters();

    @Override  // r3.T
    boolean getShuffleModeEnabled();

    @Override  // r3.T
    Q getTextComponent();

    @Override  // r3.T
    long getTotalBufferedDuration();

    @Override  // r3.T
    S getVideoComponent();

    @Override  // r3.T
    boolean hasNext();

    @Override  // r3.T
    boolean hasPrevious();

    @Override  // r3.T
    boolean isCurrentWindowDynamic();

    @Override  // r3.T
    boolean isCurrentWindowLive();

    @Override  // r3.T
    boolean isCurrentWindowSeekable();

    @Override  // r3.T
    boolean isLoading();

    @Override  // r3.T
    boolean isPlaying();

    @Override  // r3.T
    boolean isPlayingAd();

    @Override  // r3.T
    void next();

    void prepare(F arg1);

    void prepare(F arg1, boolean arg2, boolean arg3);

    @Override  // r3.T
    void previous();

    @Override  // r3.T
    void release();

    @Override  // r3.T
    void removeListener(O arg1);

    void retry();

    @Override  // r3.T
    void seekTo(int arg1, long arg2);

    @Override  // r3.T
    void seekTo(long arg1);

    @Override  // r3.T
    void seekToDefaultPosition();

    @Override  // r3.T
    void seekToDefaultPosition(int arg1);

    void setForegroundMode(boolean arg1);

    @Override  // r3.T
    void setPlayWhenReady(boolean arg1);

    @Override  // r3.T
    void setPlaybackParameters(L arg1);

    @Override  // r3.T
    void setRepeatMode(int arg1);

    void setSeekParameters(b0 arg1);

    @Override  // r3.T
    void setShuffleModeEnabled(boolean arg1);

    @Override  // r3.T
    void stop();

    @Override  // r3.T
    void stop(boolean arg1);
}

