package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.core.os.f;
import androidx.savedstate.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.U0;
import kotlin.jvm.internal.A;
import kotlin.t;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.j;

public final class r0 {
    public static final p0 Companion;
    public final LinkedHashMap a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final LinkedHashMap d;
    public final g e;
    public static final Class[] f;

    static {
        r0.Companion = new p0(null);
        r0.f = new Class[]{Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    }

    public r0() {
        super();
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new o0(this);
    }

    public r0(Map map0) {
        A.checkNotNullParameter(map0, "initialState");
        super();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        this.a = linkedHashMap0;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new o0(this);
        linkedHashMap0.putAll(map0);
    }

    public static Bundle a(r0 r00) {
        A.checkNotNullParameter(r00, "this$0");
        for(Object object0: G0.toMap(r00.b).entrySet()) {
            r00.set(((String)((Map.Entry)object0).getKey()), ((g)((Map.Entry)object0).getValue()).saveState());
        }
        LinkedHashMap linkedHashMap0 = r00.a;
        Set set0 = linkedHashMap0.keySet();
        ArrayList arrayList0 = new ArrayList(set0.size());
        ArrayList arrayList1 = new ArrayList(arrayList0.size());
        for(Object object1: set0) {
            arrayList0.add(((String)object1));
            arrayList1.add(linkedHashMap0.get(((String)object1)));
        }
        return f.bundleOf(new Pair[]{t.to("keys", arrayList0), t.to("values", arrayList1)});
    }

    public static final Class[] access$getACCEPTABLE_CLASSES$cp() {
        return r0.f;
    }

    public static final Map access$getFlows$p(r0 r00) {
        return r00.d;
    }

    public static final Map access$getRegular$p(r0 r00) {
        return r00.a;
    }

    public final X b(boolean z, String s, Object object0) {
        X x1;
        LinkedHashMap linkedHashMap0 = this.c;
        Object object1 = linkedHashMap0.get(s);
        X x0 = object1 instanceof X ? ((X)object1) : null;
        if(x0 != null) {
            return x0;
        }
        LinkedHashMap linkedHashMap1 = this.a;
        if(linkedHashMap1.containsKey(s)) {
            x1 = new q0(this, s, linkedHashMap1.get(s));
        }
        else if(z) {
            linkedHashMap1.put(s, object0);
            x1 = new q0(this, s, object0);
        }
        else {
            x1 = new q0(this, s);
        }
        linkedHashMap0.put(s, x1);
        return x1;
    }

    public final void clearSavedStateProvider(String s) {
        A.checkNotNullParameter(s, "key");
        this.b.remove(s);
    }

    public final boolean contains(String s) {
        A.checkNotNullParameter(s, "key");
        return this.a.containsKey(s);
    }

    public static final r0 createHandle(Bundle bundle0, Bundle bundle1) {
        return r0.Companion.createHandle(bundle0, bundle1);
    }

    public final Object get(String s) {
        A.checkNotNullParameter(s, "key");
        try {
            return this.a.get(s);
        }
        catch(ClassCastException unused_ex) {
            this.remove(s);
            return null;
        }
    }

    public final X getLiveData(String s) {
        A.checkNotNullParameter(s, "key");
        X x0 = this.b(false, s, null);
        A.checkNotNull(x0, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of androidx.lifecycle.SavedStateHandle.getLiveData>");
        return x0;
    }

    public final X getLiveData(String s, Object object0) {
        A.checkNotNullParameter(s, "key");
        return this.b(true, s, object0);
    }

    public final e0 getStateFlow(String s, Object object0) {
        A.checkNotNullParameter(s, "key");
        LinkedHashMap linkedHashMap0 = this.d;
        Object object1 = linkedHashMap0.get(s);
        if(object1 == null) {
            LinkedHashMap linkedHashMap1 = this.a;
            if(!linkedHashMap1.containsKey(s)) {
                linkedHashMap1.put(s, object0);
            }
            object1 = f0.MutableStateFlow(linkedHashMap1.get(s));
            linkedHashMap0.put(s, object1);
            linkedHashMap0.put(s, object1);
        }
        e0 e00 = j.asStateFlow(((P)object1));
        A.checkNotNull(e00, "null cannot be cast to non-null type kotlinx.coroutines.flow.StateFlow<T of androidx.lifecycle.SavedStateHandle.getStateFlow>");
        return e00;
    }

    public final Set keys() {
        return U0.plus(U0.plus(this.a.keySet(), this.b.keySet()), this.c.keySet());
    }

    public final Object remove(String s) {
        A.checkNotNullParameter(s, "key");
        Object object0 = this.a.remove(s);
        q0 q00 = (q0)this.c.remove(s);
        if(q00 != null) {
            q00.detach();
        }
        this.d.remove(s);
        return object0;
    }

    public final g savedStateProvider() {
        return this.e;
    }

    public final void set(String s, Object object0) {
        A.checkNotNullParameter(s, "key");
        if(r0.Companion.validateValue(object0)) {
            Object object1 = this.c.get(s);
            X x0 = object1 instanceof X ? ((X)object1) : null;
            if(x0 == null) {
                this.a.put(s, object0);
            }
            else {
                x0.setValue(object0);
            }
            P p0 = (P)this.d.get(s);
            if(p0 != null) {
                ((StateFlowImpl)p0).setValue(object0);
            }
            return;
        }
        A.checkNotNull(object0);
        throw new IllegalArgumentException("Can\'t put value with type " + object0.getClass() + " into saved state");
    }

    public final void setSavedStateProvider(String s, g g0) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(g0, "provider");
        this.b.put(s, g0);
    }
}

