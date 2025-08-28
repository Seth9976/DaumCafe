package androidx.recyclerview.widget;

import B.e;
import android.util.Log;
import android.util.Pair;
import android.view.ViewGroup;
import androidx.core.util.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;

public final class u implements B0 {
    public final s a;
    public final f2 b;
    public final ArrayList c;
    public final IdentityHashMap d;
    public final ArrayList e;
    public t f;
    public final ConcatAdapter.Config.StableIdMode g;
    public final M1 h;

    public u(s s0, r r0) {
        super();
        this.c = new ArrayList();
        this.d = new IdentityHashMap();
        this.e = new ArrayList();
        this.f = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.a = s0;
        this.b = r0.isolateViewTypes ? new b2() : new d2();
        ConcatAdapter.Config.StableIdMode concatAdapter$Config$StableIdMode0 = r0.stableIdMode;
        this.g = concatAdapter$Config$StableIdMode0;
        if(concatAdapter$Config$StableIdMode0 == ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS) {
            this.h = new I1();
            return;
        }
        if(concatAdapter$Config$StableIdMode0 == ConcatAdapter.Config.StableIdMode.ISOLATED_STABLE_IDS) {
            this.h = new G1();
            return;
        }
        if(concatAdapter$Config$StableIdMode0 != ConcatAdapter.Config.StableIdMode.SHARED_STABLE_IDS) {
            throw new IllegalArgumentException("unknown stable id mode");
        }
        this.h = new K1();
    }

