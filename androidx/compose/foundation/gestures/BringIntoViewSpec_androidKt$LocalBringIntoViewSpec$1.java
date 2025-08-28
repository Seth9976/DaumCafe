package androidx.compose.foundation.gestures;

import U7.l;
import android.content.Context;
import androidx.compose.runtime.C;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/C;", "Landroidx/compose/foundation/gestures/g;", "invoke", "(Landroidx/compose/runtime/C;)Landroidx/compose/foundation/gestures/g;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BringIntoViewSpec_androidKt.LocalBringIntoViewSpec.1 extends Lambda implements l {
    public static final BringIntoViewSpec_androidKt.LocalBringIntoViewSpec.1 INSTANCE;

    static {
        BringIntoViewSpec_androidKt.LocalBringIntoViewSpec.1.INSTANCE = new BringIntoViewSpec_androidKt.LocalBringIntoViewSpec.1();
    }

    public BringIntoViewSpec_androidKt.LocalBringIntoViewSpec.1() {
        super(1);
    }

    public final g invoke(C c0) {
        return ((Context)((androidx.compose.runtime.internal.g)c0).getCurrentValue(AndroidCompositionLocals_androidKt.getLocalContext())).getPackageManager().hasSystemFeature("android.software.leanback") ? i.getPivotBringIntoViewSpec() : g.Companion.getDefaultBringIntoViewSpec$foundation_release();
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((C)object0));
    }
}

