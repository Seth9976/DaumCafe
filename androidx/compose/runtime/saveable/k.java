package androidx.compose.runtime.saveable;

import U7.l;
import U7.p;
import kotlin.jvm.internal.A;

public abstract class k {
    public static final i a;

    static {
        k.a = k.Saver(SaverKt.AutoSaver.1.INSTANCE, SaverKt.AutoSaver.2.INSTANCE);
    }

    public static final i Saver(p p0, l l0) {
        return new j(p0, l0);
    }

    public static final i autoSaver() {
        A.checkNotNull(k.a, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>");
        return k.a;
    }
}

