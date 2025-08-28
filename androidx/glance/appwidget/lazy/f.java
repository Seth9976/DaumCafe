package androidx.glance.appwidget.lazy;

import androidx.glance.layout.v;
import androidx.glance.n;
import androidx.glance.r;
import androidx.glance.s;
import androidx.glance.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;

public final class f extends r {
    public static final int $stable = 8;
    public y e;
    public long f;

    public f() {
        super();
        this.e = v.fillMaxWidth(v.wrapContentHeight(y.Companion));
    }

    @Override  // androidx.glance.r
    public n copy() {
        n n0 = new f();
        n0.f = this.f;
        ((r)n0).setAlignment(this.getAlignment());
        List list0 = ((s)n0).getChildren();
        Iterable iterable0 = this.getChildren();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(((n)object0).copy());
        }
        list0.addAll(arrayList0);
        return n0;
    }

    public final long getItemId() {
        return this.f;
    }

    @Override  // androidx.glance.r
    public y getModifier() {
        return this.e;
    }

    public final void setItemId(long v) {
        this.f = v;
    }

    @Override  // androidx.glance.r
    public void setModifier(y y0) {
        this.e = y0;
    }

    @Override
    public String toString() {
        return "EmittableLazyVerticalGridListItem(modifier=" + this.getModifier() + ", alignment=" + this.getAlignment() + ", children=[\n" + this.a() + "\n])";
    }
}

