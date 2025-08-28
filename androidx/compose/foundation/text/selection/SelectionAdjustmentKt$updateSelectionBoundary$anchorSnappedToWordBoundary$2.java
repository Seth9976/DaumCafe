package androidx.compose.foundation.text.selection;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/foundation/text/selection/n;", "invoke", "()Landroidx/compose/foundation/text/selection/n;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SelectionAdjustmentKt.updateSelectionBoundary.anchorSnappedToWordBoundary.2 extends Lambda implements a {
    final l $currentRawLine$delegate;
    final int $currentRawOffset;
    final m $info;
    final int $otherRawOffset;
    final z $this_updateSelectionBoundary;

    public SelectionAdjustmentKt.updateSelectionBoundary.anchorSnappedToWordBoundary.2(m m0, int v, int v1, z z0, l l0) {
        this.$info = m0;
        this.$currentRawOffset = v;
        this.$otherRawOffset = v1;
        this.$this_updateSelectionBoundary = z0;
        this.$currentRawLine$delegate = l0;
        super(0);
    }

    public final n invoke() {
        int v = u.access$updateSelectionBoundary$lambda$0(this.$currentRawLine$delegate);
        boolean z = this.$this_updateSelectionBoundary.isStartHandle();
        return this.$this_updateSelectionBoundary.getCrossStatus() == CrossStatus.CROSSED ? u.access$snapToWordBoundary(this.$info, v, this.$currentRawOffset, this.$otherRawOffset, z, true) : u.access$snapToWordBoundary(this.$info, v, this.$currentRawOffset, this.$otherRawOffset, z, false);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

