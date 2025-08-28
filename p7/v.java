package p7;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import i7.a;
import net.daum.android.cafe.G;
import net.daum.android.cafe.i0;
import net.daum.android.cafe.k;
import net.daum.android.cafe.s;
import r7.b;
import r7.d;

public final class v implements b {
    public volatile Object b;
    public final Object c;
    public final boolean d;
    public final View e;

    public v(View view0, boolean z) {
        super();
        this.c = new Object();
        this.e = view0;
        this.d = z;
    }

    public final Object a() {
        b b0 = this.b(false);
        View view0 = this.e;
        return this.d ? ((i0)((i0)((s)(((u)a.get(b0, u.class)))).viewWithFragmentComponentBuilder()).view(view0)).build() : ((G)((G)((k)(((t)a.get(b0, t.class)))).viewComponentBuilder()).view(view0)).build();
    }

    public final b b(boolean z) {
        View view0 = this.e;
        Class class0 = b.class;
        if(this.d) {
            Context context0 = this.c(p7.s.class, z);
            if(context0 instanceof p7.s) {
                d.checkNotNull(((p7.s)context0).a, "The fragment has already been destroyed.");
                return (b)((p7.s)context0).a;
            }
            if(z) {
                return null;
            }
            Context context1 = this.c(class0, false);
            d.checkState(!(context1 instanceof b), "%s, @WithFragmentBindings Hilt view must be attached to an @AndroidEntryPoint Fragment. Was attached to context %s", new Object[]{view0.getClass(), context1.getClass().getName()});
        }
        else {
            Context context2 = this.c(class0, z);
            if(context2 instanceof b) {
                return (b)context2;
            }
            if(z) {
                return null;
            }
        }
        throw new IllegalStateException(view0.getClass() + ", Hilt view must be attached to an @AndroidEntryPoint Fragment or Activity.");
    }

    public final Context c(Class class0, boolean z) {
        View view0 = this.e;
        Context context0;
        for(context0 = view0.getContext(); context0 instanceof ContextWrapper && !class0.isInstance(context0); context0 = ((ContextWrapper)context0).getBaseContext()) {
        }
        if(context0 == m7.a.getApplication(context0.getApplicationContext())) {
            d.checkState(z, "%s, Hilt view cannot be created using the application context. Use a Hilt Fragment or Activity context.", new Object[]{view0.getClass()});
            return null;
        }
        return context0;
    }

    @Override  // r7.b
    public Object generatedComponent() {
        if(this.b == null) {
            Object object0 = this.c;
            __monitor_enter(object0);
            try {
                if(this.b == null) {
                    this.b = this.a();
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return this.b;
    }

    public b maybeGetParentComponentManager() {
        return this.b(true);
    }
}

