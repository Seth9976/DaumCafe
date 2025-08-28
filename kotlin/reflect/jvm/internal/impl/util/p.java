package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class p extends d {
    public static final p INSTANCE;

    static {
        p.INSTANCE = new p(null);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/util/d;-><init>(Lkotlin/jvm/internal/s;)V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.d
    public Object get(int v) {
        return null;
    }

    public Void get(int v) [...] // Inlined contents

    @Override  // kotlin.reflect.jvm.internal.impl.util.d
    public int getSize() {
        return 0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.d
    public Iterator iterator() {
        return new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.d
    public void set(int v, Object object0) {
        this.set(v, ((Void)object0));
    }

    public void set(int v, Void void0) {
        A.checkNotNullParameter(void0, "value");
        throw new IllegalStateException();
    }
}

