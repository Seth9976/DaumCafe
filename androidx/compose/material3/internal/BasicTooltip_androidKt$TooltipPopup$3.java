package androidx.compose.material3.internal;

import U7.p;
import androidx.compose.material3.S2;
import androidx.compose.runtime.o;
import androidx.compose.ui.window.t;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class BasicTooltip_androidKt.TooltipPopup.3 extends Lambda implements p {
    final int $$changed;
    final p $content;
    final boolean $focusable;
    final t $positionProvider;
    final V $scope;
    final S2 $state;

    public BasicTooltip_androidKt.TooltipPopup.3(t t0, S2 s20, V v0, boolean z, p p0, int v1) {
        this.$positionProvider = t0;
        this.$state = s20;
        this.$scope = v0;
        this.$focusable = z;
        this.$content = p0;
        this.$$changed = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        BasicTooltip_androidKt.access$TooltipPopup(this.$positionProvider, this.$state, this.$scope, this.$focusable, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

