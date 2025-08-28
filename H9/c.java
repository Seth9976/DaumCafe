package h9;

import Ld.h;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import l9.l;

public final class c extends h {
    public static final int $stable = 8;
    public boolean b;

    public c() {
        super();
        this.b = true;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return new b(new l(viewGroup0.getContext()));
    }

    public final void setSeparator(boolean z) {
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

