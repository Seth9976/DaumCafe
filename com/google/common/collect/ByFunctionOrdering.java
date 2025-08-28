package com.google.common.collect;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.Q;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.io.Serializable;

final class ByFunctionOrdering extends H5 implements Serializable {
    final Q function;
    final H5 ordering;
    private static final long serialVersionUID;

    public ByFunctionOrdering(Q q0, H5 h50) {
        super();
        this.function = (Q)j0.checkNotNull(q0);
        this.ordering = (H5)j0.checkNotNull(h50);
    }

    @Override  // com.google.common.collect.H5
    public int compare(Object object0, Object object1) {
        Object object2 = this.function.apply(object0);
        Object object3 = this.function.apply(object1);
        return this.ordering.compare(object2, object3);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return object0 == this ? true : object0 instanceof ByFunctionOrdering && (this.function.equals(((ByFunctionOrdering)object0).function) && this.ordering.equals(((ByFunctionOrdering)object0).ordering));
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.function, this.ordering});
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.ordering);
        String s1 = String.valueOf(this.function);
        return a.n(s, s1.length() + (s.length() + 13), ".onResultOf(", s1, ")");
    }
}

