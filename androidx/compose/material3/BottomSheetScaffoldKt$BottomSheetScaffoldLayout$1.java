package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BottomSheetScaffoldKt.BottomSheetScaffoldLayout.1 extends Lambda implements p {
    final p $body;
    final long $containerColor;
    final long $contentColor;
    final w $modifier;

    public BottomSheetScaffoldKt.BottomSheetScaffoldLayout.1(w w0, long v, long v1, p p0) {
        this.$modifier = w0;
        this.$containerColor = v;
        this.$contentColor = v1;
        this.$body = p0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        SurfaceKt.Surface-T9BRK9s(this.$modifier, null, this.$containerColor, this.$contentColor, 0.0f, 0.0f, null, this.$body, o0, 0, 0x72);
    }
}

