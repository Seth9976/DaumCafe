package kotlin.reflect.jvm.internal.impl.load.java.components;

import i8.l;
import i8.n;
import i8.q;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.name.d;

public interface h {
    public static final h EMPTY;

    static {
        h.EMPTY = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    f getClassResolvedFromSource(d arg1);

    void recordClass(i8.g arg1, f arg2);

    void recordConstructor(l arg1, kotlin.reflect.jvm.internal.impl.descriptors.l arg2);

    void recordField(n arg1, h0 arg2);

    void recordMethod(q arg1, m0 arg2);
}

