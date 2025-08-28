package G5;

import java.util.Collections;
import java.util.HashSet;

public final class b {
    public String a;
    public final HashSet b;
    public final HashSet c;
    public int d;
    public int e;
    public i f;
    public final HashSet g;

    public b(x x0, x[] arr_x) {
        super();
        this.a = null;
        HashSet hashSet0 = new HashSet();
        this.b = hashSet0;
        this.c = new HashSet();
        this.d = 0;
        this.e = 0;
        this.g = new HashSet();
        v.checkNotNull(x0, "Null interface");
        hashSet0.add(x0);
        for(int v = 0; v < arr_x.length; ++v) {
            v.checkNotNull(arr_x[v], "Null interface");
        }
        Collections.addAll(this.b, arr_x);
    }

    public b(Class class0, Class[] arr_class) {
        super();
        this.a = null;
        HashSet hashSet0 = new HashSet();
        this.b = hashSet0;
        this.c = new HashSet();
        this.d = 0;
        this.e = 0;
        this.g = new HashSet();
        v.checkNotNull(class0, "Null interface");
        hashSet0.add(x.unqualified(class0));
        for(int v = 0; v < arr_class.length; ++v) {
            Class class1 = arr_class[v];
            v.checkNotNull(class1, "Null interface");
            x x0 = x.unqualified(class1);
            this.b.add(x0);
        }
    }

    public b add(p p0) {
        v.checkNotNull(p0, "Null dependency");
        v.checkArgument(!this.b.contains(p0.getInterface()), "Components are not allowed to depend on interfaces they themselves provide.");
        this.c.add(p0);
        return this;
    }

    public b alwaysEager() {
        v.checkState(this.d == 0, "Instantiation type has already been set.");
        this.d = 1;
        return this;
    }

    public c build() {
        v.checkState(this.f != null, "Missing required property: factory.");
        return new c(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
    }

    public b eagerInDefaultApp() {
        v.checkState(this.d == 0, "Instantiation type has already been set.");
        this.d = 2;
        return this;
    }

    public b factory(i i0) {
        this.f = (i)v.checkNotNull(i0, "Null factory");
        return this;
    }

    public b name(String s) {
        this.a = s;
        return this;
    }

    public b publishes(Class class0) {
        this.g.add(class0);
        return this;
    }
}

