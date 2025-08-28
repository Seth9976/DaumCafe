package u5;

import androidx.recyclerview.widget.S0;

public final class o extends S0 {
    public final s a;

    public o(s s0) {
        this.a = s0;
        super();
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onChanged() {
        this.a.a();
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onItemRangeChanged(int v, int v1) {
        this.a.a();
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onItemRangeChanged(int v, int v1, Object object0) {
        this.a.a();
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onItemRangeInserted(int v, int v1) {
        this.a.a();
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onItemRangeMoved(int v, int v1, int v2) {
        this.a.a();
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onItemRangeRemoved(int v, int v1) {
        this.a.a();
    }
}

