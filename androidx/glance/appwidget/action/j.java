package androidx.glance.appwidget.action;

import a1.f;
import android.content.Context;
import androidx.glance.v;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j {
    public j(s s0) {
        super();
    }

    public final Object run(Context context0, String s, v v0, f f0, d d0) {
        Class class0 = Class.forName(s);
        if(!a.class.isAssignableFrom(class0)) {
            throw new IllegalStateException("Provided class must implement ActionCallback.");
        }
        Object object0 = class0.getDeclaredConstructor(null).newInstance(null);
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.glance.appwidget.action.ActionCallback");
        Object object1 = ((a)object0).onAction(context0, v0, f0, d0);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }
}

