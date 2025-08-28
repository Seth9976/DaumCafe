package com.kakao.kandinsky.selector;

import U7.q;
import androidx.compose.foundation.layout.G;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u000B¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/layout/G;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/layout/G;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.SelectorBottomSheetKt.lambda-3.1 extends Lambda implements q {
    public static final ComposableSingletons.SelectorBottomSheetKt.lambda-3.1 INSTANCE;

    static {
        ComposableSingletons.SelectorBottomSheetKt.lambda-3.1.INSTANCE = new ComposableSingletons.SelectorBottomSheetKt.lambda-3.1();
    }

    public ComposableSingletons.SelectorBottomSheetKt.lambda-3.1() {
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((G)object0), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(G g0, o o0, int v) {
        A.checkNotNullParameter(g0, "$this$null");
        if((v & 81) == 16 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
        }
    }
}

