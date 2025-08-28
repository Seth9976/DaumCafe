package android.support.v4.media.session;

import android.media.Rating;
import android.media.session.MediaController.TransportControls;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.support.v4.media.RatingCompat;

public final class p extends o {
    public final MediaController.TransportControls a;

    public p(MediaController.TransportControls mediaController$TransportControls0) {
        super();
        this.a = mediaController$TransportControls0;
    }

    @Override  // android.support.v4.media.session.o
    public void fastForward() {
        this.a.fastForward();
    }

    @Override  // android.support.v4.media.session.o
    public void pause() {
        this.a.pause();
    }

    @Override  // android.support.v4.media.session.o
    public void play() {
        this.a.play();
    }

    @Override  // android.support.v4.media.session.o
    public void playFromMediaId(String s, Bundle bundle0) {
        this.a.playFromMediaId(s, bundle0);
    }

    @Override  // android.support.v4.media.session.o
    public void playFromSearch(String s, Bundle bundle0) {
        this.a.playFromSearch(s, bundle0);
    }

    @Override  // android.support.v4.media.session.o
    public void playFromUri(Uri uri0, Bundle bundle0) {
        this.a.playFromUri(uri0, bundle0);
    }

    @Override  // android.support.v4.media.session.o
    public void prepare() {
        this.a.prepare();
    }

    @Override  // android.support.v4.media.session.o
    public void prepareFromMediaId(String s, Bundle bundle0) {
        this.a.prepareFromMediaId(s, bundle0);
    }

    @Override  // android.support.v4.media.session.o
    public void prepareFromSearch(String s, Bundle bundle0) {
        this.a.prepareFromSearch(s, bundle0);
    }

    @Override  // android.support.v4.media.session.o
    public void prepareFromUri(Uri uri0, Bundle bundle0) {
        this.a.prepareFromUri(uri0, bundle0);
    }

    @Override  // android.support.v4.media.session.o
    public void rewind() {
        this.a.rewind();
    }

    @Override  // android.support.v4.media.session.o
    public void seekTo(long v) {
        this.a.seekTo(v);
    }

    @Override  // android.support.v4.media.session.o
    public void sendCustomAction(CustomAction playbackStateCompat$CustomAction0, Bundle bundle0) {
        q.a(bundle0, playbackStateCompat$CustomAction0.getAction());
        this.a.sendCustomAction(playbackStateCompat$CustomAction0.getAction(), bundle0);
    }

    @Override  // android.support.v4.media.session.o
    public void sendCustomAction(String s, Bundle bundle0) {
        q.a(bundle0, s);
        this.a.sendCustomAction(s, bundle0);
    }

    @Override  // android.support.v4.media.session.o
    public void setCaptioningEnabled(boolean z) {
        Bundle bundle0 = new Bundle();
        bundle0.putBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED", z);
        this.sendCustomAction("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED", bundle0);
    }

    @Override  // android.support.v4.media.session.o
    public void setPlaybackSpeed(float f) {
        if(f == 0.0f) {
            throw new IllegalArgumentException("speed must not be zero");
        }
        if(Build.VERSION.SDK_INT >= 29) {
            this.a.setPlaybackSpeed(f);
            return;
        }
        Bundle bundle0 = new Bundle();
        bundle0.putFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", f);
        this.sendCustomAction("android.support.v4.media.session.action.SET_PLAYBACK_SPEED", bundle0);
    }

    @Override  // android.support.v4.media.session.o
    public void setRating(RatingCompat ratingCompat0) {
        Rating rating0 = ratingCompat0 == null ? null : ((Rating)ratingCompat0.getRating());
        this.a.setRating(rating0);
    }

    @Override  // android.support.v4.media.session.o
    public void setRating(RatingCompat ratingCompat0, Bundle bundle0) {
        Bundle bundle1 = new Bundle();
        bundle1.putParcelable("android.support.v4.media.session.action.ARGUMENT_RATING", ratingCompat0);
        bundle1.putBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS", bundle0);
        this.sendCustomAction("android.support.v4.media.session.action.SET_RATING", bundle1);
    }

    @Override  // android.support.v4.media.session.o
    public void setRepeatMode(int v) {
        Bundle bundle0 = new Bundle();
        bundle0.putInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE", v);
        this.sendCustomAction("android.support.v4.media.session.action.SET_REPEAT_MODE", bundle0);
    }

    @Override  // android.support.v4.media.session.o
    public void setShuffleMode(int v) {
        Bundle bundle0 = new Bundle();
        bundle0.putInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE", v);
        this.sendCustomAction("android.support.v4.media.session.action.SET_SHUFFLE_MODE", bundle0);
    }

    @Override  // android.support.v4.media.session.o
    public void skipToNext() {
        this.a.skipToNext();
    }

    @Override  // android.support.v4.media.session.o
    public void skipToPrevious() {
        this.a.skipToPrevious();
    }

    @Override  // android.support.v4.media.session.o
    public void skipToQueueItem(long v) {
        this.a.skipToQueueItem(v);
    }

    @Override  // android.support.v4.media.session.o
    public void stop() {
        this.a.stop();
    }
}

