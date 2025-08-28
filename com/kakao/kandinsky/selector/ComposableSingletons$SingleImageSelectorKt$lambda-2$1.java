package com.kakao.kandinsky.selector;

import U7.a;
import U7.r;
import androidx.compose.foundation.layout.G;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import com.kakao.kdtracker.KDTracker;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001H\u000B¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/layout/G;", "Lkotlin/Function0;", "Lkotlin/L;", "dismiss", "invoke", "(Landroidx/compose/foundation/layout/G;LU7/a;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.SingleImageSelectorKt.lambda-2.1 extends Lambda implements r {
    public static final ComposableSingletons.SingleImageSelectorKt.lambda-2.1 INSTANCE;

    static {
        ComposableSingletons.SingleImageSelectorKt.lambda-2.1.INSTANCE = new ComposableSingletons.SingleImageSelectorKt.lambda-2.1();
    }

    public ComposableSingletons.SingleImageSelectorKt.lambda-2.1() {
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.invoke(((G)object0), ((a)object1), ((o)object2), ((Number)object3).intValue());
        return L.INSTANCE;
    }

    public final void invoke(G g0, a a0, o o0, int v) {
        A.checkNotNullParameter(g0, "$this$SelectorBottomSheet");
        A.checkNotNullParameter(a0, "dismiss");
        if((v & 0x70) == 0) {
            v |= (((s)o0).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 721) == 0x90 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        ((s)o0).startReplaceGroup(0x64BAA1D2);
        Object object0 = ((s)o0).rememberedValue();
        if((v & 0x70) == 0x20 || object0 == o.Companion.getEmpty()) {
            object0 = new a() {
                final a $dismiss;

                {
                    this.$dismiss = a0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    KDTracker.clickEvent$default(KDTracker.INSTANCE, "imagelist", "cancel-list", null, null, 12, null);
                    this.$dismiss.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceGroup();
        SingleImageSelectorKt.access$TopBar(((a)object0), ((s)o0), 0, 0);
    }
}

