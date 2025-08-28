package androidx.glance.appwidget.lazy;

import androidx.glance.n;
import androidx.glance.s;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;

public final class d extends e {
    public static final int $stable;

    public d() {
        super();
    }

    @Override  // androidx.glance.appwidget.lazy.e
    public n copy() {
        n n0 = new d();
        ((e)n0).setModifier(this.getModifier());
        ((e)n0).setHorizontalAlignment-uMT2-20(this.getHorizontalAlignment-PGIyAqw());
        ((e)n0).setGridCells(this.getGridCells());
        ((e)n0).setActivityOptions(this.getActivityOptions());
        List list0 = ((s)n0).getChildren();
        Iterable iterable0 = this.getChildren();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(((n)object0).copy());
        }
        list0.addAll(arrayList0);
        return n0;
    }
}

