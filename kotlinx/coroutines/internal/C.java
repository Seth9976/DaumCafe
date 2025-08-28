package kotlinx.coroutines.internal;

import kotlin.jvm.internal.A;

public final class c extends ClassValue {
    public c() {
        super();
    }

    @Override
    public Object computeValue(Class class0) {
        A.checkNotNull(class0, "null cannot be cast to non-null type java.lang.Class<out kotlin.Throwable>");
        return o.access$createConstructor(class0);
    }
}

