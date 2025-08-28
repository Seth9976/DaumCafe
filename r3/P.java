package r3;

import com.google.android.exoplayer2.ExoPlaybackException;
import j4.M;
import j4.d;
import j4.x;

public final class p implements x {
    public final M b;
    public final o c;
    public X d;
    public x e;
    public boolean f;
    public boolean g;

    public p(o o0, d d0) {
        super();
        this.c = o0;
        this.b = new M(d0);
        this.f = true;
    }

    @Override  // j4.x
    public L getPlaybackParameters() {
        return this.e == null ? this.b.getPlaybackParameters() : this.e.getPlaybackParameters();
    }

    // 去混淆评级： 低(20)
    @Override  // j4.x
    public long getPositionUs() {
        return this.f ? this.b.getPositionUs() : this.e.getPositionUs();
    }

    public void onRendererDisabled(X x0) {
        if(x0 == this.d) {
            this.e = null;
            this.d = null;
            this.f = true;
        }
    }

    public void onRendererEnabled(X x0) {
        x x1 = x0.getMediaClock();
        if(x1 != null) {
            x x2 = this.e;
            if(x1 != x2) {
                if(x2 != null) {
                    throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
                }
                this.e = x1;
                this.d = x0;
                x1.setPlaybackParameters(this.b.getPlaybackParameters());
            }
        }
    }

    public void resetPosition(long v) {
        this.b.resetPosition(v);
    }

    @Override  // j4.x
    public void setPlaybackParameters(L l0) {
        x x0 = this.e;
        if(x0 != null) {
            x0.setPlaybackParameters(l0);
            l0 = this.e.getPlaybackParameters();
        }
        this.b.setPlaybackParameters(l0);
    }

    public void start() {
        this.g = true;
        this.b.start();
    }

    public void stop() {
        this.g = false;
        this.b.stop();
    }

    public long syncAndGetPositionUs(boolean z) {
        M m0 = this.b;
        if(this.d == null || this.d.isEnded() || !this.d.isReady() && (z || ((j)this.d).hasReadStreamToEnd())) {
            this.f = true;
            if(this.g) {
                m0.start();
            }
        }
        else {
            long v = this.e.getPositionUs();
            if(this.f) {
                if(v < m0.getPositionUs()) {
                    m0.stop();
                    return this.getPositionUs();
                }
                this.f = false;
                if(this.g) {
                    m0.start();
                }
            }
            m0.resetPosition(v);
            L l0 = this.e.getPlaybackParameters();
            if(!l0.equals(m0.getPlaybackParameters())) {
                m0.setPlaybackParameters(l0);
                ((C)this.c).onPlaybackParametersChanged(l0);
                return this.getPositionUs();
            }
        }
        return this.getPositionUs();
    }
}

