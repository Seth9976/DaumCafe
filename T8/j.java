package t8;

import kotlin.reflect.jvm.internal.impl.types.L;

public final class j extends a {
    public j(L l0) {
        if(l0 == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", "type", "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/TransientReceiver", "<init>"));
        }
        super(l0, null);
    }

    @Override
    public String toString() {
        return "{Transient} : " + this.getType();
    }
}

