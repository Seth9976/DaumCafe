package androidx.glance.layout;

import androidx.glance.n;
import androidx.glance.s;
import androidx.glance.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;

public final class k extends s {
    public static final int $stable = 8;
    public y d;
    public f e;

    public k() {
        super(0, false, 3, null);
        this.d = y.Companion;
        this.e = f.Companion.getTopStart();
    }

    @Override  // androidx.glance.s
    public n copy() {
        n n0 = new k();
        ((k)n0).setModifier(this.getModifier());
        n0.e = this.e;
        List list0 = ((s)n0).getChildren();
        Iterable iterable0 = this.getChildren();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(((n)object0).copy());
        }
        list0.addAll(arrayList0);
        return n0;
    }

    public final f getContentAlignment() {
        return this.e;
    }

    @Override  // androidx.glance.s
    public y getModifier() {
        return this.d;
    }

    public final void setContentAlignment(f f0) {
        this.e = f0;
    }

    @Override  // androidx.glance.s
    public void setModifier(y y0) {
        this.d = y0;
    }

    @Override
    public String toString() {
        return "EmittableBox(modifier=" + this.getModifier() + ", contentAlignment=" + this.e + "children=[\n" + this.a() + "\n])";
    }
}

