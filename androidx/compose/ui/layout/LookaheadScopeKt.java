package androidx.compose.ui.layout;

import O.i;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class LookaheadScopeKt {
    public static final p a;

    static {
        LookaheadScopeKt.a = LookaheadScopeKt.defaultPlacementApproachInProgress.1.INSTANCE;
    }

    public static final void LookaheadScope(q q0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xBFBE02CC);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new l0(null, 1, null);
                ((s)o1).updateRememberedValue(object0);
            }
            androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.1 lookaheadScopeKt$LookaheadScope$10 = androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.1.INSTANCE;
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(lookaheadScopeKt$LookaheadScope$10);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.init-impl(o2, androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.2.1.INSTANCE);
            Updater.set-impl(o2, ((l0)object0), androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.2.2.INSTANCE);
            q0.invoke(((l0)object0), ((s)o1), ((int)(v1 << 3 & 0x70)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, v) {
                final int $$changed;
                final q $content;

                {
                    this.$content = q0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    LookaheadScopeKt.LookaheadScope(this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/compose/ui/node/LayoutNode;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.1 extends Lambda implements a {
            public static final androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.1 INSTANCE;

            static {
                androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.1.INSTANCE = new androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.1();
            }

            public androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.1() {
                super(0);
            }

            public final LayoutNode invoke() {
                return new LayoutNode(true, 0, 2, null);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.2.1 extends Lambda implements l {
            public static final androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.2.1 INSTANCE;

            static {
                androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.2.1.INSTANCE = new androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.2.1();
            }

            public androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.2.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((LayoutNode)object0));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0) {
                layoutNode0.setVirtualLookaheadRoot$ui_release(true);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/layout/l0;", "scope", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/layout/l0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.2.2 extends Lambda implements p {
            public static final androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.2.2 INSTANCE;

            static {
                androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.2.2.INSTANCE = new androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.2.2();
            }

            public androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.2.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((LayoutNode)object0), ((l0)object1));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0, l0 l00) {
                l00.setScopeCoordinates(new a() {
                    final LayoutNode $this_set;

                    {
                        this.$this_set = layoutNode0;
                        super(0);
                    }

                    public final N invoke() {
                        LayoutNode layoutNode0 = this.$this_set.getParent$ui_release();
                        A.checkNotNull(layoutNode0);
                        return layoutNode0.getInnerCoordinator$ui_release().getCoordinates();
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
            }
        }

    }

    public static final p access$getDefaultPlacementApproachInProgress$p() {
        return LookaheadScopeKt.a;
    }

    public static final w approachLayout(w w0, l l0, p p0, q q0) {
        return w0.then(new ApproachLayoutElement(q0, l0, p0));
    }

    public static w approachLayout$default(w w0, l l0, p p0, q q0, int v, Object object0) {
        if((v & 2) != 0) {
            p0 = LookaheadScopeKt.a;
        }
        return LookaheadScopeKt.approachLayout(w0, l0, p0, q0);
    }

    public static final long localLookaheadPositionOf-Fgt4K4Q(k0 k00, N n0, N n1, long v, boolean z) {
        N n2 = k00.toLookaheadCoordinates(n0);
        N n3 = k00.toLookaheadCoordinates(n1);
        if(n2 instanceof i0) {
            return n2.localPositionOf-S_NoaFU(n3, v, z);
        }
        return n3 instanceof i0 ? i.unaryMinus-F1C5BW0(n3.localPositionOf-S_NoaFU(n2, v, z)) : n2.localPositionOf-S_NoaFU(n2, v, z);
    }
}

