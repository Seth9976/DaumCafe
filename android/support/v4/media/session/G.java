package android.support.v4.media.session;

import android.media.MediaMetadata;
import android.media.session.MediaController.Callback;
import android.media.session.MediaController.PlaybackInfo;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import androidx.media.AudioAttributesCompat;
import java.lang.ref.WeakReference;
import java.util.List;

public final class g extends MediaController.Callback {
    public final WeakReference a;

    public g(j j0) {
        super();
        this.a = new WeakReference(j0);
    }

    @Override  // android.media.session.MediaController$Callback
    public void onAudioInfoChanged(MediaController.PlaybackInfo mediaController$PlaybackInfo0) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.onAudioInfoChanged(new n(mediaController$PlaybackInfo0.getPlaybackType(), AudioAttributesCompat.wrap(mediaController$PlaybackInfo0.getAudioAttributes()), mediaController$PlaybackInfo0.getVolumeControl(), mediaController$PlaybackInfo0.getMaxVolume(), mediaController$PlaybackInfo0.getCurrentVolume()));
        }
    }

    @Override  // android.media.session.MediaController$Callback
    public void onExtrasChanged(Bundle bundle0) {
        E.ensureClassLoader(bundle0);
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.onExtrasChanged(bundle0);
        }
    }

    @Override  // android.media.session.MediaController$Callback
    public void onMetadataChanged(MediaMetadata mediaMetadata0) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.onMetadataChanged(MediaMetadataCompat.fromMediaMetadata(mediaMetadata0));
        }
    }

    @Override  // android.media.session.MediaController$Callback
    public void onPlaybackStateChanged(PlaybackState playbackState0) {
        j j0 = (j)this.a.get();
        if(j0 != null && j0.c == null) {
            j0.onPlaybackStateChanged(PlaybackStateCompat.fromPlaybackState(playbackState0));
        }
    }

    @Override  // android.media.session.MediaController$Callback
    public void onQueueChanged(List list0) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.onQueueChanged(MediaSessionCompat.QueueItem.fromQueueItemList(list0));
        }
    }

    @Override  // android.media.session.MediaController$Callback
    public void onQueueTitleChanged(CharSequence charSequence0) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.onQueueTitleChanged(charSequence0);
        }
    }

    @Override  // android.media.session.MediaController$Callback
    public void onSessionDestroyed() {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.onSessionDestroyed();
        }
    }

    @Override  // android.media.session.MediaController$Callback
    public void onSessionEvent(String s, Bundle bundle0) {
        E.ensureClassLoader(bundle0);
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.onSessionEvent(s, bundle0);
        }
    }
}

