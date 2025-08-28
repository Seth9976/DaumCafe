package t3;

import com.google.android.exoplayer2.audio.AudioProcessor.UnhandledAudioFormatException;
import j4.Y;
import java.nio.ByteBuffer;

public final class N extends v {
    public int h;
    public int i;
    public boolean j;
    public int k;
    public byte[] l;
    public int m;
    public long n;

    public N() {
        super();
        this.l = Y.EMPTY_BYTE_ARRAY;
    }

    @Override  // t3.v
    public final void a() {
        if(this.j) {
            this.j = false;
            int v = this.a.bytesPerFrame;
            this.l = new byte[this.i * v];
            this.k = this.h * v;
        }
        this.m = 0;
    }

    @Override  // t3.v
    public final void b() {
        if(this.j) {
            int v = this.m;
            if(v > 0) {
                this.n += (long)(v / this.a.bytesPerFrame);
            }
            this.m = 0;
        }
    }

    @Override  // t3.v
    public final void c() {
        this.l = Y.EMPTY_BYTE_ARRAY;
    }

    @Override  // t3.v
    public ByteBuffer getOutput() {
        if(super.isEnded()) {
            int v = this.m;
            if(v > 0) {
                this.d(v).put(this.l, 0, this.m).flip();
                this.m = 0;
            }
        }
        return super.getOutput();
    }

    public long getTrimmedFrameCount() {
        return this.n;
    }

    @Override  // t3.v
    public boolean isEnded() {
        return super.isEnded() && this.m == 0;
    }

    @Override  // t3.v
    public i onConfigure(i i0) {
        if(i0.encoding != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(i0);
        }
        this.j = true;
        return this.h != 0 || this.i != 0 ? i0 : i.NOT_SET;
    }

    @Override  // t3.v
    public void queueInput(ByteBuffer byteBuffer0) {
        int v = byteBuffer0.position();
        int v1 = byteBuffer0.limit();
        int v2 = v1 - v;
        if(v2 == 0) {
            return;
        }
        int v3 = Math.min(v2, this.k);
        this.n += (long)(v3 / this.a.bytesPerFrame);
        this.k -= v3;
        byteBuffer0.position(v + v3);
        if(this.k > 0) {
            return;
        }
        int v4 = v2 - v3;
        int v5 = this.m + v4 - this.l.length;
        ByteBuffer byteBuffer1 = this.d(v5);
        int v6 = Y.constrainValue(v5, 0, this.m);
        byteBuffer1.put(this.l, 0, v6);
        int v7 = Y.constrainValue(v5 - v6, 0, v4);
        byteBuffer0.limit(byteBuffer0.position() + v7);
        byteBuffer1.put(byteBuffer0);
        byteBuffer0.limit(v1);
        int v8 = v4 - v7;
        int v9 = this.m - v6;
        this.m = v9;
        System.arraycopy(this.l, v6, this.l, 0, v9);
        byteBuffer0.get(this.l, this.m, v8);
        this.m += v8;
        byteBuffer1.flip();
    }

    public void resetTrimmedFrameCount() {
        this.n = 0L;
    }

    public void setTrimFrameCount(int v, int v1) {
        this.h = v;
        this.i = v1;
    }
}

