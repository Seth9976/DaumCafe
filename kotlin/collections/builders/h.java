package kotlin.collections.builders;

import V7.f;
import java.util.ConcurrentModificationException;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;

public final class h implements f, Map.Entry {
    public final MapBuilder b;
    public final int c;
    public final int d;

    public h(MapBuilder mapBuilder0, int v) {
        A.checkNotNullParameter(mapBuilder0, "map");
        super();
        this.b = mapBuilder0;
        this.c = v;
        this.d = mapBuilder0.modCount;
    }

    public final void a() {
        if(this.b.modCount != this.d) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Map.Entry && A.areEqual(((Map.Entry)object0).getKey(), this.getKey()) && A.areEqual(((Map.Entry)object0).getValue(), this.getValue());
    }

    @Override
    public Object getKey() {
        this.a();
        return this.b.keysArray[this.c];
    }

    @Override
    public Object getValue() {
        this.a();
        Object[] arr_object = this.b.valuesArray;
        A.checkNotNull(arr_object);
        return arr_object[this.c];
    }

    @Override
    public int hashCode() {
        Object object0 = this.getKey();
        int v = 0;
        int v1 = object0 == null ? 0 : object0.hashCode();
        Object object1 = this.getValue();
        if(object1 != null) {
            v = object1.hashCode();
        }
        return v1 ^ v;
    }

    @Override
    public Object setValue(Object object0) {
        this.a();
        this.b.checkIsMutable$kotlin_stdlib();
        Object[] arr_object = this.b.allocateValuesArray();
        Object object1 = arr_object[this.c];
        arr_object[this.c] = object0;
        return object1;
    }

    @Override
    public String toString() {
        return this.getKey() + '=' + this.getValue();
    }
}

