package androidx.compose.ui.layout;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.g;
import com.google.common.base.z;
import kotlin.L;
import kotlin.f;
import kotlin.jvm.internal.A;

public abstract class TestModifierUpdaterKt {
    @f
    public static final void TestModifierUpdaterLayout(l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-1673066036);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(l0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            int v1 = k.getCurrentCompositeKeyHash(o1, 0);
            TestModifierUpdaterKt.TestModifierUpdaterLayout.measurePolicy.1 testModifierUpdaterKt$TestModifierUpdaterLayout$measurePolicy$10 = TestModifierUpdaterKt.TestModifierUpdaterLayout.measurePolicy.1.INSTANCE;
            a a0 = LayoutNode.Companion.getConstructor$ui_release();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, testModifierUpdaterKt$TestModifierUpdaterLayout$measurePolicy$10, g.Companion.getSetMeasurePolicy());
            p p0 = g.Companion.getSetCompositeKeyHash();
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
                z.w(v1, ((s)o2), v1, p0);
            }
            Updater.init-impl(((s)o2), new l(l0) {
                final l $onAttached;

                {
                    this.$onAttached = l0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((LayoutNode)object0));
                    return L.INSTANCE;
                }

                public final void invoke(LayoutNode layoutNode0) {
                    c1 c10 = new c1(layoutNode0);
                    this.$onAttached.invoke(c10);
                }
            });
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(l0, v) {
                final int $$changed;
                final l $onAttached;

                {
                    this.$onAttached = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TestModifierUpdaterKt.TestModifierUpdaterLayout(this.$onAttached, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

