package androidx.compose.material3.internal;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.o;
import androidx.lifecycle.F;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class AccessibilityServiceStateProvider_androidKt.ObserveState.4 extends Lambda implements p {
    final int $$changed;
    final int $$default;
    final l $handleEvent;
    final F $lifecycleOwner;
    final a $onDispose;

    public AccessibilityServiceStateProvider_androidKt.ObserveState.4(F f0, l l0, a a0, int v, int v1) {
        this.$lifecycleOwner = f0;
        this.$handleEvent = l0;
        this.$onDispose = a0;
        this.$$changed = v;
        this.$$default = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        AccessibilityServiceStateProvider_androidKt.access$ObserveState(this.$lifecycleOwner, this.$handleEvent, this.$onDispose, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
    }
}

