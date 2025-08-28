package androidx.compose.runtime;

import B.e;
import java.util.ArrayList;
import java.util.List;

public final class w1 {
    public static final int $stable = 8;
    public final x1 a;
    public final int[] b;
    public final int c;
    public final Object[] d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public final k0 j;
    public int k;
    public int l;
    public int m;
    public boolean n;

    public w1(x1 x10) {
        super();
        this.a = x10;
        this.b = x10.getGroups();
        int v = x10.getGroupsSize();
        this.c = v;
        this.d = x10.getSlots();
        this.e = x10.getSlotsSize();
        this.h = v;
        this.i = -1;
        this.j = new k0();
    }

    public final d anchor(int v) {
        ArrayList arrayList0 = this.a.getAnchors$runtime_release();
        int v1 = z1.access$search(arrayList0, v, this.c);
        if(v1 < 0) {
            d d0 = new d(v);
            arrayList0.add(-(v1 + 1), d0);
            return d0;
        }
        return (d)arrayList0.get(v1);
    }

    public static d anchor$default(w1 w10, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = w10.g;
        }
        return w10.anchor(v);
    }

    public final void beginEmpty() {
        ++this.k;
    }

    public final void close() {
        this.f = true;
        this.a.close$runtime_release(this, null);
    }

    public final boolean containsMark(int v) {
        return z1.access$containsMark(this.b, v);
    }

    public final void endEmpty() {
        if(this.k <= 0) {
            T0.throwIllegalArgumentException("Unbalanced begin/end empty");
        }
        --this.k;
    }

    public final void endGroup() {
        if(this.k == 0) {
            if(this.g != this.h) {
                t.composeImmediateRuntimeError("endGroup() not called at the end of a group");
            }
            int[] arr_v = this.b;
            int v = z1.access$parentAnchor(arr_v, this.i);
            this.i = v;
            int v1 = this.c;
            this.h = v >= 0 ? z1.access$groupSize(arr_v, v) + v : v1;
            int v2 = this.j.pop();
            if(v2 < 0) {
                this.l = 0;
                this.m = 0;
                return;
            }
            this.l = v2;
            this.m = v < v1 - 1 ? z1.access$dataAnchor(arr_v, v + 1) : this.e;
        }
    }

    public final List extractKeys() {
        List list0 = new ArrayList();
        if(this.k > 0) {
            return list0;
        }
        int v = this.g;
        for(int v1 = 0; v < this.h; ++v1) {
            ((ArrayList)list0).add(new o0(z1.access$key(this.b, v), (z1.access$hasObjectKey(this.b, v) ? this.d[z1.access$objectKeyIndex(this.b, v)] : null), v, (z1.access$isNode(this.b, v) ? 1 : z1.access$nodeCount(this.b, v)), v1));
            v += z1.access$groupSize(this.b, v);
        }
        return list0;
    }

    public final Object get(int v) {
        int v1 = this.l + v;
        return v1 >= this.m ? o.Companion.getEmpty() : this.d[v1];
    }

    public final boolean getClosed() {
        return this.f;
    }

    public final int getCurrentEnd() {
        return this.h;
    }

    public final int getCurrentGroup() {
        return this.g;
    }

    public final Object getGroupAux() {
        int v = this.g;
        if(v < this.h) {
            return z1.access$hasAux(this.b, v) ? this.d[z1.access$auxIndex(this.b, v)] : o.Companion.getEmpty();
        }
        return 0;
    }

    public final int getGroupEnd() {
        return this.h;
    }

    public final int getGroupKey() {
        return this.g >= this.h ? 0 : z1.access$key(this.b, this.g);
    }

    public final Object getGroupNode() {
        int v = this.g;
        if(v < this.h) {
            return z1.access$isNode(this.b, v) ? this.d[z1.access$nodeIndex(this.b, v)] : o.Companion.getEmpty();
        }
        return null;
    }

    public final Object getGroupObjectKey() {
        int v = this.g;
        if(v < this.h) {
            return z1.access$hasObjectKey(this.b, v) ? this.d[z1.access$objectKeyIndex(this.b, v)] : null;
        }
        return null;
    }

    public final int getGroupSize() {
        return z1.access$groupSize(this.b, this.g);
    }

    public final int getGroupSlotCount() {
        int v = this.g;
        int v1 = z1.access$slotAnchor(this.b, v);
        return v + 1 >= this.c ? this.e - v1 : z1.access$dataAnchor(this.b, v + 1) - v1;
    }

    public final int getGroupSlotIndex() {
        return this.l - z1.access$slotAnchor(this.b, this.i);
    }

    public final boolean getHadNext() {
        return this.n;
    }

    public final boolean getHasObjectKey() {
        return this.g < this.h && z1.access$hasObjectKey(this.b, this.g);
    }

    public final boolean getInEmpty() {
        return this.k > 0;
    }

    public final int getNodeCount() {
        return z1.access$nodeCount(this.b, this.g);
    }

    public final int getParent() {
        return this.i;
    }

    public final int getParentNodes() {
        return this.i < 0 ? 0 : z1.access$nodeCount(this.b, this.i);
    }

    public final int getRemainingSlots() {
        return this.m - this.l;
    }

    public final int getSize() {
        return this.c;
    }

    public final int getSlot() {
        return this.l - z1.access$slotAnchor(this.b, this.i);
    }

    public final x1 getTable$runtime_release() {
        return this.a;
    }

    // 去混淆评级： 低(20)
    public final Object groupAux(int v) {
        return z1.access$hasAux(this.b, v) ? this.d[z1.access$auxIndex(this.b, v)] : o.Companion.getEmpty();
    }

    public final int groupEnd(int v) {
        return z1.access$groupSize(this.b, v) + v;
    }

    public final Object groupGet(int v) {
        return this.groupGet(this.g, v);
    }

    public final Object groupGet(int v, int v1) {
        int v2 = z1.access$slotAnchor(this.b, v) + v1;
        return v2 >= (v + 1 >= this.c ? this.e : z1.access$dataAnchor(this.b, v + 1)) ? o.Companion.getEmpty() : this.d[v2];
    }

    public final int groupKey(int v) {
        return z1.access$key(this.b, v);
    }

    public final int groupKey(d d0) {
        if(d0.getValid()) {
            int v = this.a.anchorIndex(d0);
            return z1.access$key(this.b, v);
        }
        return 0;
    }

    // 去混淆评级： 低(20)
    public final Object groupObjectKey(int v) {
        return z1.access$hasObjectKey(this.b, v) ? this.d[z1.access$objectKeyIndex(this.b, v)] : null;
    }

    public final int groupSize(int v) {
        return z1.access$groupSize(this.b, v);
    }

    public final boolean hasMark(int v) {
        return z1.access$hasMark(this.b, v);
    }

    public final boolean hasObjectKey(int v) {
        return z1.access$hasObjectKey(this.b, v);
    }

    public final boolean isGroupEnd() {
        return this.getInEmpty() || this.g == this.h;
    }

    public final boolean isNode() {
        return z1.access$isNode(this.b, this.g);
    }

    public final boolean isNode(int v) {
        return z1.access$isNode(this.b, v);
    }

    public final Object next() {
        if(this.k <= 0) {
            int v = this.l;
            if(v < this.m) {
                this.n = true;
                this.l = v + 1;
                return this.d[v];
            }
        }
        this.n = false;
        return o.Companion.getEmpty();
    }

    public final Object node(int v) {
        int[] arr_v = this.b;
        if(z1.access$isNode(arr_v, v)) {
            return z1.access$isNode(arr_v, v) ? this.d[z1.access$nodeIndex(arr_v, v)] : o.Companion.getEmpty();
        }
        return null;
    }

    public final int nodeCount(int v) {
        return z1.access$nodeCount(this.b, v);
    }

    public final int parent(int v) {
        return z1.access$parentAnchor(this.b, v);
    }

    public final int parentOf(int v) {
        if(v < 0 || v >= this.c) {
            T0.throwIllegalArgumentException(("Invalid group index " + v));
        }
        return z1.access$parentAnchor(this.b, v);
    }

    public final void reposition(int v) {
        if(this.k != 0) {
            t.composeImmediateRuntimeError("Cannot reposition while in an empty region");
        }
        this.g = v;
        int[] arr_v = this.b;
        int v1 = this.c;
        int v2 = v >= v1 ? -1 : z1.access$parentAnchor(arr_v, v);
        this.i = v2;
        this.h = v2 < 0 ? v1 : z1.access$groupSize(arr_v, v2) + v2;
        this.l = 0;
        this.m = 0;
    }

    public final void restoreParent(int v) {
        int v1 = z1.access$groupSize(this.b, v) + v;
        int v2 = this.g;
        if(v2 < v || v2 > v1) {
            t.composeImmediateRuntimeError(("Index " + v + " is not a parent of " + v2));
        }
        this.i = v;
        this.h = v1;
        this.l = 0;
        this.m = 0;
    }

    public final int skipGroup() {
        int v = 1;
        if(this.k != 0) {
            t.composeImmediateRuntimeError("Cannot skip while in an empty region");
        }
        int[] arr_v = this.b;
        if(!z1.access$isNode(arr_v, this.g)) {
            v = z1.access$nodeCount(arr_v, this.g);
        }
        this.g = z1.access$groupSize(arr_v, this.g) + this.g;
        return v;
    }

    public final void skipToGroupEnd() {
        if(this.k != 0) {
            t.composeImmediateRuntimeError("Cannot skip the enclosing group while in an empty region");
        }
        this.g = this.h;
        this.l = 0;
        this.m = 0;
    }

    public final void startGroup() {
        if(this.k <= 0) {
            int v = this.g;
            int[] arr_v = this.b;
            if(z1.access$parentAnchor(arr_v, v) != this.i) {
                T0.throwIllegalArgumentException("Invalid slot table detected");
            }
            int v1 = this.l;
            k0 k00 = this.j;
            if(v1 != 0 || this.m != 0) {
                k00.push(v1);
            }
            else {
                k00.push(-1);
            }
            this.i = v;
            this.h = z1.access$groupSize(arr_v, v) + v;
            this.g = v + 1;
            this.l = z1.access$slotAnchor(arr_v, v);
            this.m = v < this.c - 1 ? z1.access$dataAnchor(arr_v, v + 1) : this.e;
        }
    }

    public final void startNode() {
        if(this.k <= 0) {
            if(!z1.access$isNode(this.b, this.g)) {
                T0.throwIllegalArgumentException("Expected a node group");
            }
            this.startGroup();
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("SlotReader(current=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", key=");
        stringBuilder0.append(this.getGroupKey());
        stringBuilder0.append(", parent=");
        stringBuilder0.append(this.i);
        stringBuilder0.append(", end=");
        return e.r(stringBuilder0, this.h, ')');
    }
}

