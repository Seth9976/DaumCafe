package androidx.glance.layout;

import androidx.glance.n;
import androidx.glance.s;
import androidx.glance.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;

public final class l extends s {
    public static final int $stable = 8;
    public y d;
    public int e;
    public int f;

    public l() {
        super(0, false, 3, null);
        this.d = y.Companion;
        this.e = f.Companion.getTop-mnfRV0w();
        this.f = f.Companion.getStart-PGIyAqw();
    }

    @Override  // androidx.glance.s
    public n copy() {
        n n0 = new l();
        ((l)n0).setModifier(this.getModifier());
        n0.e = this.e;
        n0.f = this.f;
        List list0 = ((s)n0).getChildren();
        Iterable iterable0 = this.getChildren();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(((n)object0).copy());
        }
        list0.addAll(arrayList0);
        return n0;
    }

    public final int getHorizontalAlignment-PGIyAqw() {
        return this.f;
    }

    @Override  // androidx.glance.s
    public y getModifier() {
        return this.d;
    }

    public final int getVerticalAlignment-mnfRV0w() {
        return this.e;
    }

    public final void setHorizontalAlignment-uMT2-20(int v) {
        this.f = v;
    }

    @Override  // androidx.glance.s
    public void setModifier(y y0) {
        this.d = y0;
    }

    public final void setVerticalAlignment-Je2gTW8(int v) {
        this.e = v;
    }

    @Override
    public String toString() {
        return "EmittableColumn(modifier=" + this.getModifier() + ", verticalAlignment=" + e.toString-impl(this.e) + ", horizontalAlignment=" + c.toString-impl(this.f) + ", children=[\n" + this.a() + "\n])";
    }
}

