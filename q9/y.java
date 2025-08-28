package Q9;

import Ld.h;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;

public final class y extends h {
    public static final int $stable = 8;
    public boolean b;

    public y() {
        super();
        this.setHasStableIds(true);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b;
    }

    public void onBindViewHolder(x x0, int v) {
        A.checkNotNullParameter(x0, "holder");
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((x)z10), v);
    }

    public x onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return x.Companion.create(viewGroup0);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public final void setLoadMore(boolean z) {
        if(this.b != z) {
            this.b = z;
            if(z) {
                this.notifySingleItemInserted();
                return;
            }
            this.notifySingleItemRemoved();
        }
    }
}

