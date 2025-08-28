package p7;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.J;
import i7.a;
import k7.c;
import net.daum.android.cafe.k;
import net.daum.android.cafe.p;
import r7.b;
import r7.d;

public final class m implements b {
    public volatile c b;
    public final Object c;
    public final J d;

    public m(J j0) {
        super();
        this.c = new Object();
        this.d = j0;
    }

    public final c a() {
        d.checkNotNull(this.d.getHost(), "Hilt Fragments must be attached before creating the component.");
        d.checkState(this.d.getHost() instanceof b, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", new Object[]{this.d.getHost().getClass()});
        return ((p)((p)((k)(((l)a.get(this.d.getHost(), l.class)))).fragmentComponentBuilder()).fragment(this.d)).build();
    }

    public static ContextWrapper createContextWrapper(Context context0, J j0) {
        ContextWrapper contextWrapper0 = new s(((Context)d.checkNotNull(context0)));  // 初始化器: Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V
        r r0 = new r(((s)contextWrapper0));
        contextWrapper0.b = null;
        J j1 = (J)d.checkNotNull(j0);
        contextWrapper0.a = j1;
        j1.getLifecycle().addObserver(r0);
        return contextWrapper0;
    }

    public static ContextWrapper createContextWrapper(LayoutInflater layoutInflater0, J j0) {
        ContextWrapper contextWrapper0 = new s(((Context)d.checkNotNull(((LayoutInflater)d.checkNotNull(layoutInflater0)).getContext())));  // 初始化器: Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V
        r r0 = new r(((s)contextWrapper0));
        contextWrapper0.b = layoutInflater0;
        J j1 = (J)d.checkNotNull(j0);
        contextWrapper0.a = j1;
        j1.getLifecycle().addObserver(r0);
        return contextWrapper0;
    }

    public static final Context findActivity(Context context0) {
        while(context0 instanceof ContextWrapper && !(context0 instanceof Activity)) {
            context0 = ((ContextWrapper)context0).getBaseContext();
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

    public static final void initializeArguments(J j0) {
        d.checkNotNull(j0);
        if(j0.getArguments() == null) {
            j0.setArguments(new Bundle());
        }
    }
}

