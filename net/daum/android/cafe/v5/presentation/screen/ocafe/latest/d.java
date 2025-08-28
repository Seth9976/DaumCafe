package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import android.os.Bundle;
import androidx.lifecycle.J0;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;
import p7.b;
import p7.p;
import r7.c;

public abstract class d extends CafeNewBaseAppCompatActivity implements c {
    public p t;
    public volatile b u;
    public final Object v;
    public boolean w;

    public d() {
        super();
        this.v = new Object();
        this.w = false;
        this.addOnContextAvailableListener(new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.c(((OcafeLatestPostActivity)this)));
    }

    public final b componentManager() {
        if(this.u == null) {
            Object object0 = this.v;
            __monitor_enter(object0);
            try {
                if(this.u == null) {
                    this.u = new b(this);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return this.u;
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
        return o7.d.getActivityFactory(this, super.getDefaultViewModelProviderFactory());
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.getApplication() instanceof r7.b) {
            p p0 = this.componentManager().getSavedStateHandleHolder();
            this.t = p0;
            if(p0.isInvalid()) {
                this.t.setExtras(this.getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onDestroy() {
        super.onDestroy();
        p p0 = this.t;
        if(p0 != null) {
            p0.clear();
        }
    }
}

