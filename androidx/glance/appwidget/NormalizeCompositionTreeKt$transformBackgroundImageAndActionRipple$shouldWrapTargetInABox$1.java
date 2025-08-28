package androidx.glance.appwidget;

import U7.l;
import a1.c;
import android.os.Build.VERSION;
import androidx.glance.e;
import androidx.glance.n;
import androidx.glance.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/glance/x;", "it", "", "invoke", "(Landroidx/glance/x;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple.shouldWrapTargetInABox.1 extends Lambda implements l {
    final boolean $isButton;
    final n $this_transformBackgroundImageAndActionRipple;

    public NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple.shouldWrapTargetInABox.1(boolean z, n n0) {
        this.$isButton = z;
        this.$this_transformBackgroundImageAndActionRipple = n0;
        super(1);
    }

    // 去混淆评级： 低(40)
    public final Boolean invoke(x x0) {
        return x0 instanceof e || this.$isButton && Build.VERSION.SDK_INT <= 30 || x0 instanceof c && !NormalizeCompositionTreeKt.access$hasBuiltinRipple(this.$this_transformBackgroundImageAndActionRipple);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((x)object0));
    }
}

