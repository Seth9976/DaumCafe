package net.daum.android.cafe.activity.write.memo;

import android.os.Bundle;
import androidx.lifecycle.J0;
import net.daum.android.cafe.activity.a;
import o7.d;
import p7.b;
import p7.p;

public abstract class c extends a implements r7.c {
    public p r;
    public volatile b s;
    public final Object t;
    public boolean u;

    public c() {
        super();
        this.t = new Object();
        this.u = false;
        this.addOnContextAvailableListener(new net.daum.android.cafe.activity.write.memo.b(((WriteMemoActivity)this)));
    }

    public final b componentManager() {
        if(this.s == null) {
            Object object0 = this.t;
            __monitor_enter(object0);
            try {
                if(this.s == null) {
                    this.s = new b(this);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return this.s;
    }

    @Override  // r7.c
    public r7.b componentManager() {
        return this.componentManager();
    }

    @Override  // r7.c
    public final Object generatedComponent() {
        return this.componentManager().generatedComponent();
    }

    @Override  // androidx.activity.ComponentActivity
    public J0 getDefaultViewModelProviderFactory() {
        return d.getActivityFactory(this, super.getDefaultViewModelProviderFactory());
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.getApplication() instanceof r7.b) {
            p p0 = this.componentManager().getSavedStateHandleHolder();
            this.r = p0;
            if(p0.isInvalid()) {
                this.r.setExtras(this.getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onDestroy() {
        super.onDestroy();
        p p0 = this.r;
        if(p0 != null) {
            p0.clear();
        }
    }
}

