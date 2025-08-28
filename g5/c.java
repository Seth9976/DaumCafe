package G5;

import java.util.Arrays;
import java.util.Collections;
import java.util.Set;

public final class c {
    public final String a;
    public final Set b;
    public final Set c;
    public final int d;
    public final int e;
    public final i f;
    public final Set g;

    public c(String s, Set set0, Set set1, int v, int v1, i i0, Set set2) {
        super();
        this.a = s;
        this.b = Collections.unmodifiableSet(set0);
        this.c = Collections.unmodifiableSet(set1);
        this.d = v;
        this.e = v1;
        this.f = i0;
        this.g = Collections.unmodifiableSet(set2);
    }

    public static b builder(x x0) {
        return new b(x0, new x[0]);
    }

    @SafeVarargs
    public static b builder(x x0, x[] arr_x) {
        return new b(x0, arr_x);
    }

    public static b builder(Class class0) {
        return new b(class0, new Class[0]);
    }

    @SafeVarargs
    public static b builder(Class class0, Class[] arr_class) {
        return new b(class0, arr_class);
    }

    public Set getDependencies() {
        return this.c;
    }

    public i getFactory() {
        return this.f;
    }

    public String getName() {
        return this.a;
    }

    public Set getProvidedInterfaces() {
        return this.b;
    }

    public Set getPublishedEvents() {
        return this.g;
    }

    public static c intoSet(Object object0, x x0) {
        return c.intoSetBuilder(x0).factory(new a(object0, 0)).build();
    }

    public static c intoSet(Object object0, Class class0) {
        return c.intoSetBuilder(class0).factory(new a(object0, 0)).build();
    }

    public static b intoSetBuilder(x x0) {
        b b0 = c.builder(x0);
        b0.e = 1;
        return b0;
    }

    public static b intoSetBuilder(Class class0) {
        b b0 = c.builder(class0);
        b0.e = 1;
        return b0;
    }

    public boolean isAlwaysEager() {
        return this.d == 1;
    }

    public boolean isEagerInDefaultApp() {
        return this.d == 2;
    }

    public boolean isLazy() {
        return this.d == 0;
    }

    public boolean isValue() {
        return this.e == 0;
    }

    @Deprecated
    public static c of(Class class0, Object object0) {
        return c.builder(class0).factory(new a(object0, 0)).build();
    }

    @SafeVarargs
    public static c of(Object object0, x x0, x[] arr_x) {
        return c.builder(x0, arr_x).factory(new a(object0, 0)).build();
    }

    @SafeVarargs
    public static c of(Object object0, Class class0, Class[] arr_class) {
        return c.builder(class0, arr_class).factory(new a(object0, 0)).build();
    }

    @Override
    public String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }

    public c withFactory(i i0) {
        return new c(this.a, this.b, this.c, this.d, this.e, i0, this.g);
    }
}

