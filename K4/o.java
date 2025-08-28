package k4;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer.FrameCallback;
import android.view.Choreographer;
import j4.Y;

public final class o implements Handler.Callback, Choreographer.FrameCallback {
    public final Handler b;
    public Choreographer c;
    public int d;
    public static final o e;
    public volatile long sampledVsyncTimeNs;

    static {
        o.e = new o();
    }

    public o() {
        super();
        this.sampledVsyncTimeNs = 0x8000000000000001L;
        HandlerThread handlerThread0 = new HandlerThread("ChoreographerOwner:Handler");
        handlerThread0.start();
        Handler handler0 = Y.createHandler(handlerThread0.getLooper(), this);
        this.b = handler0;
        handler0.sendEmptyMessage(0);
    }

    public void addObserver() {
        this.b.sendEmptyMessage(1);
    }

    @Override  // android.view.Choreographer$FrameCallback
    public void doFrame(long v) {
        this.sampledVsyncTimeNs = v;
        this.c.postFrameCallbackDelayed(this, 500L);
    }

    public static o getInstance() {
        return o.e;
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
        int v = message0.what;
        switch(v) {
            case 0: {
                this.c = Choreographer.getInstance();
                return true;
            }
            case 1: {
                int v2 = this.d + 1;
                this.d = v2;
                if(v2 == 1) {
                    this.c.postFrameCallback(this);
                }
                return true;
            }
            default: {
                if(v != 2) {
                    return false;
                }
                int v1 = this.d - 1;
                this.d = v1;
                if(v1 == 0) {
                    this.c.removeFrameCallback(this);
                    this.sampledVsyncTimeNs = 0x8000000000000001L;
                }
                return true;
            }
        }
    }

    public void removeObserver() {
        this.b.sendEmptyMessage(2);
    }
}

