package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.L;

public abstract class t implements j {
    public final String a;

    public t(String s, s s1) {
        super();
        this.a = s;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.j
    public abstract boolean check(L arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.util.j
    public String getDescription() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.j
    public String invoke(L l0) {
        return i.invoke(this, l0);
    }
}

