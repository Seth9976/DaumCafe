package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;

public final class b0 {
    public boolean a;
    public final Handler b;

    public b0() {
        super();
        this.b = new Handler(Looper.getMainLooper(), new a0());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void a(X x0, boolean z) {
        __monitor_enter(this);
        try {
            if(this.a || z) {
                this.b.obtainMessage(1, x0).sendToTarget();
            }
            else {
                this.a = true;
                x0.recycle();
                this.a = false;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

