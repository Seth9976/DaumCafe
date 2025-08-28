package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import java.util.List;

public final class h extends Handler {
    public boolean a;
    public final j b;

    public h(j j0, Looper looper0) {
        this.b = j0;
        super(looper0);
        this.a = false;
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
        if(!this.a) {
            return;
        }
        j j0 = this.b;
        switch(message0.what) {
            case 1: {
                Bundle bundle0 = message0.getData();
                E.ensureClassLoader(bundle0);
                j0.onSessionEvent(((String)message0.obj), bundle0);
                return;
            }
            case 2: {
                j0.onPlaybackStateChanged(((PlaybackStateCompat)message0.obj));
                return;
            }
            case 3: {
                j0.onMetadataChanged(((MediaMetadataCompat)message0.obj));
                return;
            }
            case 4: {
                j0.onAudioInfoChanged(((n)message0.obj));
                return;
            }
            case 5: {
                j0.onQueueChanged(((List)message0.obj));
                return;
            }
            case 6: {
                j0.onQueueTitleChanged(((CharSequence)message0.obj));
                return;
            }
            case 7: {
                Bundle bundle1 = (Bundle)message0.obj;
                E.ensureClassLoader(bundle1);
                j0.onExtrasChanged(bundle1);
                return;
            }
            case 8: {
                j0.onSessionDestroyed();
                return;
            }
            case 9: {
                j0.onRepeatModeChanged(((int)(((Integer)message0.obj))));
                return;
            }
            case 11: {
                j0.onCaptioningEnabledChanged(((Boolean)message0.obj).booleanValue());
                return;
            }
            case 12: {
                j0.onShuffleModeChanged(((int)(((Integer)message0.obj))));
                return;
            }
            case 13: {
                j0.onSessionReady();
            }
        }
    }
}

