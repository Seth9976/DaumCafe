package kotlin.reflect.jvm.internal.impl.types;

import U7.a;
import kotlin.jvm.internal.A;

public final class p0 implements q0 {
    public boolean a;

    public p0() {
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.q0
    public void fork(a a0) {
        A.checkNotNullParameter(a0, "block");
        if(this.a) {
            return;
        }
        this.a = ((Boolean)a0.invoke()).booleanValue();
    }

    public final boolean getResult() {
        return this.a;
    }
}

