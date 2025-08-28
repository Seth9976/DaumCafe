package androidx.glance.appwidget;

import U7.p;
import a1.c;
import androidx.glance.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "count", "Landroidx/glance/x;", "modifier", "invoke", "(ILandroidx/glance/x;)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NormalizeCompositionTreeKt.warnIfMultipleClickableActions.actionCount.1 extends Lambda implements p {
    public static final NormalizeCompositionTreeKt.warnIfMultipleClickableActions.actionCount.1 INSTANCE;

    static {
        NormalizeCompositionTreeKt.warnIfMultipleClickableActions.actionCount.1.INSTANCE = new NormalizeCompositionTreeKt.warnIfMultipleClickableActions.actionCount.1();
    }

    public NormalizeCompositionTreeKt.warnIfMultipleClickableActions.actionCount.1() {
        super(2);
    }

    public final Integer invoke(int v, x x0) {
        if(x0 instanceof c) {
            ++v;
        }
        return v;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Number)object0).intValue(), ((x)object1));
    }
}

