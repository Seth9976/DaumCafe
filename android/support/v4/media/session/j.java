package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder.DeathRecipient;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import java.util.List;

public abstract class j implements IBinder.DeathRecipient {
    public final g a;
    public h b;
    public l c;

    public j() {
        super();
        this.a = new g(this);
    }

    public final void a(int v, Object object0, Bundle bundle0) {
        h h0 = this.b;
        if(h0 != null) {
            Message message0 = h0.obtainMessage(v, object0);
            message0.setData(bundle0);
            message0.sendToTarget();
        }
    }

    public final void b(Handler handler0) {
        if(handler0 == null) {
            h h0 = this.b;
            if(h0 != null) {
                h0.a = false;
                h0.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
        else {
            h h1 = new h(this, handler0.getLooper());
            this.b = h1;
            h1.a = true;
        }
    }

    @Override  // android.os.IBinder$DeathRecipient
    public void binderDied() {
        this.a(8, null, null);
    }

    public c getIControllerCallback() {
        return this.c;
    }

    public void onAudioInfoChanged(n n0) {
    }

    public void onCaptioningEnabledChanged(boolean z) {
    }

    public void onExtrasChanged(Bundle bundle0) {
    }

    public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat0) {
    }

    public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat0) {
    }

    public void onQueueChanged(List list0) {
    }

    public void onQueueTitleChanged(CharSequence charSequence0) {
    }

    public void onRepeatModeChanged(int v) {
    }

    public void onSessionDestroyed() {
    }

    public void onSessionEvent(String s, Bundle bundle0) {
    }

    public void onSessionReady() {
    }

    public void onShuffleModeChanged(int v) {
    }
}

