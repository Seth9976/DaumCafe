package ed;

import U7.l;
import android.view.ViewGroup;
import androidx.recyclerview.widget.y0;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class d extends y0 {
    public static final int $stable = 8;
    public final l c;

    public d(l l0) {
        A.checkNotNullParameter(l0, "onItemClick");
        super(a.INSTANCE);
        this.c = l0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((c)z10), v);
    }

    public void onBindViewHolder(c c0, int v) {
        A.checkNotNullParameter(c0, "holder");
        Object object0 = this.a(v);
        A.checkNotNullExpressionValue(object0, "getItem(...)");
        c0.bind(((OcafeProfile)object0));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public c onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return c.Companion.create(viewGroup0, this.c);
    }
}

