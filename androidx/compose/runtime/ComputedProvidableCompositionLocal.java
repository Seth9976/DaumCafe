package androidx.compose.runtime;

import U7.a;
import U7.l;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class ComputedProvidableCompositionLocal extends Z0 {
    public static final int $stable;
    public final M b;

    public ComputedProvidableCompositionLocal(l l0) {
        super(androidx.compose.runtime.ComputedProvidableCompositionLocal.1.INSTANCE);
        this.b = new M(l0);

        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001A\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.runtime.ComputedProvidableCompositionLocal.1 extends Lambda implements a {
            public static final androidx.compose.runtime.ComputedProvidableCompositionLocal.1 INSTANCE;

            static {
                androidx.compose.runtime.ComputedProvidableCompositionLocal.1.INSTANCE = new androidx.compose.runtime.ComputedProvidableCompositionLocal.1();
            }

            public androidx.compose.runtime.ComputedProvidableCompositionLocal.1() {
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                t.composeRuntimeError("Unexpected call to default provider");
                throw new KotlinNothingValueException();
            }
        }

    }

    @Override  // androidx.compose.runtime.Z0
    public a1 defaultProvidedValue$runtime_release(Object object0) {
        return object0 == null ? new a1(this, null, true, null, null, null, true) : new a1(this, object0, false, null, null, null, true);
    }

    public M getDefaultValueHolder$runtime_release() {
        return this.b;
    }

    @Override  // androidx.compose.runtime.B
    public f2 getDefaultValueHolder$runtime_release() {
        return this.getDefaultValueHolder$runtime_release();
    }
}

