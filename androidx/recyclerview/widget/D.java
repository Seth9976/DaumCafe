package androidx.recyclerview.widget;

import android.annotation.SuppressLint;

public final class d implements z0 {
    public final Q0 a;

    public d(Q0 q00) {
        super();
        this.a = q00;
    }

    @Override  // androidx.recyclerview.widget.z0
    @SuppressLint({"UnknownNullness"})
    public void onChanged(int v, int v1, Object object0) {
        this.a.notifyItemRangeChanged(v, v1, object0);
    }

    @Override  // androidx.recyclerview.widget.z0
    public void onInserted(int v, int v1) {
        this.a.notifyItemRangeInserted(v, v1);
    }

    @Override  // androidx.recyclerview.widget.z0
    public void onMoved(int v, int v1) {
        this.a.notifyItemMoved(v, v1);
    }

    @Override  // androidx.recyclerview.widget.z0
    public void onRemoved(int v, int v1) {
        this.a.notifyItemRangeRemoved(v, v1);
    }
}

