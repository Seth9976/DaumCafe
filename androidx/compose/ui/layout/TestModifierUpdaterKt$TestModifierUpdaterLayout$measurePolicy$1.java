package androidx.compose.ui.layout;

import U7.l;
import g0.c;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class TestModifierUpdaterKt.TestModifierUpdaterLayout.measurePolicy.1 implements n0 {
    public static final TestModifierUpdaterKt.TestModifierUpdaterLayout.measurePolicy.1 INSTANCE;

    static {
        TestModifierUpdaterKt.TestModifierUpdaterLayout.measurePolicy.1.INSTANCE = new TestModifierUpdaterKt.TestModifierUpdaterLayout.measurePolicy.1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.maxIntrinsicWidth(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public final o0 measure-3p2s80s(q0 q00, List list0, long v) {
        return q0.layout$default(q00, c.getMaxWidth-impl(v), c.getMaxHeight-impl(v), null, androidx.compose.ui.layout.TestModifierUpdaterKt.TestModifierUpdaterLayout.measurePolicy.1.1.INSTANCE, 4, null);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.layout.TestModifierUpdaterKt.TestModifierUpdaterLayout.measurePolicy.1.1 extends Lambda implements l {
            public static final androidx.compose.ui.layout.TestModifierUpdaterKt.TestModifierUpdaterLayout.measurePolicy.1.1 INSTANCE;

            static {
                androidx.compose.ui.layout.TestModifierUpdaterKt.TestModifierUpdaterLayout.measurePolicy.1.1.INSTANCE = new androidx.compose.ui.layout.TestModifierUpdaterKt.TestModifierUpdaterLayout.measurePolicy.1.1();
            }

            public androidx.compose.ui.layout.TestModifierUpdaterKt.TestModifierUpdaterLayout.measurePolicy.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
            }
        }

    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.minIntrinsicWidth(k0, list0, v);
    }
}

