package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.V;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public final class z {
    public static final int UNSET = -1;
    public final SparseIntArray a;
    public final HashMap b;

    public z() {
        super();
        this.a = new SparseIntArray();
        this.b = new HashMap();
    }

    public void addListener(int v, y y0) {
        HashMap hashMap0 = this.b;
        HashSet hashSet0 = (HashSet)hashMap0.get(v);
        if(hashSet0 == null) {
            hashSet0 = new HashSet();
            hashMap0.put(v, hashSet0);
        }
        hashSet0.add(new WeakReference(y0));
    }

    public void clearListeners() {
        this.b.clear();
    }

    public void fireNewValue(int v, int v1) {
        SparseIntArray sparseIntArray0 = this.a;
        int v2 = sparseIntArray0.get(v, -1);
        if(v2 == v1) {
            return;
        }
        sparseIntArray0.put(v, v1);
        HashSet hashSet0 = (HashSet)this.b.get(v);
        if(hashSet0 == null) {
            return;
        }
        boolean z = false;
        for(Object object0: hashSet0) {
            y y0 = (y)((WeakReference)object0).get();
            if(y0 == null) {
                z = true;
            }
            else {
                ((V)y0).onNewValue(v, v1, v2);
            }
        }
        if(z) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object1: hashSet0) {
                WeakReference weakReference0 = (WeakReference)object1;
                if(((y)weakReference0.get()) == null) {
                    arrayList0.add(weakReference0);
                }
            }
            hashSet0.removeAll(arrayList0);
        }
    }

    public int getValue(int v) {
        return this.a.get(v, -1);
    }

    public void removeListener(int v, y y0) {
        HashSet hashSet0 = (HashSet)this.b.get(v);
        if(hashSet0 == null) {
            return;
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: hashSet0) {
            WeakReference weakReference0 = (WeakReference)object0;
            y y1 = (y)weakReference0.get();
            if(y1 == null || y1 == y0) {
                arrayList0.add(weakReference0);
            }
        }
        hashSet0.removeAll(arrayList0);
    }

    public void removeListener(y y0) {
        for(Object object0: this.b.keySet()) {
            this.removeListener(((int)(((Integer)object0))), y0);
        }
    }
}

