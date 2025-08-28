package androidx.compose.runtime;

import V7.a;
import androidx.compose.runtime.tooling.b;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import jeb.synthetic.TWR;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class y1 implements a, b, Iterable {
    public final x1 b;
    public final int c;
    public final int d;

    public y1(x1 x10, int v, int v1) {
        super();
        this.b = x10;
        this.c = v;
        this.d = v1;
    }

    public y1(x1 x10, int v, int v1, int v2, s s0) {
        if((v2 & 4) != 0) {
            v1 = x10.getVersion$runtime_release();
        }
        this(x10, v, v1);
    }

    @Override  // androidx.compose.runtime.tooling.b
    public b find(Object object0) {
        if(object0 instanceof d) {
            x1 x10 = this.b;
            if(x10.ownsAnchor(((d)object0))) {
                int v = x10.anchorIndex(((d)object0));
                if(v >= this.c && v - this.c < z1.access$groupSize(x10.getGroups(), this.c)) {
                    return new y1(x10, v, this.d);
                }
            }
        }
        else if(object0 instanceof Y1) {
            b b0 = this.find(((Y1)object0).getParentIdentity());
            if(b0 != null) {
                int v1 = ((Y1)object0).getIndex();
                return (b)s0.firstOrNull(s0.drop(b0.getCompositionGroups(), v1));
            }
        }
        return null;
    }

    @Override  // androidx.compose.runtime.tooling.b
    public Iterable getCompositionGroups() {
        return this;
    }

    @Override  // androidx.compose.runtime.tooling.b
    public Iterable getData() {
        x1 x10 = this.b;
        int v = this.c;
        j0 j00 = x10.sourceInformationOf(v);
        return j00 != null ? new U1(x10, v, j00) : new O(x10, v);
    }

    public final int getGroup() {
        return this.c;
    }

    @Override  // androidx.compose.runtime.tooling.b
    public int getGroupSize() {
        return z1.access$groupSize(this.b.getGroups(), this.c);
    }

    @Override  // androidx.compose.runtime.tooling.b
    public Object getIdentity() {
        Object object0;
        x1 x10 = this.b;
        if(x10.getVersion$runtime_release() != this.d) {
            throw new ConcurrentModificationException();
        }
        w1 w10 = x10.openReader();
        try {
            object0 = w10.anchor(this.c);
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(w10, throwable0);
            throw throwable0;
        }
        w10.close();
        return object0;
    }

    @Override  // androidx.compose.runtime.tooling.b
    public Object getKey() {
        x1 x10 = this.b;
        int v = this.c;
        if(z1.access$hasObjectKey(x10.getGroups(), v)) {
            Object object0 = x10.getSlots()[z1.access$objectKeyIndex(x10.getGroups(), v)];
            A.checkNotNull(object0);
            return object0;
        }
        return z1.access$key(x10.getGroups(), v);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.runtime.tooling.b
    public Object getNode() {
        return z1.access$isNode(this.b.getGroups(), this.c) ? this.b.getSlots()[z1.access$nodeIndex(this.b.getGroups(), this.c)] : null;
    }

    @Override  // androidx.compose.runtime.tooling.b
    public int getSlotsSize() {
        int v = this.getGroupSize() + this.c;
        return v >= this.b.getGroupsSize() ? this.b.getSlotsSize() - z1.access$dataAnchor(this.b.getGroups(), this.c) : z1.access$dataAnchor(this.b.getGroups(), v) - z1.access$dataAnchor(this.b.getGroups(), this.c);
    }

    @Override  // androidx.compose.runtime.tooling.b
    public String getSourceInfo() {
        x1 x10 = this.b;
        int v = this.c;
        if(z1.access$hasAux(x10.getGroups(), v)) {
            Object object0 = x10.getSlots()[z1.access$auxIndex(x10.getGroups(), v)];
            return object0 instanceof String ? ((String)object0) : null;
        }
        j0 j00 = x10.sourceInformationOf(v);
        return j00 == null ? null : j00.getSourceInformation();
    }

    public final x1 getTable() {
        return this.b;
    }

    public final int getVersion() {
        return this.d;
    }

    @Override  // androidx.compose.runtime.tooling.b
    public boolean isEmpty() {
        return z1.access$groupSize(this.b.getGroups(), this.c) == 0;
    }

    @Override
    public Iterator iterator() {
        x1 x10 = this.b;
        if(x10.getVersion$runtime_release() != this.d) {
            throw new ConcurrentModificationException();
        }
        int v = this.c;
        j0 j00 = x10.sourceInformationOf(v);
        return j00 != null ? new V1(x10, v, j00, new e(v)) : new g0(x10, v + 1, z1.access$groupSize(x10.getGroups(), v) + v);
    }
}

