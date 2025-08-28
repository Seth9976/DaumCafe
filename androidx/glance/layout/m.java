package androidx.glance.layout;

import androidx.glance.n;
import androidx.glance.s;
import androidx.glance.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;

public final class m extends s {
    public static final int $stable = 8;
    public y d;
    public int e;
    public int f;

    public m() {
        super(0, false, 3, null);
        this.d = y.Companion;
        this.e = f.Companion.getStart-PGIyAqw();
        this.f = f.Companion.getTop-mnfRV0w();
    }

    @Override  // androidx.glance.s
    public n copy() {
        n n0 = new m();
        ((m)n0).setModifier(this.getModifier());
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
        return this.e;
    }

    @Override  // androidx.glance.s
    public y getModifier() {
        return this.d;
    }

    public final int getVerticalAlignment-mnfRV0w() {
        return this.f;
    }

    public final void setHorizontalAlignment-uMT2-20(int v) {
        this.e = v;
    }

    @Override  // androidx.glance.s
    public void setModifier(y y0) {
        this.d = y0;
    }

    public final void setVerticalAlignment-Je2gTW8(int v) {
        this.f = v;
    }

    @Override
    public String toString() {
        return "EmittableRow(modifier=" + this.getModifier() + ", horizontalAlignment=" + c.toString-impl(this.e) + ", verticalAlignment=" + e.toString-impl(this.f) + ", children=[\n" + this.a() + "\n])";
    }
}

