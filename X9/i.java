package x9;

import Ld.b;
import android.view.View;
import android.view.ViewGroup;
import java.util.function.Supplier;

public final class i extends b {
    @Override  // Ld.b
    public final void bindHolder(Object object0, int v) {
        if(((Supplier)object0) instanceof k) {
            ((k)(((Supplier)object0))).setText(v % 10);
        }
    }

    @Override  // Ld.b
    public final Object createHolder(ViewGroup viewGroup0, int v) {
        return new k(viewGroup0);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return 10000000;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public long getItemId(int v) {
        return (long)(v % 10);
    }

    @Override  // Ld.b
    public final View getView(ViewGroup viewGroup0, int v, Object object0) {
        return (View)((Supplier)object0).get();
    }
}

