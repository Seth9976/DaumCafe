package androidx.glance.appwidget;

import U7.p;
import androidx.glance.e;
import androidx.glance.x;
import androidx.glance.y;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.t;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\t\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00020\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0014\u0010\u0003\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001A\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"T", "Lkotlin/Pair;", "Landroidx/glance/y;", "acc", "Landroidx/glance/x;", "cur", "invoke", "(Lkotlin/Pair;Landroidx/glance/x;)Lkotlin/Pair;", "androidx/glance/UtilsKt$extractModifier$2", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.2 extends Lambda implements p {
    public static final NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.2 INSTANCE;

    static {
        NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.2.INSTANCE = new NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.2();
    }

    public NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.2() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Pair)object0), ((x)object1));
    }

    // 去混淆评级： 低(20)
    public final Pair invoke(Pair pair0, x x0) {
        return x0 instanceof e ? t.to(x0, pair0.getSecond()) : t.to(pair0.getFirst(), ((y)pair0.getSecond()).then(x0));
    }
}

