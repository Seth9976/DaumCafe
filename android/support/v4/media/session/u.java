package android.support.v4.media.session;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.RatingCompat;
import java.lang.ref.WeakReference;

public abstract class u {
    public final Object a;
    public final t b;
    public WeakReference c;
    public s d;

    public u() {
        super();
        this.a = new Object();
        this.b = new t(this);
        this.c = new WeakReference(null);
    }

    public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
    }

    public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
    }

    public void onCommand(String s, Bundle bundle0, ResultReceiver resultReceiver0) {
    }

    public void onCustomAction(String s, Bundle bundle0) {
    }

    public void onFastForward() {
    }

    public boolean onMediaButtonEvent(Intent intent0) [...] // Inlined contents

    public void onPause() {
    }

    public void onPlay() {
    }

    public void onPlayFromMediaId(String s, Bundle bundle0) {
    }

    public void onPlayFromSearch(String s, Bundle bundle0) {
    }

    public void onPlayFromUri(Uri uri0, Bundle bundle0) {
    }

    public void onPrepare() {
    }

    public void onPrepareFromMediaId(String s, Bundle bundle0) {
    }

    public void onPrepareFromSearch(String s, Bundle bundle0) {
    }

    public void onPrepareFromUri(Uri uri0, Bundle bundle0) {
    }

    public void onRemoveQueueItem(MediaDescriptionCompat mediaDescriptionCompat0) {
    }

    @Deprecated
    public void onRemoveQueueItemAt(int v) {
    }

    public void onRewind() {
    }

    public void onSeekTo(long v) {
    }

    public void onSetCaptioningEnabled(boolean z) {
    }

    public void onSetPlaybackSpeed(float f) {
    }

    public void onSetRating(RatingCompat ratingCompat0) {
    }

    public void onSetRating(RatingCompat ratingCompat0, Bundle bundle0) {
    }

    public void onSetRepeatMode(int v) {
    }

    public void onSetShuffleMode(int v) {
    }

    public void onSkipToNext() {
    }

    public void onSkipToPrevious() {
    }

    public void onSkipToQueueItem(long v) {
    }

    public void onStop() {
    }
}

