package r3;

import android.os.Looper;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.t;
import j4.Y;

public abstract class i implements T {
    public final i0 a;

    public i() {
        super();
        this.a = new i0();
    }

    @Override  // r3.T
    public abstract void addListener(O arg1);

    @Override  // r3.T
    public abstract Looper getApplicationLooper();

    @Override  // r3.T
    public abstract N getAudioComponent();

    @Override  // r3.T
    public final int getBufferedPercentage() {
        long v = this.getBufferedPosition();
        long v1 = this.getDuration();
        if(Long.compare(v, 0x8000000000000001L) != 0 && v1 != 0x8000000000000001L) {
            return Long.compare(v1, 0L) == 0 ? 100 : Y.constrainValue(((int)(v * 100L / v1)), 0, 100);
        }
        return 0;
    }

    @Override  // r3.T
    public abstract long getBufferedPosition();

    @Override  // r3.T
    public abstract long getContentBufferedPosition();

    @Override  // r3.T
    public final long getContentDuration() {
        j0 j00 = this.getCurrentTimeline();
        return j00.isEmpty() ? 0x8000000000000001L : j00.getWindow(this.getCurrentWindowIndex(), this.a).getDurationMs();
    }

    @Override  // r3.T
    public abstract long getContentPosition();

    @Override  // r3.T
    public abstract int getCurrentAdGroupIndex();

    @Override  // r3.T
    public abstract int getCurrentAdIndexInAdGroup();

    @Override  // r3.T
    public final Object getCurrentManifest() {
        j0 j00 = this.getCurrentTimeline();
        return j00.isEmpty() ? null : j00.getWindow(this.getCurrentWindowIndex(), this.a).manifest;
    }

    @Override  // r3.T
    public abstract int getCurrentPeriodIndex();

    @Override  // r3.T
    public abstract long getCurrentPosition();

    @Override  // r3.T
    public final Object getCurrentTag() {
        j0 j00 = this.getCurrentTimeline();
        return j00.isEmpty() ? null : j00.getWindow(this.getCurrentWindowIndex(), this.a).tag;
    }

    @Override  // r3.T
    public abstract j0 getCurrentTimeline();

    @Override  // r3.T
    public abstract TrackGroupArray getCurrentTrackGroups();

    @Override  // r3.T
    public abstract t getCurrentTrackSelections();

    @Override  // r3.T
    public abstract int getCurrentWindowIndex();

    @Override  // r3.T
    public abstract long getDuration();

    @Override  // r3.T
    public abstract P getMetadataComponent();

    @Override  // r3.T
    public final int getNextWindowIndex() {
        j0 j00 = this.getCurrentTimeline();
        if(j00.isEmpty()) {
            return -1;
        }
        int v = this.getCurrentWindowIndex();
        int v1 = this.getRepeatMode();
        if(v1 == 1) {
            v1 = 0;
        }
        return j00.getNextWindowIndex(v, v1, this.getShuffleModeEnabled());
    }

    @Override  // r3.T
    public abstract boolean getPlayWhenReady();

    @Override  // r3.T
    public abstract ExoPlaybackException getPlaybackError();

    @Override  // r3.T
    public abstract L getPlaybackParameters();

    @Override  // r3.T
    public abstract int getPlaybackState();

    @Override  // r3.T
    public abstract int getPlaybackSuppressionReason();

    @Override  // r3.T
    public final int getPreviousWindowIndex() {
        j0 j00 = this.getCurrentTimeline();
        if(j00.isEmpty()) {
            return -1;
        }
        int v = this.getCurrentWindowIndex();
        int v1 = this.getRepeatMode();
        if(v1 == 1) {
            v1 = 0;
        }
        return j00.getPreviousWindowIndex(v, v1, this.getShuffleModeEnabled());
    }

    @Override  // r3.T
    public abstract int getRendererCount();

    @Override  // r3.T
    public abstract int getRendererType(int arg1);

    @Override  // r3.T
    public abstract int getRepeatMode();

    @Override  // r3.T
    public abstract boolean getShuffleModeEnabled();

    @Override  // r3.T
    public abstract Q getTextComponent();

    @Override  // r3.T
    public abstract long getTotalBufferedDuration();

    @Override  // r3.T
    public abstract S getVideoComponent();

    @Override  // r3.T
    public final boolean hasNext() {
        return this.getNextWindowIndex() != -1;
    }

    @Override  // r3.T
    public final boolean hasPrevious() {
        return this.getPreviousWindowIndex() != -1;
    }

    @Override  // r3.T
    public final boolean isCurrentWindowDynamic() {
        j0 j00 = this.getCurrentTimeline();
        return !j00.isEmpty() && j00.getWindow(this.getCurrentWindowIndex(), this.a).isDynamic;
    }

    @Override  // r3.T
    public final boolean isCurrentWindowLive() {
        j0 j00 = this.getCurrentTimeline();
        return !j00.isEmpty() && j00.getWindow(this.getCurrentWindowIndex(), this.a).isLive;
    }

    @Override  // r3.T
    public final boolean isCurrentWindowSeekable() {
        j0 j00 = this.getCurrentTimeline();
        return !j00.isEmpty() && j00.getWindow(this.getCurrentWindowIndex(), this.a).isSeekable;
    }

    @Override  // r3.T
    public abstract boolean isLoading();

    @Override  // r3.T
    public final boolean isPlaying() {
        return this.getPlaybackState() == 3 && this.getPlayWhenReady() && this.getPlaybackSuppressionReason() == 0;
    }

    @Override  // r3.T
    public abstract boolean isPlayingAd();

    @Override  // r3.T
    public final void next() {
        int v = this.getNextWindowIndex();
        if(v != -1) {
            this.seekToDefaultPosition(v);
        }
    }

    @Override  // r3.T
    public final void previous() {
        int v = this.getPreviousWindowIndex();
        if(v != -1) {
            this.seekToDefaultPosition(v);
        }
    }

    @Override  // r3.T
    public abstract void release();

    @Override  // r3.T
    public abstract void removeListener(O arg1);

    @Override  // r3.T
    public abstract void seekTo(int arg1, long arg2);

    @Override  // r3.T
    public final void seekTo(long v) {
        this.seekTo(this.getCurrentWindowIndex(), v);
    }

    @Override  // r3.T
    public final void seekToDefaultPosition() {
        this.seekToDefaultPosition(this.getCurrentWindowIndex());
    }

    @Override  // r3.T
    public final void seekToDefaultPosition(int v) {
        this.seekTo(v, 0x8000000000000001L);
    }

    @Override  // r3.T
    public abstract void setPlayWhenReady(boolean arg1);

    @Override  // r3.T
    public abstract void setPlaybackParameters(L arg1);

    @Override  // r3.T
    public abstract void setRepeatMode(int arg1);

    @Override  // r3.T
    public abstract void setShuffleModeEnabled(boolean arg1);

    @Override  // r3.T
    public final void stop() {
        this.stop(false);
    }

    @Override  // r3.T
    public abstract void stop(boolean arg1);
}

