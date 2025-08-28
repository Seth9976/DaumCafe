package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.view.KeyEvent;
import java.util.List;
import r1.j;

public final class w extends e {
    public final y a;

    public w(y y0) {
        this.a = y0;
        super();
    }

    @Override  // android.support.v4.media.session.e
    public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void addQueueItemAt(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void adjustVolume(int v, int v1, String s) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void fastForward() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public Bundle getExtras() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public long getFlags() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public PendingIntent getLaunchPendingIntent() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public MediaMetadataCompat getMetadata() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public String getPackageName() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public PlaybackStateCompat getPlaybackState() {
        long v = -1L;
        PlaybackStateCompat playbackStateCompat0 = this.a.g;
        MediaMetadataCompat mediaMetadataCompat0 = this.a.i;
        if(playbackStateCompat0 != null && playbackStateCompat0.getPosition() != -1L && (playbackStateCompat0.getState() == 3 || playbackStateCompat0.getState() == 4 || playbackStateCompat0.getState() == 5)) {
            long v1 = playbackStateCompat0.getLastPositionUpdateTime();
            if(v1 > 0L) {
                long v2 = SystemClock.elapsedRealtime();
                long v3 = playbackStateCompat0.getPosition() + ((long)(playbackStateCompat0.getPlaybackSpeed() * ((float)(v2 - v1))));
                if(mediaMetadataCompat0 != null && mediaMetadataCompat0.containsKey("android.media.metadata.DURATION")) {
                    v = mediaMetadataCompat0.getLong("android.media.metadata.DURATION");
                }
                if(v >= 0L && v3 > v) {
                    return new H(playbackStateCompat0).setState(playbackStateCompat0.getState(), v, playbackStateCompat0.getPlaybackSpeed(), v2).build();
                }
                return v3 >= 0L ? new H(playbackStateCompat0).setState(playbackStateCompat0.getState(), v3, playbackStateCompat0.getPlaybackSpeed(), v2).build() : new H(playbackStateCompat0).setState(playbackStateCompat0.getState(), 0L, playbackStateCompat0.getPlaybackSpeed(), v2).build();
            }
        }
        return playbackStateCompat0;
    }

    @Override  // android.support.v4.media.session.e
    public List getQueue() {
        return null;
    }

    @Override  // android.support.v4.media.session.e
    public CharSequence getQueueTitle() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public int getRatingType() {
        return 0;
    }

    @Override  // android.support.v4.media.session.e
    public int getRepeatMode() {
        return this.a.k;
    }

    @Override  // android.support.v4.media.session.e
    public Bundle getSessionInfo() {
        return this.a.d == null ? null : new Bundle(this.a.d);
    }

    @Override  // android.support.v4.media.session.e
    public int getShuffleMode() {
        return this.a.l;
    }

    @Override  // android.support.v4.media.session.e
    public String getTag() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public ParcelableVolumeInfo getVolumeAttributes() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public boolean isCaptioningEnabled() {
        return this.a.j;
    }

    @Override  // android.support.v4.media.session.e
    public boolean isShuffleModeEnabledRemoved() {
        return false;
    }

    @Override  // android.support.v4.media.session.e
    public boolean isTransportControlEnabled() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void next() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void pause() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void play() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void playFromMediaId(String s, Bundle bundle0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void playFromSearch(String s, Bundle bundle0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void playFromUri(Uri uri0, Bundle bundle0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void prepare() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void prepareFromMediaId(String s, Bundle bundle0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void prepareFromSearch(String s, Bundle bundle0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void prepareFromUri(Uri uri0, Bundle bundle0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void previous() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void rate(RatingCompat ratingCompat0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void rateWithExtras(RatingCompat ratingCompat0, Bundle bundle0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void registerCallbackListener(c c0) {
        y y0 = this.a;
        if(!y0.e) {
            j j0 = new j("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid());
            y0.f.register(c0, j0);
        }
    }

    @Override  // android.support.v4.media.session.e
    public void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void removeQueueItemAt(int v) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void rewind() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void seekTo(long v) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void sendCommand(String s, Bundle bundle0, MediaSessionCompat.ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void sendCustomAction(String s, Bundle bundle0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public boolean sendMediaButton(KeyEvent keyEvent0) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void setCaptioningEnabled(boolean z) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void setPlaybackSpeed(float f) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void setRepeatMode(int v) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void setShuffleMode(int v) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void setShuffleModeEnabledRemoved(boolean z) {
    }

    @Override  // android.support.v4.media.session.e
    public void setVolumeTo(int v, int v1, String s) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void skipToQueueItem(long v) {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void stop() {
        throw new AssertionError();
    }

    @Override  // android.support.v4.media.session.e
    public void unregisterCallbackListener(c c0) {
        this.a.f.unregister(c0);
    }
}

