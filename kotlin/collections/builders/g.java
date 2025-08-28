package kotlin.collections.builders;

import V7.c;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class g extends i implements c, Iterator {
    public g(MapBuilder mapBuilder0) {
        A.checkNotNullParameter(mapBuilder0, "map");
        super(mapBuilder0);
    }

    @Override
    public Object next() {
        return this.next();
    }

    public h next() {
        this.checkForComodification$kotlin_stdlib();
        if(this.getIndex$kotlin_stdlib() >= this.getMap$kotlin_stdlib().length) {
            throw new NoSuchElementException();
        }
        int v = this.getIndex$kotlin_stdlib();
        this.setIndex$kotlin_stdlib(v + 1);
        this.setLastIndex$kotlin_stdlib(v);
        h h0 = new h(this.getMap$kotlin_stdlib(), this.getLastIndex$kotlin_stdlib());
        this.initNext$kotlin_stdlib();
        return h0;
    }

    public final void nextAppendString(StringBuilder stringBuilder0) {
        A.checkNotNullParameter(stringBuilder0, "sb");
        if(this.getIndex$kotlin_stdlib() >= this.getMap$kotlin_stdlib().length) {
            throw new NoSuchElementException();
        }
        int v = this.getIndex$kotlin_stdlib();
        this.setIndex$kotlin_stdlib(v + 1);
        this.setLastIndex$kotlin_stdlib(v);
        Object object0 = this.getMap$kotlin_stdlib().keysArray[this.getLastIndex$kotlin_stdlib()];
        if(object0 == this.getMap$kotlin_stdlib()) {
            stringBuilder0.append("(this Map)");
        }
        else {
            stringBuilder0.append(object0);
        }
        stringBuilder0.append('=');
        Object[] arr_object = this.getMap$kotlin_stdlib().valuesArray;
        A.checkNotNull(arr_object);
        Object object1 = arr_object[this.getLastIndex$kotlin_stdlib()];
        if(object1 == this.getMap$kotlin_stdlib()) {
            stringBuilder0.append("(this Map)");
        }
        else {
            stringBuilder0.append(object1);
        }
        this.initNext$kotlin_stdlib();
    }

    public final int nextHashCode$kotlin_stdlib() {
        if(this.getIndex$kotlin_stdlib() >= this.getMap$kotlin_stdlib().length) {
            throw new NoSuchElementException();
        }
        int v = this.getIndex$kotlin_stdlib();
        this.setIndex$kotlin_stdlib(v + 1);
        this.setLastIndex$kotlin_stdlib(v);
        Object object0 = this.getMap$kotlin_stdlib().keysArray[this.getLastIndex$kotlin_stdlib()];
        int v1 = 0;
        int v2 = object0 == null ? 0 : object0.hashCode();
        Object[] arr_object = this.getMap$kotlin_stdlib().valuesArray;
        A.checkNotNull(arr_object);
        Object object1 = arr_object[this.getLastIndex$kotlin_stdlib()];
        if(object1 != null) {
            v1 = object1.hashCode();
        }
        this.initNext$kotlin_stdlib();
        return v2 ^ v1;
    }
}

