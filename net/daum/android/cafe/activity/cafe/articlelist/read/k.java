package net.daum.android.cafe.activity.cafe.articlelist.read;

import U7.l;
import android.view.View;
import androidx.lifecycle.F;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.y;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

public final class k {
    public static final int $stable = 8;
    public l a;
    public View b;
    public N0 c;
    public j d;
    public l e;
    public ReadUnreadCheckable f;

    public k(l l0) {
        super();
        this.a = l0;
    }

    public static final void access$cancel(k k0, View view0) {
        k0.getClass();
        Object object0 = view0.getTag();
        N0 n00 = object0 instanceof N0 ? ((N0)object0) : null;
        if(n00 != null && n00.isActive()) {
            L0.cancel$default(n00, null, 1, null);
        }
    }

    public static final void access$clear(k k0) {
        k0.b = null;
        k0.c = null;
        k0.f = null;
        k0.a = null;
        k0.e = null;
    }

    public static final N0 access$collect(k k0) {
        F f0 = k0.b == null ? null : ViewTreeLifecycleOwner.get(k0.b);
        if(f0 != null) {
            y y0 = f0.getLifecycle();
            if(y0 != null) {
                LifecycleCoroutineScope lifecycleCoroutineScope0 = LifecycleKt.getCoroutineScope(y0);
                return lifecycleCoroutineScope0 == null ? null : kotlinx.coroutines.l.launch$default(lifecycleCoroutineScope0, null, null, new ReadUnreadExecutor.Builder.collect.1(k0, null), 3, null);
            }
        }
        return null;
    }

    public static final void access$detachStateListener(k k0, View view0) {
        j j0 = k0.d;
        if(j0 != null) {
            view0.removeOnAttachStateChangeListener(j0);
        }
    }

    public static final l access$getAction$p(k k0) {
        return k0.e;
    }

    public static final ReadUnreadCheckable access$getArticle$p(k k0) {
        return k0.f;
    }

    public static final N0 access$getJob$p(k k0) {
        return k0.c;
    }

    public static final l access$getRequestor$p(k k0) {
        return k0.a;
    }

    public static final void access$setJob$p(k k0, N0 n00) {
        k0.c = n00;
    }

    public final void callback(l l0) {
        A.checkNotNullParameter(l0, "action");
        this.e = l0;
    }

    public final void content(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "article");
        this.f = readUnreadCheckable0;
    }

    public final void into(View view0) {
        A.checkNotNullParameter(view0, "view");
        this.b = view0;
        j j0 = new j(this);
        this.d = j0;
        if(view0 != null) {
            view0.addOnAttachStateChangeListener(j0);
        }
    }
}

