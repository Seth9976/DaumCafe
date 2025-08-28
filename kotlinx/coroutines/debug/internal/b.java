package kotlinx.coroutines.debug.internal;

import U7.p;
import V7.c;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class b implements c, Iterator {
    public final p b;
    public int c;
    public Object d;
    public Object e;
    public final kotlinx.coroutines.debug.internal.c f;

    public b(kotlinx.coroutines.debug.internal.c c0, p p0) {
        this.f = c0;
        super();
        this.b = p0;
        this.c = -1;
        this.a();
    }

    public final void a() {
        Object object1;
        Object object0;
        kotlinx.coroutines.debug.internal.c c0;
    alab1:
        while(true) {
            do {
                do {
                    int v = this.c + 1;
                    this.c = v;
                    c0 = this.f;
                    if(v >= kotlinx.coroutines.debug.internal.c.access$getAllocated$p(c0)) {
                        break alab1;
                    }
                    n n0 = (n)kotlinx.coroutines.debug.internal.c.access$getKeys(c0).get(this.c);
                    if(n0 == null) {
                        continue alab1;
                    }
                    object0 = n0.get();
                }
                while(object0 == null);
                this.d = object0;
                object1 = kotlinx.coroutines.debug.internal.c.access$getValues(c0).get(this.c);
                if(object1 instanceof o) {
                    object1 = ((o)object1).ref;
                }
            }
            while(object1 == null);
            this.e = object1;
            return;
        }
    }

    @Override
    public boolean hasNext() {
        return this.c < kotlinx.coroutines.debug.internal.c.access$getAllocated$p(this.f);
    }

    @Override
    public Object next() {
        if(this.c >= kotlinx.coroutines.debug.internal.c.access$getAllocated$p(this.f)) {
            throw new NoSuchElementException();
        }
        Object object0 = this.d;
        if(object0 == null) {
            A.throwUninitializedPropertyAccessException("key");
            object0 = L.INSTANCE;
        }
        Object object1 = this.e;
        if(object1 == null) {
            A.throwUninitializedPropertyAccessException("value");
            object1 = L.INSTANCE;
        }
        Object object2 = this.b.invoke(object0, object1);
        this.a();
        return object2;
    }

    public Void remove() {
        f.access$noImpl();
        throw new KotlinNothingValueException();
    }

    @Override
    public void remove() {
        this.remove();
    }
}

