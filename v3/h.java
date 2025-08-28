package v3;

import W3.d;
import W3.i;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import j4.a;
import java.util.ArrayDeque;

public abstract class h implements c {
    public final g a;
    public final Object b;
    public final ArrayDeque c;
    public final ArrayDeque d;
    public final e[] e;
    public final f[] f;
    public int g;
    public int h;
    public e i;
    public SubtitleDecoderException j;
    public boolean k;
    public boolean l;
    public int m;

    public h(e[] arr_e, f[] arr_f) {
        super();
        this.b = new Object();
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = arr_e;
        this.g = arr_e.length;
        for(int v1 = 0; v1 < this.g; ++v1) {
            this.e[v1] = new i();
        }
        this.f = arr_f;
        this.h = arr_f.length;
        for(int v = 0; v < this.h; ++v) {
            this.f[v] = new d(((W3.c)this));
        }
        g g0 = new g(((W3.c)this));
        this.a = g0;
        g0.start();
    }

    public abstract SubtitleDecoderException a(e arg1, f arg2, boolean arg3);

    public final boolean b() {
        SubtitleDecoderException subtitleDecoderException1;
        SubtitleDecoderException subtitleDecoderException0;
        boolean z;
        f f0;
        e e0;
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            while(!this.l && (this.c.isEmpty() || this.h <= 0)) {
                this.b.wait();
            }
            if(!this.l) {
                e0 = (e)this.c.removeFirst();
                int v = this.h - 1;
                this.h = v;
                f0 = this.f[v];
                z = this.k;
                this.k = false;
                goto label_16;
            }
            goto label_57;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_16:
        __monitor_exit(object0);
        if(e0.isEndOfStream()) {
            f0.addFlag(4);
        }
        else {
            if(e0.isDecodeOnly()) {
                f0.addFlag(0x80000000);
            }
            try {
                subtitleDecoderException0 = this.a(e0, f0, z);
                goto label_30;
            }
            catch(RuntimeException runtimeException0) {
                subtitleDecoderException1 = new SubtitleDecoderException("Unexpected decode error", runtimeException0);
            }
            catch(OutOfMemoryError outOfMemoryError0) {
                subtitleDecoderException1 = new SubtitleDecoderException("Unexpected decode error", outOfMemoryError0);
            }
            subtitleDecoderException0 = subtitleDecoderException1;
        label_30:
            if(subtitleDecoderException0 != null) {
                __monitor_enter(this.b);
                this.j = subtitleDecoderException0;
                __monitor_exit(this.b);
                return false;
            }
        }
        Object object1 = this.b;
        __monitor_enter(object1);
        try {
            if(this.k) {
                f0.release();
            }
            else if(f0.isDecodeOnly()) {
                ++this.m;
                f0.release();
            }
            else {
                f0.skippedOutputBufferCount = this.m;
                this.m = 0;
                this.d.addLast(f0);
            }
            e0.clear();
            int v1 = this.g;
            this.g = v1 + 1;
            this.e[v1] = e0;
        }
        catch(Throwable throwable1) {
            __monitor_exit(object1);
            throw throwable1;
        }
        __monitor_exit(object1);
        return true;
    label_57:
        __monitor_exit(object0);
        return false;
    }

    @Override  // v3.c
    public Object dequeueInputBuffer() {
        return this.dequeueInputBuffer();
    }

    public final e dequeueInputBuffer() {
        e e0;
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            SubtitleDecoderException subtitleDecoderException0 = this.j;
            if(subtitleDecoderException0 != null) {
                throw subtitleDecoderException0;
            }
            a.checkState(this.i == null);
            int v = this.g;
            if(v == 0) {
                e0 = null;
            }
            else {
                this.g = v - 1;
                e0 = this.e[v - 1];
            }
            this.i = e0;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return e0;
    }

    @Override  // v3.c
    public Object dequeueOutputBuffer() {
        return this.dequeueOutputBuffer();
    }

    public final f dequeueOutputBuffer() {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            SubtitleDecoderException subtitleDecoderException0 = this.j;
            if(subtitleDecoderException0 != null) {
                throw subtitleDecoderException0;
            }
            if(this.d.isEmpty()) {
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_10:
        __monitor_exit(object0);
        return null;
    label_12:
        __monitor_exit(object0);
        return (f)this.d.removeFirst();
    }

    @Override  // v3.c
    public final void flush() {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            this.k = true;
            this.m = 0;
            e e0 = this.i;
            if(e0 != null) {
                e0.clear();
                int v = this.g;
                this.g = v + 1;
                this.e[v] = e0;
                this.i = null;
            }
            while(!this.c.isEmpty()) {
                e e1 = (e)this.c.removeFirst();
                e1.clear();
                int v1 = this.g;
                this.g = v1 + 1;
                this.e[v1] = e1;
            }
            while(!this.d.isEmpty()) {
                ((f)this.d.removeFirst()).release();
            }
            this.j = null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // v3.c
    public abstract String getName();

    @Override  // v3.c
    public void queueInputBuffer(Object object0) {
        this.queueInputBuffer(((e)object0));
    }

    public final void queueInputBuffer(e e0) {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            SubtitleDecoderException subtitleDecoderException0 = this.j;
            if(subtitleDecoderException0 != null) {
                throw subtitleDecoderException0;
            }
            a.checkArgument(e0 == this.i);
            this.c.addLast(e0);
            if(!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // v3.c
    public void release() {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            this.l = true;
            this.b.notify();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        try {
            this.a.join();
        }
        catch(InterruptedException unused_ex) {
            Thread.currentThread().interrupt();
        }
    }
}

