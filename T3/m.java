package t3;

import Bd.f;
import android.os.Handler;
import com.google.android.exoplayer2.Format;
import j4.a;
import k4.u;
import v3.d;

public final class m {
    public final Handler a;
    public final n b;

    public m(Handler handler0, n n0) {
        super();
        this.a = n0 == null ? null : ((Handler)a.checkNotNull(handler0));
        this.b = n0;
    }

    public void audioSessionId(int v) {
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new f(this, v, 7));
        }
    }

    public void audioTrackUnderrun(int v, long v1, long v2) {
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new l(this, v, v1, v2));
        }
    }

    public void decoderInitialized(String s, long v, long v1) {
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new u(this, s, v, v1, 1));
        }
    }

    public void disabled(d d0) {
        d0.ensureUpdated();
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new k(this, d0, 1));
        }
    }

    public void enabled(d d0) {
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new k(this, d0, 0));
        }
    }

    public void inputFormatChanged(Format format0) {
        Handler handler0 = this.a;
        if(handler0 != null) {
            handler0.post(new com.kakao.keditor.widget.extention.a(23, this, format0));
        }
    }
}

