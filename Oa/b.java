package oa;

import androidx.recyclerview.widget.K;
import kotlin.jvm.internal.A;
import qa.m;

public final class b extends K {
    public static final int $stable = 8;

    public b() {
        super();
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areContentsTheSame(Object object0, Object object1) {
        return this.areContentsTheSame(((m)object0), ((m)object1));
    }

    public boolean areContentsTheSame(m m0, m m1) {
        A.checkNotNullParameter(m0, "oldItem");
        A.checkNotNullParameter(m1, "newItem");
        return A.areEqual(m0, m1);
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areItemsTheSame(Object object0, Object object1) {
        return this.areItemsTheSame(((m)object0), ((m)object1));
    }

    public boolean areItemsTheSame(m m0, m m1) {
        A.checkNotNullParameter(m0, "oldItem");
        A.checkNotNullParameter(m1, "newItem");
        return A.areEqual(m0.getId(), m1.getId());
    }
}

