package androidx.fragment.app;

import H1.w;
import android.view.View;
import androidx.collection.f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import s0.z1;

public final class R0 {
    public static final R0 INSTANCE;
    public static final Z0 PLATFORM_IMPL;
    public static final Z0 SUPPORT_IMPL;

    static {
        R0.INSTANCE = new R0();  // 初始化器: Ljava/lang/Object;-><init>()V
        R0.PLATFORM_IMPL = new X0();  // 初始化器: Landroidx/fragment/app/Z0;-><init>()V
        Z0 z00 = null;
        try {
            A.checkNotNull(w.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            z00 = (Z0)w.class.getDeclaredConstructor(null).newInstance(null);
        }
        catch(Exception unused_ex) {
        }
        R0.SUPPORT_IMPL = z00;
    }

    public static final void callSharedElementStartEnd(J j0, J j1, boolean z, f f0, boolean z1) {
        A.checkNotNullParameter(j0, "inFragment");
        A.checkNotNullParameter(j1, "outFragment");
        A.checkNotNullParameter(f0, "sharedElements");
        z1 z10 = z ? j1.getEnterTransitionCallback() : j0.getEnterTransitionCallback();
        if(z10 != null) {
            ArrayList arrayList0 = new ArrayList(f0.size());
            for(Object object0: f0.entrySet()) {
                arrayList0.add(((View)((Map.Entry)object0).getValue()));
            }
            ArrayList arrayList1 = new ArrayList(f0.size());
            for(Object object1: f0.entrySet()) {
                arrayList1.add(((String)((Map.Entry)object1).getKey()));
            }
            if(z1) {
                z10.onSharedElementStart(arrayList1, arrayList0, null);
                return;
            }
            z10.onSharedElementEnd(arrayList1, arrayList0, null);
        }
    }

    public static final String findKeyForValue(f f0, String s) {
        A.checkNotNullParameter(f0, "<this>");
        A.checkNotNullParameter(s, "value");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: f0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(A.areEqual(map$Entry0.getValue(), s)) {
                linkedHashMap0.put(map$Entry0.getKey(), map$Entry0.getValue());
            }
        }
        ArrayList arrayList0 = new ArrayList(linkedHashMap0.size());
        for(Object object1: linkedHashMap0.entrySet()) {
            arrayList0.add(((String)((Map.Entry)object1).getKey()));
        }
        return (String)s0.firstOrNull(arrayList0);
    }

    public static final void retainValues(f f0, f f1) {
        A.checkNotNullParameter(f0, "<this>");
        A.checkNotNullParameter(f1, "namedViews");
        for(int v = f0.size() - 1; -1 < v; --v) {
            if(!f1.containsKey(((String)f0.valueAt(v)))) {
                f0.removeAt(v);
            }
        }
    }

    public static final void setViewVisibility(List list0, int v) {
        A.checkNotNullParameter(list0, "views");
        for(Object object0: list0) {
            ((View)object0).setVisibility(v);
        }
    }

    public static final boolean supportsTransition() {
        return R0.PLATFORM_IMPL != null || R0.SUPPORT_IMPL != null;
    }
}

