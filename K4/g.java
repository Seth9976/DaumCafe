package k4;

import android.media.MediaCodec.OnFrameRenderedListener;
import android.media.MediaCodec;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import j4.Y;

public final class g implements MediaCodec.OnFrameRenderedListener, Handler.Callback {
    public final Handler b;
    public final h c;

    public g(h h0, MediaCodec mediaCodec0) {
        this.c = h0;
        super();
        Handler handler0 = new Handler(this);
        this.b = handler0;
        mediaCodec0.setOnFrameRenderedListener(this, handler0);
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
        if(message0.what != 0) {
            return false;
        }
        long v = message0.arg2;
        h h0 = this.c;
        if(this == h0.f1) {
            if(v == 0x7FFFFFFFFFFFFFFFL) {
                h0.t0 = true;
                return true;
            }
            h0.U(v);
        }
        return true;
    }

    @Override  // android.media.MediaCodec$OnFrameRenderedListener
    public void onFrameRendered(MediaCodec mediaCodec0, long v, long v1) {
        if(Y.SDK_INT < 30) {
            Message message0 = Message.obtain(this.b, 0, ((int)(v >> 0x20)), ((int)v));
            this.b.sendMessageAtFrontOfQueue(message0);
            return;
        }
        h h0 = this.c;
        if(this == h0.f1) {
            if(v == 0x7FFFFFFFFFFFFFFFL) {
                h0.t0 = true;
                return;
            }
            h0.U(v);
        }
    }
}

