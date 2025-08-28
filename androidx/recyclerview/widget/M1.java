package androidx.recyclerview.widget;

import M0.a;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

public final class m1 {
    public final SparseArray a;
    public int b;
    public final Set c;

    public m1() {
        super();
        this.a = new SparseArray();
        this.b = 0;
        this.c = Collections.newSetFromMap(new IdentityHashMap());
    }

    public final l1 a(int v) {
        SparseArray sparseArray0 = this.a;
        l1 l10 = (l1)sparseArray0.get(v);
        if(l10 == null) {
            l10 = new l1();
            sparseArray0.put(v, l10);
        }
        return l10;
    }

    public void clear() {
        for(int v = 0; true; ++v) {
            SparseArray sparseArray0 = this.a;
            if(v >= sparseArray0.size()) {
                break;
            }
            l1 l10 = (l1)sparseArray0.valueAt(v);
            for(Object object0: l10.a) {
                a.callPoolingContainerOnRelease(((z1)object0).itemView);
            }
            l10.a.clear();
        }
    }

    public z1 getRecycledView(int v) {
        l1 l10 = (l1)this.a.get(v);
        if(l10 != null) {
            ArrayList arrayList0 = l10.a;
            if(!arrayList0.isEmpty()) {
                for(int v1 = arrayList0.size() - 1; v1 >= 0; --v1) {
                    if(!((z1)arrayList0.get(v1)).isAttachedToTransitionOverlay()) {
                        return (z1)arrayList0.remove(v1);
                    }
                }
            }
        }
        return null;
    }

    public int getRecycledViewCount(int v) {
        return this.a(v).a.size();
    }

    public void putRecycledView(z1 z10) {
        int v = z10.getItemViewType();
        ArrayList arrayList0 = this.a(v).a;
        if(((l1)this.a.get(v)).b <= arrayList0.size()) {
            a.callPoolingContainerOnRelease(z10.itemView);
            return;
        }
        if(RecyclerView.sDebugAssertionsEnabled && arrayList0.contains(z10)) {
            throw new IllegalArgumentException("this scrap item already exists");
        }
        z10.resetInternal();
        arrayList0.add(z10);
    }

    public void setMaxRecycledViews(int v, int v1) {
        l1 l10 = this.a(v);
        l10.b = v1;
        ArrayList arrayList0 = l10.a;
        while(arrayList0.size() > v1) {
            arrayList0.remove(arrayList0.size() - 1);
        }
    }
}

