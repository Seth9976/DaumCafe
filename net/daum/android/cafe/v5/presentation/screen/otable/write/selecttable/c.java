package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import android.os.Bundle;
import androidx.lifecycle.J0;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;
import o7.d;
import p7.b;
import p7.p;

public abstract class c extends CafeNewBaseAppCompatActivity implements r7.c {
    public p t;
    public volatile b u;
    public final Object v;
    public boolean w;

    public c() {
        super();
        this.v = new Object();
        this.w = false;
        this.addOnContextAvailableListener(new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.b(((OtableWriteSelectTableActivity)this)));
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
        return d.getActivityFactory(this, super.getDefaultViewModelProviderFactory());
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

