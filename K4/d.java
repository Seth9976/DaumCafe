package k4;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.android.exoplayer2.video.DummySurface;
import j4.a;
import j4.j;
import j4.v;

public final class d extends HandlerThread implements Handler.Callback {
    public j b;
    public Handler c;
    public Error d;
    public RuntimeException e;
    public DummySurface f;

    public d() {
        super("dummySurface");
    }

    public final void a(int v) {
        a.checkNotNull(this.b);
        this.b.init(v);
        this.f = new DummySurface(this, this.b.getSurfaceTexture(), v != 0);
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
        switch(message0.what) {
            case 1: {
                try {
                    try {
                        this.a(message0.arg1);
                        goto label_34;
                    }
                    catch(RuntimeException runtimeException0) {
                    }
                    catch(Error error0) {
                        goto label_15;
                    }
                    v.e("DummySurface", "Failed to initialize dummy surface", runtimeException0);
                    this.e = runtimeException0;
                }
                catch(Throwable throwable0) {
                    goto label_26;
                }
                __monitor_enter(this);
                try {
                    this.notify();
                }
                catch(Throwable throwable1) {
                    __monitor_exit(this);
                    throw throwable1;
                }
                __monitor_exit(this);
                try {
                    return true;
                }
                catch(Throwable throwable1) {
                    __monitor_exit(this);
                    throw throwable1;
                }
                try {
                label_15:
                    v.e("DummySurface", "Failed to initialize dummy surface", error0);
                    this.d = error0;
                }
                catch(Throwable throwable0) {
                    goto label_26;
                }
                __monitor_enter(this);
                try {
                    this.notify();
                }
                catch(Throwable throwable2) {
                    __monitor_exit(this);
                    throw throwable2;
                }
                __monitor_exit(this);
                return true;
            label_26:
                __monitor_enter(this);
                try {
                    this.notify();
                }
                catch(Throwable throwable3) {
                    __monitor_exit(this);
                    throw throwable3;
                }
                __monitor_exit(this);
                throw throwable0;
            label_34:
                __monitor_enter(this);
                try {
                    this.notify();
                }
                catch(Throwable throwable4) {
                    __monitor_exit(this);
                    throw throwable4;
                }
                __monitor_exit(this);
                return true;
            }
            case 2: {
                try {
                    a.checkNotNull(this.b);
                    this.b.release();
                }
                catch(Throwable throwable5) {
                    try {
                        v.e("DummySurface", "Failed to release dummy surface", throwable5);
                    }
                    catch(Throwable throwable6) {
                        this.quit();
                        throw throwable6;
                    }
                }
                this.quit();
                return true;
            }
            default: {
                return true;
            }
        }
    }

    public DummySurface init(int v) {
        this.start();
        Handler handler0 = new Handler(this.getLooper(), this);
        this.c = handler0;
        this.b = new j(handler0);
        __monitor_enter(this);
        try {
            boolean z = false;
            this.c.obtainMessage(1, v, 0).sendToTarget();
            while(this.f == null && this.e == null && this.d == null) {
                try {
                    this.wait();
                }
                catch(InterruptedException unused_ex) {
                    z = true;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        if(z) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException0 = this.e;
        if(runtimeException0 != null) {
            throw runtimeException0;
        }
        Error error0 = this.d;
        if(error0 != null) {
            throw error0;
        }
        return (DummySurface)a.checkNotNull(this.f);
    }

    public void release() {
        a.checkNotNull(this.c);
        this.c.sendEmptyMessage(2);
    }
}

