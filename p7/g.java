package p7;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.N0;
import r7.b;

public final class g implements b {
    public final ComponentActivity b;
    public final ComponentActivity c;
    public volatile k7.b d;
    public final Object e;

    public g(ComponentActivity componentActivity0) {
        super();
        this.e = new Object();
        this.b = componentActivity0;
        this.c = componentActivity0;
    }

    @Override  // r7.b
    public Object generatedComponent() {
        return this.generatedComponent();
    }

    public k7.b generatedComponent() {
        if(this.d == null) {
            Object object0 = this.e;
            __monitor_enter(object0);
            try {
                if(this.d == null) {
                    c c0 = new c(this.c);
                    this.d = ((e)new N0(this.b, c0).get(e.class)).e;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return this.d;
    }

    public p getSavedStateHandleHolder() {
        c c0 = new c(this.c);
        return ((e)new N0(this.b, c0).get(e.class)).f;
    }
}

