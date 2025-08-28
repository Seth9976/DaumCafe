package com.kakao.kandinsky.selector;

import U7.a;
import U7.r;
import androidx.compose.foundation.layout.G;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001H\u000B¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/layout/G;", "Lkotlin/Function0;", "Lkotlin/L;", "it", "invoke", "(Landroidx/compose/foundation/layout/G;LU7/a;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.SelectorBottomSheetKt.lambda-2.1 extends Lambda implements r {
    public static final ComposableSingletons.SelectorBottomSheetKt.lambda-2.1 INSTANCE;

    static {
        ComposableSingletons.SelectorBottomSheetKt.lambda-2.1.INSTANCE = new ComposableSingletons.SelectorBottomSheetKt.lambda-2.1();
    }

    public ComposableSingletons.SelectorBottomSheetKt.lambda-2.1() {
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.invoke(((G)object0), ((a)object1), ((o)object2), ((Number)object3).intValue());
        return L.INSTANCE;
    }

    public final void invoke(G g0, a a0, o o0, int v) {
        A.checkNotNullParameter(g0, "$this$null");
        A.checkNotNullParameter(a0, "it");
        if((v & 641) == 0x80 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
        }
    }
}

