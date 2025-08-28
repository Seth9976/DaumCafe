package kotlin.collections.builders;

import V7.c;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class j extends i implements c, Iterator {
    public j(MapBuilder mapBuilder0) {
        A.checkNotNullParameter(mapBuilder0, "map");
        super(mapBuilder0);
    }

    @Override
    public Object next() {
        this.checkForComodification$kotlin_stdlib();
        if(this.getIndex$kotlin_stdlib() >= this.getMap$kotlin_stdlib().length) {
            throw new NoSuchElementException();
        }
        int v = this.getIndex$kotlin_stdlib();
        this.setIndex$kotlin_stdlib(v + 1);
        this.setLastIndex$kotlin_stdlib(v);
        Object object0 = this.getMap$kotlin_stdlib().keysArray[this.getLastIndex$kotlin_stdlib()];
        this.initNext$kotlin_stdlib();
        return object0;
    }
}

