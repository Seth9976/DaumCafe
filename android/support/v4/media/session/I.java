package android.support.v4.media.session;

import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import java.lang.ref.WeakReference;
import java.util.List;
import r1.a;

public abstract class i extends b {
    public final WeakReference a;

    public i(j j0) {
        super();
        this.a = new WeakReference(j0);
    }

    @Override  // android.support.v4.media.session.b
    public void onCaptioningEnabledChanged(boolean z) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.a(11, Boolean.valueOf(z), null);
        }
    }

    @Override  // android.support.v4.media.session.b
    public void onEvent(String s, Bundle bundle0) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.a(1, s, bundle0);
        }
    }

    @Override  // android.support.v4.media.session.b
    public void onExtrasChanged(Bundle bundle0) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.a(7, bundle0, null);
        }
    }

    @Override  // android.support.v4.media.session.b
    public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat0) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.a(3, mediaMetadataCompat0, null);
        }
    }

    @Override  // android.support.v4.media.session.b
    public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat0) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.a(2, playbackStateCompat0, null);
        }
    }

    @Override  // android.support.v4.media.session.b
    public void onQueueChanged(List list0) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.a(5, list0, null);
        }
    }

    @Override  // android.support.v4.media.session.b
    public void onQueueTitleChanged(CharSequence charSequence0) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.a(6, charSequence0, null);
        }
    }

    @Override  // android.support.v4.media.session.b
    public void onRepeatModeChanged(int v) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.a(9, v, null);
        }
    }

    @Override  // android.support.v4.media.session.b
    public void onSessionDestroyed() {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.a(8, null, null);
        }
    }

    @Override  // android.support.v4.media.session.b
    public void onSessionReady() {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.a(13, null, null);
        }
    }

    @Override  // android.support.v4.media.session.b
    public void onShuffleModeChanged(int v) {
        j j0 = (j)this.a.get();
        if(j0 != null) {
            j0.a(12, v, null);
        }
    }

    @Override  // android.support.v4.media.session.b
    public void onShuffleModeChangedRemoved(boolean z) {
    }

    @Override  // android.support.v4.media.session.b
    public void onVolumeInfoChanged(ParcelableVolumeInfo parcelableVolumeInfo0) {
        n n0;
        j j0 = (j)this.a.get();
        if(j0 != null) {
            if(parcelableVolumeInfo0 == null) {
                n0 = null;
            }
            else {
                int v = parcelableVolumeInfo0.audioStream;
                int v1 = parcelableVolumeInfo0.controlType;
                int v2 = parcelableVolumeInfo0.maxVolume;
                int v3 = parcelableVolumeInfo0.currentVolume;
                n0 = new n(parcelableVolumeInfo0.volumeType, new a().setLegacyStreamType(v).build(), v1, v2, v3);
            }
            j0.a(4, n0, null);
        }
    }
}

