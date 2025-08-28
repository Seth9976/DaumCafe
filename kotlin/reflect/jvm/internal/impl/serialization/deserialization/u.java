package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.f;

public interface u {
    public static final u DO_NOTHING;

    static {
        u.DO_NOTHING = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    void reportCannotInferVisibility(c arg1);

    void reportIncompleteHierarchy(f arg1, List arg2);
}

