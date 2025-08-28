package androidx.compose.foundation.text.selection;

import O.i;
import U7.l;
import androidx.compose.animation.core.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/j;", "it", "LO/i;", "invoke-tuRUvjQ", "(Landroidx/compose/animation/core/j;)J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter.2 extends Lambda implements l {
    public static final SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter.2 INSTANCE;

    static {
        SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter.2.INSTANCE = new SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter.2();
    }

    public SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return i.box-impl(this.invoke-tuRUvjQ(((j)object0)));
    }

    public final long invoke-tuRUvjQ(j j0) {
        return O.j.Offset(j0.getV1(), j0.getV2());
    }
}

