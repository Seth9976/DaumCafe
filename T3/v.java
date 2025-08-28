package t3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public abstract class v implements j {
    public i a;
    public i b;
    public i c;
    public i d;
    public ByteBuffer e;
    public ByteBuffer f;
    public boolean g;

    public v() {
        super();
        this.e = j.EMPTY_BUFFER;
        this.f = j.EMPTY_BUFFER;
        this.c = i.NOT_SET;
        this.d = i.NOT_SET;
        this.a = i.NOT_SET;
        this.b = i.NOT_SET;
    }

    public void a() {
    }

    public void b() {
    }

    public void c() {
    }

    @Override  // t3.j
    public final i configure(i i0) {
        this.c = i0;
        this.d = this.onConfigure(i0);
        return this.isActive() ? this.d : i.NOT_SET;
    }

    public final ByteBuffer d(int v) {
        if(this.e.capacity() < v) {
            this.e = ByteBuffer.allocateDirect(v).order(ByteOrder.nativeOrder());
        }
        else {
            this.e.clear();
        }
        this.f = this.e;
        return this.e;
    }

    @Override  // t3.j
    public final void flush() {
        this.f = j.EMPTY_BUFFER;
        this.g = false;
        this.a = this.c;
        this.b = this.d;
        this.a();
    }

    @Override  // t3.j
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer0 = this.f;
        this.f = j.EMPTY_BUFFER;
        return byteBuffer0;
    }

    @Override  // t3.j
    public boolean isActive() {
        return this.d != i.NOT_SET;
    }

    @Override  // t3.j
    public boolean isEnded() {
        return this.g && this.f == j.EMPTY_BUFFER;
    }

    public i onConfigure(i i0) {
        return i.NOT_SET;
    }

    @Override  // t3.j
    public final void queueEndOfStream() {
        this.g = true;
        this.b();
    }

    @Override  // t3.j
    public abstract void queueInput(ByteBuffer arg1);

    @Override  // t3.j
    public final void reset() {
        this.flush();
        this.e = j.EMPTY_BUFFER;
        this.c = i.NOT_SET;
        this.d = i.NOT_SET;
        this.a = i.NOT_SET;
        this.b = i.NOT_SET;
        this.c();
    }
}

