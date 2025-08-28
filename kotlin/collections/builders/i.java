package kotlin.collections.builders;

import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.A;

public class i {
    public final MapBuilder b;
    public int c;
    public int d;
    public int e;

    public i(MapBuilder mapBuilder0) {
        A.checkNotNullParameter(mapBuilder0, "map");
        super();
        this.b = mapBuilder0;
        this.d = -1;
        this.e = mapBuilder0.modCount;
        this.initNext$kotlin_stdlib();
    }

    public final void checkForComodification$kotlin_stdlib() {
        if(this.b.modCount != this.e) {
            throw new ConcurrentModificationException();
        }
    }

    public final int getIndex$kotlin_stdlib() {
        return this.c;
    }

    public final int getLastIndex$kotlin_stdlib() {
        return this.d;
    }

    public final MapBuilder getMap$kotlin_stdlib() {
        return this.b;
    }

    public final boolean hasNext() {
        return this.c < this.b.length;
    }

    public final void initNext$kotlin_stdlib() {
        while(true) {
            MapBuilder mapBuilder0 = this.b;
            if(this.c >= mapBuilder0.length) {
                break;
            }
            int v = this.c;
            if(mapBuilder0.presenceArray[v] >= 0) {
                break;
            }
            this.c = v + 1;
        }
    }

    public final void remove() {
        this.checkForComodification$kotlin_stdlib();
        if(this.d == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        this.b.checkIsMutable$kotlin_stdlib();
        this.b.removeEntryAt(this.d);
        this.d = -1;
        this.e = this.b.modCount;
    }

    public final void setIndex$kotlin_stdlib(int v) {
        this.c = v;
    }

    public final void setLastIndex$kotlin_stdlib(int v) {
        this.d = v;
    }
}

