package k4;

import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import j4.a;
import v3.d;

public final class v {
    public final Handler a;
    public final w b;

    public v(Handler handler0, w w0) {
        super();
        this.a = w0 == null ? null : ((Handler)a.checkNotNull(handler0));
        this.b = w0;
    }

    public void decoderInitialized(String s, long v, long v1) {
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new u(this, s, v, v1, 0));
        }
    }

    public void disabled(d d0) {
        d0.ensureUpdated();
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new t(this, d0, 0));
        }
    }

    public void droppedFrames(int v, long v1) {
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new s(this, v, v1));
        }
    }

    public void enabled(d d0) {
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new t(this, d0, 1));
        }
    }

    public void inputFormatChanged(Format format0) {
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new com.kakao.keditor.widget.extention.a(7, this, format0));
        }
    }

    public void renderedFirstFrame(Surface surface0) {
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new com.kakao.keditor.widget.extention.a(6, this, surface0));
        }
    }

    public void videoSizeChanged(int v, int v1, int v2, float f) {
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new r(this, v, v1, v2, f));
        }
    }
}

