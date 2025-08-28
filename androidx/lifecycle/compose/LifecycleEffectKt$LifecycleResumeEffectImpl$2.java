package androidx.lifecycle.compose;

import U7.l;
import U7.p;
import androidx.compose.runtime.o;
import androidx.lifecycle.F;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class LifecycleEffectKt.LifecycleResumeEffectImpl.2 extends Lambda implements p {
    final int $$changed;
    final l $effects;
    final F $lifecycleOwner;
    final androidx.lifecycle.compose.l $scope;

    public LifecycleEffectKt.LifecycleResumeEffectImpl.2(F f0, androidx.lifecycle.compose.l l0, l l1, int v) {
        this.$lifecycleOwner = f0;
        this.$scope = l0;
        this.$effects = l1;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        LifecycleEffectKt.access$LifecycleResumeEffectImpl(this.$lifecycleOwner, this.$scope, this.$effects, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

