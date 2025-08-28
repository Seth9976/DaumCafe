package androidx.compose.material.ripple;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AndroidRippleIndicationInstance.onInvalidateRipple.1 extends Lambda implements a {
    public AndroidRippleIndicationInstance.onInvalidateRipple.1(androidx.compose.material.ripple.a a0) {
        androidx.compose.material.ripple.a.this = a0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        boolean z = androidx.compose.material.ripple.a.access$getInvalidateTick(androidx.compose.material.ripple.a.this);
        androidx.compose.material.ripple.a.access$setInvalidateTick(androidx.compose.material.ripple.a.this, !z);
    }
}

