package androidx.lifecycle.compose;

import U7.a;
import androidx.lifecycle.F;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/F;", "invoke", "()Landroidx/lifecycle/F;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LocalLifecycleOwnerKt.LocalLifecycleOwner.1.1 extends Lambda implements a {
    public static final LocalLifecycleOwnerKt.LocalLifecycleOwner.1.1 INSTANCE;

    static {
        LocalLifecycleOwnerKt.LocalLifecycleOwner.1.1.INSTANCE = new LocalLifecycleOwnerKt.LocalLifecycleOwner.1.1();
    }

    public LocalLifecycleOwnerKt.LocalLifecycleOwner.1.1() {
        super(0);
    }

    public final F invoke() {
        throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

