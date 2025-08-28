package l4;

import com.google.android.exoplayer2.Format;
import g4.f;
import j4.E;
import java.nio.ByteBuffer;
import r3.Y;
import r3.j;
import v3.e;

public final class b extends j {
    public final e m;
    public final E n;
    public long o;
    public a p;
    public long q;

    public b() {
        super(5);
        this.m = new e(1);
        this.n = new E();
    }

    @Override  // r3.j
    public final void b() {
        this.q = 0L;
        a a0 = this.p;
        if(a0 != null) {
            ((f)a0).onCameraMotionReset();
        }
    }

    @Override  // r3.j
    public final void d(long v, boolean z) {
        this.q = 0L;
        a a0 = this.p;
        if(a0 != null) {
            ((f)a0).onCameraMotionReset();
        }
    }

    @Override  // r3.j
    public final void h(Format[] arr_format, long v) {
        this.o = v;
    }

    @Override  // r3.j
    public void handleMessage(int v, Object object0) {
        if(v == 7) {
            this.p = (a)object0;
            return;
        }
        super.handleMessage(v, object0);
    }

    @Override  // r3.j
    public boolean isEnded() {
        return this.hasReadStreamToEnd();
    }

    @Override  // r3.j
    public boolean isReady() {
        return true;
    }

    @Override  // r3.j
    public void render(long v, long v1) {
        float[] arr_f;
        while(!this.hasReadStreamToEnd() && this.q < v + 100000L) {
            e e0 = this.m;
            e0.clear();
            this.c.clear();
            if(this.i(this.c, e0, false) != -4 || e0.isEndOfStream()) {
                break;
            }
            e0.flip();
            this.q = e0.timeUs;
            if(this.p != null) {
                ByteBuffer byteBuffer0 = e0.data;
                if(byteBuffer0.remaining() == 16) {
                    byte[] arr_b = byteBuffer0.array();
                    E e1 = this.n;
                    e1.reset(arr_b, byteBuffer0.limit());
                    e1.setPosition(byteBuffer0.arrayOffset() + 4);
                    float[] arr_f1 = new float[3];
                    for(int v2 = 0; v2 < 3; ++v2) {
                        arr_f1[v2] = Float.intBitsToFloat(e1.readLittleEndianInt());
                    }
                    arr_f = arr_f1;
                }
                else {
                    arr_f = null;
                }
                if(arr_f != null) {
                    ((f)this.p).onCameraMotion(this.q - this.o, arr_f);
                }
            }
        }
    }

    @Override  // r3.j
    public void setOperatingRate(float f) {
        super.setOperatingRate(f);
    }

    // 去混淆评级： 低(20)
    @Override  // r3.j
    public int supportsFormat(Format format0) {
        return "application/x-camera-motion".equals(format0.sampleMimeType) ? Y.create(4) : Y.create(0);
    }
}

