package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.types.L;

public interface c0 {
    L commonSupertype(Collection arg1);

    String getPredefinedFullInternalNameForClass(f arg1);

    String getPredefinedInternalNameForClass(f arg1);

    Object getPredefinedTypeForClass(f arg1);

    L preprocessType(L arg1);

    void processErrorType(L arg1, f arg2);
}

