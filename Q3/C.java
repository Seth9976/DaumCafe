package Q3;

import com.google.android.exoplayer2.Format;
import j4.a;
import r3.F;
import v3.e;

public final class c implements h0 {
    public boolean b;
    public final d c;
    public final h0 childStream;

    public c(d d0, h0 h00) {
        this.c = d0;
        super();
        this.childStream = h00;
    }

    public void clearSentEos() {
        this.b = false;
    }

    // 去混淆评级： 低(20)
    @Override  // Q3.h0
    public boolean isReady() {
        return !this.c.a() && this.childStream.isReady();
    }

    @Override  // Q3.h0
    public void maybeThrowError() {
        this.childStream.maybeThrowError();
    }

    @Override  // Q3.h0
    public int readData(F f0, e e0, boolean z) {
        d d0 = this.c;
        if(d0.a()) {
            return -3;
        }
        if(this.b) {
            e0.setFlags(4);
            return -4;
        }
        int v = this.childStream.readData(f0, e0, z);
        if(v == -5) {
            int v1 = 0;
            Format format0 = (Format)a.checkNotNull(f0.format);
            int v2 = format0.encoderDelay;
            if(v2 != 0 || format0.encoderPadding != 0) {
                if(Long.compare(d0.e, 0L) != 0) {
                    v2 = 0;
                }
                if(d0.f == 0x8000000000000000L) {
                    v1 = format0.encoderPadding;
                }
                f0.format = format0.copyWithGaplessInfo(v2, v1);
            }
            return -5;
        }
        if(d0.f != 0x8000000000000000L && (v == -4 && e0.timeUs >= d0.f || v == -3 && d0.getBufferedPositionUs() == 0x8000000000000000L && !e0.waitingForKeys)) {
            e0.clear();
            e0.setFlags(4);
            this.b = true;
            return -4;
        }
        return v;
    }

    // 去混淆评级： 低(20)
    @Override  // Q3.h0
    public int skipData(long v) {
        return this.c.a() ? -3 : this.childStream.skipData(v);
    }
}

