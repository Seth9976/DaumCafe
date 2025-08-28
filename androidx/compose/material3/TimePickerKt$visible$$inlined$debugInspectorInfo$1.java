package androidx.compose.material3;

import U7.l;
import androidx.compose.ui.platform.N0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/N0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/platform/N0;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class TimePickerKt.visible..inlined.debugInspectorInfo.1 extends Lambda implements l {
    final boolean $visible$inlined;

    public TimePickerKt.visible..inlined.debugInspectorInfo.1(boolean z) {
        this.$visible$inlined = z;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((N0)object0));
        return L.INSTANCE;
    }

    public final void invoke(N0 n00) {
        n00.setName("visible");
        n00.getProperties().set("visible", Boolean.valueOf(this.$visible$inlined));
    }
}

