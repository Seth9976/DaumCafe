package androidx.recyclerview.widget;

import android.util.Pair;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class s extends Q0 {
    public final u b;

    public s(r r0, List list0) {
        super();
        this.b = new u(this, r0);
        for(Object object0: list0) {
            this.addAdapter(((Q0)object0));
        }
        super.setHasStableIds(this.b.hasStableIds());
    }

    @SafeVarargs
    public s(r r0, Q0[] arr_q0) {
        this(r0, Arrays.asList(arr_q0));
    }

    public s(List list0) {
        this(r.DEFAULT, list0);
    }

    @SafeVarargs
    public s(Q0[] arr_q0) {
        this(r.DEFAULT, arr_q0);
    }

    public final void a(RecyclerView.Adapter.StateRestorationPolicy recyclerView$Adapter$StateRestorationPolicy0) {
        super.setStateRestorationPolicy(recyclerView$Adapter$StateRestorationPolicy0);
    }

    public boolean addAdapter(int v, Q0 q00) {
        return this.b.a(v, q00);
    }

    public boolean addAdapter(Q0 q00) {
        return this.b.a(this.b.e.size(), q00);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int findRelativeAdapterPositionIn(Q0 q00, z1 z10, int v) {
        return this.b.getLocalAdapterPosition(q00, z10, v);
    }

    public List getAdapters() {
        return Collections.unmodifiableList(this.b.getCopyOfAdapters());
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b.getTotalCount();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public long getItemId(int v) {
        return this.b.getItemId(v);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        return this.b.getItemViewType(v);
    }

    public Pair getWrappedAdapterAndPosition(int v) {
        return this.b.getWrappedAdapterAndPosition(v);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onAttachedToRecyclerView(RecyclerView recyclerView0) {
        this.b.onAttachedToRecyclerView(recyclerView0);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.b.onBindViewHolder(z10, v);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.b.onCreateViewHolder(viewGroup0, v);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onDetachedFromRecyclerView(RecyclerView recyclerView0) {
        this.b.onDetachedFromRecyclerView(recyclerView0);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public boolean onFailedToRecycleView(z1 z10) {
        return this.b.onFailedToRecycleView(z10);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onViewAttachedToWindow(z1 z10) {
        this.b.onViewAttachedToWindow(z10);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onViewDetachedFromWindow(z1 z10) {
        this.b.onViewDetachedFromWindow(z10);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onViewRecycled(z1 z10) {
        this.b.onViewRecycled(z10);
    }

    public boolean removeAdapter(Q0 q00) {
        u u0 = this.b;
        int v = u0.f(q00);
        if(v == -1) {
            return false;
        }
        C0 c00 = (C0)u0.e.get(v);
        int v1 = u0.c(c00);
        u0.e.remove(v);
        u0.a.notifyItemRangeRemoved(v1, c00.d);
        for(Object object0: u0.c) {
            RecyclerView recyclerView0 = (RecyclerView)((WeakReference)object0).get();
            if(recyclerView0 != null) {
                q00.onDetachedFromRecyclerView(recyclerView0);
            }
        }
        c00.adapter.unregisterAdapterDataObserver(c00.e);
        c00.a.dispose();
        u0.b();
        return true;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Calling setHasStableIds is not allowed on the ConcatAdapter. Use the Config object passed in the constructor to control this behavior");
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy recyclerView$Adapter$StateRestorationPolicy0) {
        throw new UnsupportedOperationException("Calling setStateRestorationPolicy is not allowed on the ConcatAdapter. This value is inferred from added adapters");
    }
}

