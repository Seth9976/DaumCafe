package androidx.compose.material3.internal;

import U7.a;
import U7.l;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/a0;", "Landroidx/compose/runtime/Y;", "invoke", "(Landroidx/compose/runtime/a0;)Landroidx/compose/runtime/Y;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AccessibilityServiceStateProvider_androidKt.ObserveState.3.1 extends Lambda implements l {
    final l $handleEvent;
    final F $lifecycleOwner;
    final a $onDispose;

    public AccessibilityServiceStateProvider_androidKt.ObserveState.3.1(F f0, l l0, a a0) {
        this.$lifecycleOwner = f0;
        this.$handleEvent = l0;
        this.$onDispose = a0;
        super(1);
    }

    public final Y invoke(a0 a00) {
        androidx.compose.material3.internal.a a0 = new androidx.compose.material3.internal.a(this.$handleEvent);
        this.$lifecycleOwner.getLifecycle().addObserver(a0);
        return new b(this.$onDispose, this.$lifecycleOwner, a0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((a0)object0));
    }

    private static final void invoke$lambda$0(l l0, F f0, Lifecycle.Event lifecycle$Event0) {
        l0.invoke(lifecycle$Event0);
    }
}

