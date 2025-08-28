package coil.request;

import java.util.Map;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class y {
    public static final x Companion;
    public static final y EMPTY;
    public final Map a;

    static {
        y.Companion = new x(null);
        y.EMPTY = new y(G0.emptyMap());
    }

    public y(Map map0) {
        super();
        this.a = map0;
    }

    public y(Map map0, s s0) {
        this(map0);
    }

    public final Map asMap() {
        return this.a;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof y && A.areEqual(this.a, ((y)object0).a);
    }

    public static final y from(Map map0) {
        return y.Companion.from(map0);
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    public final Object tag() {
        A.reifiedOperationMarker(4, "T");
        return this.tag(Object.class);
    }

    public final Object tag(Class class0) {
        return class0.cast(this.a.get(class0));
    }

    @Override
    public String toString() {
        return "Tags(tags=" + this.a + ')';
    }
}

