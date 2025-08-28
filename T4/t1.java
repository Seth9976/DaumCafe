package t4;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.collection.f;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.internal.common.j;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map.Entry;
import java.util.Map;
import java.util.WeakHashMap;

public final class t1 extends J implements k {
    public final Map b;
    public int c;
    public Bundle d;
    public static final WeakHashMap e;

    static {
        t1.e = new WeakHashMap();
    }

    public t1() {
        super();
        this.b = Collections.synchronizedMap(new f());
        this.c = 0;
    }

    @Override  // t4.k
    public final void addCallback(String s, LifecycleCallback lifecycleCallback0) {
        Map map0 = this.b;
        if(map0.containsKey(s)) {
            throw new IllegalArgumentException("LifecycleCallback with tag " + s + " already added to this fragment.");
        }
        map0.put(s, lifecycleCallback0);
        if(this.c > 0) {
            new j(Looper.getMainLooper()).post(new s1(this, lifecycleCallback0, s));
        }
    }

    @Override  // androidx.fragment.app.J
    public final void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        super.dump(s, fileDescriptor0, printWriter0, arr_s);
        for(Object object0: this.b.values()) {
            ((LifecycleCallback)object0).dump(s, fileDescriptor0, printWriter0, arr_s);
        }
    }

    @Override  // t4.k
    public final LifecycleCallback getCallbackOrNull(String s, Class class0) {
        return (LifecycleCallback)class0.cast(this.b.get(s));
    }

    @Override  // t4.k
    public final Activity getLifecycleActivity() {
        return this.getActivity();
    }

    @Override  // t4.k
    public final boolean isCreated() {
        return this.c > 0;
    }

    @Override  // t4.k
    public final boolean isStarted() {
        return this.c >= 2;
    }

    @Override  // androidx.fragment.app.J
    public final void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        for(Object object0: this.b.values()) {
            ((LifecycleCallback)object0).onActivityResult(v, v1, intent0);
        }
    }

    @Override  // androidx.fragment.app.J
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.c = 1;
        this.d = bundle0;
        for(Object object0: this.b.entrySet()) {
            ((LifecycleCallback)((Map.Entry)object0).getValue()).onCreate((bundle0 == null ? null : bundle0.getBundle(((String)((Map.Entry)object0).getKey()))));
        }
    }

    @Override  // androidx.fragment.app.J
    public final void onDestroy() {
        super.onDestroy();
        this.c = 5;
        for(Object object0: this.b.values()) {
            ((LifecycleCallback)object0).onDestroy();
        }
    }

    @Override  // androidx.fragment.app.J
    public final void onResume() {
        super.onResume();
        this.c = 3;
        for(Object object0: this.b.values()) {
            ((LifecycleCallback)object0).onResume();
        }
    }

    @Override  // androidx.fragment.app.J
    public final void onSaveInstanceState(Bundle bundle0) {
        super.onSaveInstanceState(bundle0);
        if(bundle0 == null) {
            return;
        }
        for(Object object0: this.b.entrySet()) {
            Bundle bundle1 = new Bundle();
            ((LifecycleCallback)((Map.Entry)object0).getValue()).onSaveInstanceState(bundle1);
            bundle0.putBundle(((String)((Map.Entry)object0).getKey()), bundle1);
        }
    }

    @Override  // androidx.fragment.app.J
    public final void onStart() {
        super.onStart();
        this.c = 2;
        for(Object object0: this.b.values()) {
            ((LifecycleCallback)object0).onStart();
        }
    }

    @Override  // androidx.fragment.app.J
    public final void onStop() {
        super.onStop();
        this.c = 4;
        for(Object object0: this.b.values()) {
            ((LifecycleCallback)object0).onStop();
        }
    }

    public static t1 zzc(O o0) {
        t1 t11;
        WeakHashMap weakHashMap0 = t1.e;
        WeakReference weakReference0 = (WeakReference)weakHashMap0.get(o0);
        if(weakReference0 != null) {
            t1 t10 = (t1)weakReference0.get();
            if(t10 != null) {
                return t10;
            }
        }
        try {
            t11 = (t1)o0.getSupportFragmentManager().findFragmentByTag("SupportLifecycleFragmentImpl");
        }
        catch(ClassCastException classCastException0) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", classCastException0);
        }
        if(t11 == null || t11.isRemoving()) {
            t11 = new t1();
            o0.getSupportFragmentManager().beginTransaction().add(t11, "SupportLifecycleFragmentImpl").commitAllowingStateLoss();
        }
        weakHashMap0.put(o0, new WeakReference(t11));
        return t11;
    }
}

