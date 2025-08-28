package kotlin.reflect.jvm.internal.impl.types;

import java.util.Map;
import kotlin.jvm.internal.A;

public final class y0 extends A0 {
    public final Map a;
    public final boolean b;

    public y0(Map map0, boolean z) {
        this.a = map0;
        this.b = z;
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public boolean approximateCapturedTypes() {
        return this.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.A0
    public E0 get(x0 x00) {
        A.checkNotNullParameter(x00, "key");
        return (E0)this.a.get(x00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public boolean isEmpty() {
        return this.a.isEmpty();
    }
}

