package O1;

import androidx.recyclerview.widget.S0;

public abstract class l extends S0 {
    @Override  // androidx.recyclerview.widget.S0
    public abstract void onChanged();

    @Override  // androidx.recyclerview.widget.S0
    public final void onItemRangeChanged(int v, int v1) {
        this.onChanged();
    }

    @Override  // androidx.recyclerview.widget.S0
    public final void onItemRangeChanged(int v, int v1, Object object0) {
        this.onChanged();
    }

    @Override  // androidx.recyclerview.widget.S0
    public final void onItemRangeInserted(int v, int v1) {
        this.onChanged();
    }

    @Override  // androidx.recyclerview.widget.S0
    public final void onItemRangeMoved(int v, int v1, int v2) {
        this.onChanged();
    }

    @Override  // androidx.recyclerview.widget.S0
    public final void onItemRangeRemoved(int v, int v1) {
        this.onChanged();
    }
}

