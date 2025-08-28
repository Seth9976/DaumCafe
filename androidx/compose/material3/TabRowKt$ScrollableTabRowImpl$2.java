package androidx.compose.material3;

import U7.p;
import U7.q;
import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TabRowKt.ScrollableTabRowImpl.2 extends Lambda implements p {
    final int $$changed;
    final long $containerColor;
    final long $contentColor;
    final p $divider;
    final float $edgePadding;
    final q $indicator;
    final w $modifier;
    final ScrollState $scrollState;
    final int $selectedTabIndex;
    final p $tabs;

    public TabRowKt.ScrollableTabRowImpl.2(int v, w w0, long v1, long v2, float f, ScrollState scrollState0, q q0, p p0, p p1, int v3) {
        this.$selectedTabIndex = v;
        this.$modifier = w0;
        this.$containerColor = v1;
        this.$contentColor = v2;
        this.$edgePadding = f;
        this.$scrollState = scrollState0;
        this.$indicator = q0;
        this.$divider = p0;
        this.$tabs = p1;
        this.$$changed = v3;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        TabRowKt.access$ScrollableTabRowImpl-sKfQg0A(this.$selectedTabIndex, this.$modifier, this.$containerColor, this.$contentColor, this.$edgePadding, this.$scrollState, this.$indicator, this.$divider, this.$tabs, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

