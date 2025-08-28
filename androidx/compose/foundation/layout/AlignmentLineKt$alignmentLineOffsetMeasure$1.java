package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.b;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AlignmentLineKt.alignmentLineOffsetMeasure.1 extends Lambda implements l {
    final b $alignmentLine;
    final float $before;
    final int $height;
    final int $paddingAfter;
    final int $paddingBefore;
    final N0 $placeable;
    final int $width;

    public AlignmentLineKt.alignmentLineOffsetMeasure.1(b b0, float f, int v, int v1, int v2, N0 n00, int v3) {
        this.$alignmentLine = b0;
        this.$before = f;
        this.$paddingBefore = v;
        this.$width = v1;
        this.$paddingAfter = v2;
        this.$placeable = n00;
        this.$height = v3;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((M0)object0));
        return L.INSTANCE;
    }

    public final void invoke(M0 m00) {
        int v1;
        int v = 0;
        if(AlignmentLineKt.access$getHorizontal(this.$alignmentLine)) {
            v1 = 0;
        }
        else {
            float f = j.Companion.getUnspecified-D9Ej5fM();
            v1 = j.equals-impl0(this.$before, f) ? this.$width - this.$paddingAfter - this.$placeable.getWidth() : this.$paddingBefore;
        }
        if(AlignmentLineKt.access$getHorizontal(this.$alignmentLine)) {
            float f1 = j.Companion.getUnspecified-D9Ej5fM();
            v = j.equals-impl0(this.$before, f1) ? this.$height - this.$paddingAfter - this.$placeable.getHeight() : this.$paddingBefore;
        }
        M0.placeRelative$default(m00, this.$placeable, v1, v, 0.0f, 4, null);
    }
}

