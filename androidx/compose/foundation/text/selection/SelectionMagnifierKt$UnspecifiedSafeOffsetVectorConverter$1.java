package androidx.compose.foundation.text.selection;

import O.i;
import U7.l;
import androidx.compose.animation.core.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/i;", "it", "Landroidx/compose/animation/core/j;", "invoke-k-4lQ0M", "(J)Landroidx/compose/animation/core/j;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter.1 extends Lambda implements l {
    public static final SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter.1 INSTANCE;

    static {
        SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter.1.INSTANCE = new SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter.1();
    }

    public SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke-k-4lQ0M(((i)object0).unbox-impl());
    }

    // 去混淆评级： 低(20)
    public final j invoke-k-4lQ0M(long v) {
        return O.j.isSpecified-k-4lQ0M(v) ? new j(i.getX-impl(v), i.getY-impl(v)) : SelectionMagnifierKt.access$getUnspecifiedAnimationVector2D$p();
    }
}

