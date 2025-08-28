package F9;

import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.search.f;

public final class w extends Q0 {
    public static final int $stable;
    public static final v Companion;
    public final f b;

    static {
        w.Companion = new v(null);
        w.$stable = 8;
    }

    public w(f f0) {
        A.checkNotNullParameter(f0, "bridge");
        super();
        this.b = f0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return 2;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        return v;
    }

    public void onBindViewHolder(y y0, int v) {
        A.checkNotNullParameter(y0, "holder");
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((y)z10), v);
    }

    public y onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return y.Companion.onCreate(viewGroup0, this.b, v);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }
}