    public final boolean a(int v, Q0 q00) {
        ArrayList arrayList0 = this.e;
        if(v < 0 || v > arrayList0.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + arrayList0.size() + ". Given:" + v);
        }
        if(this.hasStableIds()) {
            l.checkArgument(q00.hasStableIds(), "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS");
        }
        else if(q00.hasStableIds()) {
            Log.w("ConcatAdapter", "Stable ids in the adapter will be ignored as the ConcatAdapter is configured not to have stable ids");
        }
        int v1 = this.f(q00);
        if((v1 == -1 ? null : ((C0)arrayList0.get(v1))) != null) {
            return false;
        }
        L1 l10 = this.h.createStableIdLookup();
        C0 c00 = new C0(q00, this, this.b, l10);
        arrayList0.add(v, c00);
        for(Object object0: this.c) {
            RecyclerView recyclerView0 = (RecyclerView)((WeakReference)object0).get();
            if(recyclerView0 != null) {
                q00.onAttachedToRecyclerView(recyclerView0);
            }
        }
        if(c00.d > 0) {
            int v2 = this.c(c00);
            this.a.notifyItemRangeInserted(v2, c00.d);
        }
        this.b();
        return true;
    }

    public final void b() {
        RecyclerView.Adapter.StateRestorationPolicy recyclerView$Adapter$StateRestorationPolicy2;
        for(Object object0: this.e) {
            RecyclerView.Adapter.StateRestorationPolicy recyclerView$Adapter$StateRestorationPolicy0 = ((C0)object0).adapter.getStateRestorationPolicy();
            RecyclerView.Adapter.StateRestorationPolicy recyclerView$Adapter$StateRestorationPolicy1 = RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
            if(recyclerView$Adapter$StateRestorationPolicy0 != recyclerView$Adapter$StateRestorationPolicy1 && (recyclerView$Adapter$StateRestorationPolicy0 != RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY || ((C0)object0).d != 0)) {
                continue;
            }
            recyclerView$Adapter$StateRestorationPolicy2 = recyclerView$Adapter$StateRestorationPolicy1;
            goto label_9;
        }
        recyclerView$Adapter$StateRestorationPolicy2 = RecyclerView.Adapter.StateRestorationPolicy.ALLOW;
    label_9:
        s s0 = this.a;
        if(recyclerView$Adapter$StateRestorationPolicy2 != s0.getStateRestorationPolicy()) {
            s0.a(recyclerView$Adapter$StateRestorationPolicy2);
        }
    }

    public final int c(C0 c00) {
        int v = 0;
        for(Object object0: this.e) {
            if(((C0)object0) == c00) {
                break;
            }
            v += ((C0)object0).d;
        }
        return v;
    }

    public boolean canRestoreState() {
        for(Object object0: this.e) {
            if(!((C0)object0).adapter.canRestoreState()) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public final t d(int v) {
        t t0 = this.f;
        if(t0.c) {
            t0 = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        else {
            t0.c = true;
        }
        int v1 = v;
        for(Object object0: this.e) {
            C0 c00 = (C0)object0;
            int v2 = c00.d;
            if(v2 > v1) {
                t0.a = c00;
                t0.b = v1;
                break;
            }
            v1 -= v2;
        }
        if(t0.a == null) {
            throw new IllegalArgumentException("Cannot find wrapper for " + v);
        }
        return t0;
    }

    public final C0 e(z1 z10) {
        C0 c00 = (C0)this.d.get(z10);
        if(c00 == null) {
            throw new IllegalStateException("Cannot find wrapper for " + z10 + ", seems like it is not bound by this adapter: " + this);
        }
        return c00;
    }

    public final int f(Q0 q00) {
        ArrayList arrayList0 = this.e;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((C0)arrayList0.get(v1)).adapter == q00) {
                return v1;
            }
        }
        return -1;
    }

    public Q0 getBoundAdapter(z1 z10) {
        C0 c00 = (C0)this.d.get(z10);
        return c00 == null ? null : c00.adapter;
    }

    public List getCopyOfAdapters() {
        ArrayList arrayList0 = this.e;
        if(arrayList0.isEmpty()) {
            return Collections.emptyList();
        }
        List list0 = new ArrayList(arrayList0.size());
        for(Object object0: arrayList0) {
            ((ArrayList)list0).add(((C0)object0).adapter);
        }
        return list0;
    }

    public long getItemId(int v) {
        t t0 = this.d(v);
        long v1 = t0.a.getItemId(t0.b);
        t0.c = false;
        t0.a = null;
        t0.b = -1;
        this.f = t0;
        return v1;
    }

    public int getItemViewType(int v) {
        t t0 = this.d(v);
        int v1 = t0.a.a.localToGlobal(t0.a.adapter.getItemViewType(t0.b));
        t0.c = false;
        t0.a = null;
        t0.b = -1;
        this.f = t0;
        return v1;
    }

    public int getLocalAdapterPosition(Q0 q00, z1 z10, int v) {
        C0 c00 = (C0)this.d.get(z10);
        if(c00 == null) {
            return -1;
        }
        int v1 = v - this.c(c00);
        int v2 = c00.adapter.getItemCount();
        if(v1 >= 0 && v1 < v2) {
            return c00.adapter.findRelativeAdapterPositionIn(q00, z10, v1);
        }
        StringBuilder stringBuilder0 = e.t(v1, v2, "Detected inconsistent adapter updates. The local position of the view holder maps to ", " which is out of bounds for the adapter with size ", ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:");
        stringBuilder0.append(z10);
        stringBuilder0.append("adapter:");
        stringBuilder0.append(q00);
        throw new IllegalStateException(stringBuilder0.toString());
    }

    public int getTotalCount() {
        int v = 0;
        for(Object object0: this.e) {
            v += ((C0)object0).d;
        }
        return v;
    }

    public Pair getWrappedAdapterAndPosition(int v) {
        t t0 = this.d(v);
        Pair pair0 = new Pair(t0.a.adapter, t0.b);
        t0.c = false;
        t0.a = null;
        t0.b = -1;
        this.f = t0;
        return pair0;
    }

    public boolean hasStableIds() {
        return this.g != ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView0) {
        ArrayList arrayList0 = this.c;
        for(Object object0: arrayList0) {
            if(((WeakReference)object0).get() == recyclerView0) {
                return;
            }
            if(false) {
                break;
            }
        }
        arrayList0.add(new WeakReference(recyclerView0));
        for(Object object1: this.e) {
            ((C0)object1).adapter.onAttachedToRecyclerView(recyclerView0);
        }
    }

    public void onBindViewHolder(z1 z10, int v) {
        t t0 = this.d(v);
        this.d.put(z10, t0.a);
        t0.a.adapter.bindViewHolder(z10, t0.b);
        t0.c = false;
        t0.a = null;
        t0.b = -1;
        this.f = t0;
    }

    @Override  // androidx.recyclerview.widget.B0
    public void onChanged(C0 c00) {
        this.a.notifyDataSetChanged();
        this.b();
    }

    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        C0 c00 = this.b.getWrapperForGlobalType(v);
        int v1 = c00.a.globalToLocal(v);
        return c00.adapter.onCreateViewHolder(viewGroup0, v1);
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView0) {
        ArrayList arrayList0 = this.c;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            WeakReference weakReference0 = (WeakReference)arrayList0.get(v);
            if(weakReference0.get() == null) {
                arrayList0.remove(v);
            }
            else if(weakReference0.get() == recyclerView0) {
                arrayList0.remove(v);
                break;
            }
        }
        for(Object object0: this.e) {
            ((C0)object0).adapter.onDetachedFromRecyclerView(recyclerView0);
        }
    }

    public boolean onFailedToRecycleView(z1 z10) {
        IdentityHashMap identityHashMap0 = this.d;
        C0 c00 = (C0)identityHashMap0.get(z10);
        if(c00 == null) {
            throw new IllegalStateException("Cannot find wrapper for " + z10 + ", seems like it is not bound by this adapter: " + this);
        }
        identityHashMap0.remove(z10);
        return c00.adapter.onFailedToRecycleView(z10);
    }

    @Override  // androidx.recyclerview.widget.B0
    public void onItemRangeChanged(C0 c00, int v, int v1) {
        int v2 = this.c(c00);
        this.a.notifyItemRangeChanged(v + v2, v1);
    }

    @Override  // androidx.recyclerview.widget.B0
    public void onItemRangeChanged(C0 c00, int v, int v1, Object object0) {
        int v2 = this.c(c00);
        this.a.notifyItemRangeChanged(v + v2, v1, object0);
    }

    @Override  // androidx.recyclerview.widget.B0
    public void onItemRangeInserted(C0 c00, int v, int v1) {
        int v2 = this.c(c00);
        this.a.notifyItemRangeInserted(v + v2, v1);
    }

    @Override  // androidx.recyclerview.widget.B0
    public void onItemRangeMoved(C0 c00, int v, int v1) {
        int v2 = this.c(c00);
        this.a.notifyItemMoved(v + v2, v1 + v2);
    }

    @Override  // androidx.recyclerview.widget.B0
    public void onItemRangeRemoved(C0 c00, int v, int v1) {
        int v2 = this.c(c00);
        this.a.notifyItemRangeRemoved(v + v2, v1);
    }

    @Override  // androidx.recyclerview.widget.B0
    public void onStateRestorationPolicyChanged(C0 c00) {
        this.b();
    }

    public void onViewAttachedToWindow(z1 z10) {
        this.e(z10).adapter.onViewAttachedToWindow(z10);
    }

    public void onViewDetachedFromWindow(z1 z10) {
        this.e(z10).adapter.onViewDetachedFromWindow(z10);
    }

    public void onViewRecycled(z1 z10) {
        IdentityHashMap identityHashMap0 = this.d;
        C0 c00 = (C0)identityHashMap0.get(z10);
        if(c00 == null) {
            throw new IllegalStateException("Cannot find wrapper for " + z10 + ", seems like it is not bound by this adapter: " + this);
        }
        c00.adapter.onViewRecycled(z10);
        identityHashMap0.remove(z10);
    }
}

