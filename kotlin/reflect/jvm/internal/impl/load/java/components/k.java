package kotlin.reflect.jvm.internal.impl.load.java.components;

import i8.r;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.types.L;

public interface k {
    public static final k DO_NOTHING;

    static {
        k.DO_NOTHING = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    void reportSignatureErrors(c arg1, List arg2);

    j resolvePropagatedSignature(r arg1, f arg2, L arg3, L arg4, List arg5, List arg6);
}

