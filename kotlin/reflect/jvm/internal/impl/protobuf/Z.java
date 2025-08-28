package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public final class z extends AbstractList implements RandomAccess, A {
    public static final A EMPTY;
    public final ArrayList b;

    static {
        z.EMPTY = new z().getUnmodifiableView();
    }

    public z() {
        super();
        this.b = new ArrayList();
    }

    public z(A a0) {
        super();
        this.b = new ArrayList(a0.size());
        this.addAll(a0);
    }

    @Override
    public void add(int v, Object object0) {
        this.add(v, ((String)object0));
    }

    public void add(int v, String s) {
        this.b.add(v, s);
        ++this.modCount;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.A
    public void add(g g0) {
        this.b.add(g0);
        ++this.modCount;
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        if(collection0 instanceof A) {
            collection0 = ((A)collection0).getUnderlyingElements();
        }
        boolean z = this.b.addAll(v, collection0);
        ++this.modCount;
        return z;
    }

    @Override
    public boolean addAll(Collection collection0) {
        return this.addAll(this.size(), collection0);
    }

    @Override
    public void clear() {
        this.b.clear();
        ++this.modCount;
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public String get(int v) {
        ArrayList arrayList0 = this.b;
        Object object0 = arrayList0.get(v);
        if(object0 instanceof String) {
            return (String)object0;
        }
        if(object0 instanceof g) {
            String s = ((g)object0).toStringUtf8();
            if(((g)object0).isValidUtf8()) {
                arrayList0.set(v, s);
            }
            return s;
        }
        String s1 = x.toStringUtf8(((byte[])object0));
        if(x.isValidUtf8(((byte[])object0))) {
            arrayList0.set(v, s1);
        }
        return s1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.A
    public g getByteString(int v) {
        g g0;
        ArrayList arrayList0 = this.b;
        Object object0 = arrayList0.get(v);
        if(object0 instanceof g) {
            g0 = (g)object0;
        }
        else {
            g0 = object0 instanceof String ? g.copyFromUtf8(((String)object0)) : g.copyFrom(((byte[])object0));
        }
        if(g0 != object0) {
            arrayList0.set(v, g0);
        }
        return g0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.A
    public List getUnderlyingElements() {
        return Collections.unmodifiableList(this.b);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.A
    public A getUnmodifiableView() {
        return new X(this);
    }

    @Override
    public Object remove(int v) {
        return this.remove(v);
    }

    public String remove(int v) {
        Object object0 = this.b.remove(v);
        ++this.modCount;
        if(object0 instanceof String) {
            return (String)object0;
        }
        return object0 instanceof g ? ((g)object0).toStringUtf8() : x.toStringUtf8(((byte[])object0));
    }

    @Override
    public Object set(int v, Object object0) {
        return this.set(v, ((String)object0));
    }

    public String set(int v, String s) {
        Object object0 = this.b.set(v, s);
        if(object0 instanceof String) {
            return (String)object0;
        }
        return object0 instanceof g ? ((g)object0).toStringUtf8() : x.toStringUtf8(((byte[])object0));
    }

    @Override
    public int size() {
        return this.b.size();
    }
}

