package net.daum.android.cafe.activity.cafe.articlelist.read;

import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;

public abstract class b extends Q0 {
    public static final int $stable = 8;
    public n b;

    public b() {
        super();
    }

    public final void attachReadExecutor(z1 z10) {
        A.checkNotNullParameter(z10, "viewHolder");
        d d0 = z10 instanceof d ? ((d)z10) : null;
        if(d0 != null) {
            d0.setReadUnreadExecutorManager(this.b);
        }
    }

    public final void setReadExecutor(n n0) {
        A.checkNotNullParameter(n0, "readUnreadExecutorManager");
        this.b = n0;
    }
}

