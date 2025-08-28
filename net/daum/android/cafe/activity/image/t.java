package net.daum.android.cafe.activity.image;

import U7.l;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.image.ImageViewerItem;

public final class t extends Q0 {
    public static final int $stable = 8;
    public final k b;
    public final List c;
    public final l d;

    public t(k k0, List list0, l l0) {
        A.checkNotNullParameter(k0, "activityViewModel");
        A.checkNotNullParameter(list0, "itemList");
        A.checkNotNullParameter(l0, "onClick");
        super();
        this.b = k0;
        this.c = list0;
        this.d = l0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.c.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public long getItemId(int v) {
        return (long)v;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((w)z10), v);
    }

    public void onBindViewHolder(w w0, int v) {
        A.checkNotNullParameter(w0, "holder");
        boolean z = false;
        w0.bind(((ImageViewerItem)this.c.get(v)), v, this.b.getCurrentIndex() == v);
        View view0 = w0.itemView;
        if(this.b.getCurrentIndex() == v) {
            z = true;
        }
        view0.setSelected(z);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public w onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return w.Companion.create(viewGroup0, this.d);
    }
}

