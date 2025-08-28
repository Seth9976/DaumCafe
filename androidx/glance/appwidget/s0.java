package androidx.glance.appwidget;

import androidx.glance.n;
import androidx.glance.s;
import androidx.glance.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;

public final class s0 extends s {
    public static final int $stable = 8;
    public final int d;
    public y e;

    public s0(int v) {
        super(v, false, 2, null);
        this.d = v;
        this.e = y.Companion;
    }

    @Override  // androidx.glance.s
    public n copy() {
        n n0 = new s0(this.d);
        ((s0)n0).setModifier(this.getModifier());
        List list0 = ((s)n0).getChildren();
        Iterable iterable0 = this.getChildren();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(((n)object0).copy());
        }
        list0.addAll(arrayList0);
        return n0;
    }

    @Override  // androidx.glance.s
    public y getModifier() {
        return this.e;
    }

    @Override  // androidx.glance.s
    public void setModifier(y y0) {
        this.e = y0;
    }

    @Override
    public String toString() {
        return "RemoteViewsRoot(modifier=" + this.getModifier() + ", children=[\n" + this.a() + "\n])";
    }
}

