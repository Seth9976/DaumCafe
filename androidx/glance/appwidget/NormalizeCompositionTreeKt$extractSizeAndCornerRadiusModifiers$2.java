package androidx.glance.appwidget;

import U7.p;
import androidx.glance.layout.o;
import androidx.glance.layout.w;
import androidx.glance.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/M;", "acc", "Landroidx/glance/x;", "modifier", "invoke", "(Landroidx/glance/appwidget/M;Landroidx/glance/x;)Landroidx/glance/appwidget/M;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NormalizeCompositionTreeKt.extractSizeAndCornerRadiusModifiers.2 extends Lambda implements p {
    public static final NormalizeCompositionTreeKt.extractSizeAndCornerRadiusModifiers.2 INSTANCE;

    static {
        NormalizeCompositionTreeKt.extractSizeAndCornerRadiusModifiers.2.INSTANCE = new NormalizeCompositionTreeKt.extractSizeAndCornerRadiusModifiers.2();
    }

    public NormalizeCompositionTreeKt.extractSizeAndCornerRadiusModifiers.2() {
        super(2);
    }

    // 去混淆评级： 低(30)
    public final M invoke(M m0, x x0) {
        return x0 instanceof w || x0 instanceof o || x0 instanceof C ? M.copy$default(m0, m0.getSizeModifiers().then(x0), null, 2, null) : M.copy$default(m0, null, m0.getNonSizeModifiers().then(x0), 1, null);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((M)object0), ((x)object1));
    }
}

