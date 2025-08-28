package androidx.compose.foundation.layout;

import U7.l;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class WindowInsetsPadding_androidKt.windowInsetsPadding.1 extends Lambda implements q {
    final l $insetsCalculation;

    public WindowInsetsPadding_androidKt.windowInsetsPadding.1(l l0) {
        this.$insetsCalculation = l0;
        super(3);
    }

    public final w invoke(w w0, o o0, int v) {
        ((s)o0).startReplaceGroup(0x15733969);
        s1 s10 = s1.Companion.current(((s)o0), 6);
        boolean z = ((s)o0).changed(s10);
        l l0 = this.$insetsCalculation;
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new InsetsPaddingModifier(((p1)l0.invoke(s10)));
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceGroup();
        return (InsetsPaddingModifier)object0;
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
    }
}

