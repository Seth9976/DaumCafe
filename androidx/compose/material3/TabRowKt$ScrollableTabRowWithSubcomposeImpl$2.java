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
final class TabRowKt.ScrollableTabRowWithSubcomposeImpl.2 extends Lambda implements p {
    final int $$changed;
    final int $$default;
    final long $containerColor;
    final long $contentColor;
    final p $divider;
    final float $edgePadding;
    final q $indicator;
    final w $modifier;
    final ScrollState $scrollState;
    final int $selectedTabIndex;
    final p $tabs;

    public TabRowKt.ScrollableTabRowWithSubcomposeImpl.2(int v, q q0, w w0, long v1, long v2, float f, p p0, p p1, ScrollState scrollState0, int v3, int v4) {
        this.$selectedTabIndex = v;
        this.$indicator = q0;
        this.$modifier = w0;
        this.$containerColor = v1;
        this.$contentColor = v2;
        this.$edgePadding = f;
        this.$divider = p0;
        this.$tabs = p1;
        this.$scrollState = scrollState0;
        this.$$changed = v3;
        this.$$default = v4;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        TabRowKt.access$ScrollableTabRowWithSubcomposeImpl-qhFBPw4(this.$selectedTabIndex, this.$indicator, this.$modifier, this.$containerColor, this.$contentColor, this.$edgePadding, this.$divider, this.$tabs, this.$scrollState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
    }
}

