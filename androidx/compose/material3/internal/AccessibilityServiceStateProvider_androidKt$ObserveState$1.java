package androidx.compose.material3.internal;

import U7.l;
import androidx.lifecycle.Lifecycle.Event;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class AccessibilityServiceStateProvider_androidKt.ObserveState.1 extends Lambda implements l {
    public static final AccessibilityServiceStateProvider_androidKt.ObserveState.1 INSTANCE;

    static {
        AccessibilityServiceStateProvider_androidKt.ObserveState.1.INSTANCE = new AccessibilityServiceStateProvider_androidKt.ObserveState.1();
    }

    public AccessibilityServiceStateProvider_androidKt.ObserveState.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Lifecycle.Event)object0));
        return L.INSTANCE;
    }

    public final void invoke(Lifecycle.Event lifecycle$Event0) {
    }
}

