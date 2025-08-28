package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.g;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0012\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000B\u001A\u0004\b\f\u0010\rR#\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u000E\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/lazy/layout/ItemFoundInScroll;", "Ljava/util/concurrent/CancellationException;", "Lkotlin/coroutines/cancellation/CancellationException;", "", "itemOffset", "Landroidx/compose/animation/core/g;", "", "Landroidx/compose/animation/core/i;", "previousAnimation", "<init>", "(ILandroidx/compose/animation/core/g;)V", "I", "getItemOffset", "()I", "Landroidx/compose/animation/core/g;", "getPreviousAnimation", "()Landroidx/compose/animation/core/g;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class ItemFoundInScroll extends CancellationException {
    private final int itemOffset;
    private final g previousAnimation;

    public ItemFoundInScroll(int v, g g0) {
        super();
        this.itemOffset = v;
        this.previousAnimation = g0;
    }

    public final int getItemOffset() {
        return this.itemOffset;
    }

    public final g getPreviousAnimation() {
        return this.previousAnimation;
    }
}

