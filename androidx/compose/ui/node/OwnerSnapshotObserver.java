package androidx.compose.ui.node;

import U7.a;
import U7.l;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class OwnerSnapshotObserver {
    public static final int $stable;
    public final SnapshotStateObserver a;
    public final l b;
    public final l c;
    public final l d;
    public final l e;
    public final l f;
    public final l g;
    public final l h;

    static {
        OwnerSnapshotObserver.$stable = SnapshotStateObserver.$stable;
    }

    public OwnerSnapshotObserver(l l0) {
        super();
        this.a = new SnapshotStateObserver(l0);
        this.b = androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLookaheadMeasure.1.INSTANCE;
        this.c = androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingMeasure.1.INSTANCE;
        this.d = androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingSemantics.1.INSTANCE;
        this.e = androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayout.1.INSTANCE;
        this.f = androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayoutModifier.1.INSTANCE;
        this.g = androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayoutModifierInLookahead.1.INSTANCE;
        this.h = androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLookahead.1.INSTANCE;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayout.1 extends Lambda implements l {
            public static final androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayout.1 INSTANCE;

            static {
                androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayout.1.INSTANCE = new androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayout.1();
            }

            public androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayout.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((LayoutNode)object0));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0) {
                if(layoutNode0.isValidOwnerScope()) {
                    LayoutNode.requestRelayout$ui_release$default(layoutNode0, false, 1, null);
                }
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayoutModifier.1 extends Lambda implements l {
            public static final androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayoutModifier.1 INSTANCE;

            static {
                androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayoutModifier.1.INSTANCE = new androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayoutModifier.1();
            }

            public androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayoutModifier.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((LayoutNode)object0));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0) {
                if(layoutNode0.isValidOwnerScope()) {
                    LayoutNode.requestRelayout$ui_release$default(layoutNode0, false, 1, null);
                }
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayoutModifierInLookahead.1 extends Lambda implements l {
            public static final androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayoutModifierInLookahead.1 INSTANCE;

            static {
                androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayoutModifierInLookahead.1.INSTANCE = new androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayoutModifierInLookahead.1();
            }

            public androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLayoutModifierInLookahead.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((LayoutNode)object0));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0) {
                if(layoutNode0.isValidOwnerScope()) {
                    LayoutNode.requestLookaheadRelayout$ui_release$default(layoutNode0, false, 1, null);
                }
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLookahead.1 extends Lambda implements l {
            public static final androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLookahead.1 INSTANCE;

            static {
                androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLookahead.1.INSTANCE = new androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLookahead.1();
            }

            public androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLookahead.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((LayoutNode)object0));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0) {
                if(layoutNode0.isValidOwnerScope()) {
                    LayoutNode.requestLookaheadRelayout$ui_release$default(layoutNode0, false, 1, null);
                }
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLookaheadMeasure.1 extends Lambda implements l {
            public static final androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLookaheadMeasure.1 INSTANCE;

            static {
                androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLookaheadMeasure.1.INSTANCE = new androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLookaheadMeasure.1();
            }

            public androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingLookaheadMeasure.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((LayoutNode)object0));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0) {
                if(layoutNode0.isValidOwnerScope()) {
                    LayoutNode.requestLookaheadRemeasure$ui_release$default(layoutNode0, false, false, false, 7, null);
                }
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingMeasure.1 extends Lambda implements l {
            public static final androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingMeasure.1 INSTANCE;

            static {
                androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingMeasure.1.INSTANCE = new androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingMeasure.1();
            }

            public androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingMeasure.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((LayoutNode)object0));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0) {
                if(layoutNode0.isValidOwnerScope()) {
                    LayoutNode.requestRemeasure$ui_release$default(layoutNode0, false, false, false, 7, null);
                }
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingSemantics.1 extends Lambda implements l {
            public static final androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingSemantics.1 INSTANCE;

            static {
                androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingSemantics.1.INSTANCE = new androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingSemantics.1();
            }

            public androidx.compose.ui.node.OwnerSnapshotObserver.onCommitAffectingSemantics.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((LayoutNode)object0));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0) {
                if(layoutNode0.isValidOwnerScope()) {
                    layoutNode0.invalidateSemantics$ui_release();
                }
            }
        }

    }

    public final void clear$ui_release(Object object0) {
        this.a.clear(object0);
    }

    public final void clearInvalidObservations$ui_release() {
        this.a.clearIf(androidx.compose.ui.node.OwnerSnapshotObserver.clearInvalidObservations.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.node.OwnerSnapshotObserver.clearInvalidObservations.1 extends Lambda implements l {
            public static final androidx.compose.ui.node.OwnerSnapshotObserver.clearInvalidObservations.1 INSTANCE;

            static {
                androidx.compose.ui.node.OwnerSnapshotObserver.clearInvalidObservations.1.INSTANCE = new androidx.compose.ui.node.OwnerSnapshotObserver.clearInvalidObservations.1();
            }

            public androidx.compose.ui.node.OwnerSnapshotObserver.clearInvalidObservations.1() {
                super(1);
            }

            public final Boolean invoke(Object object0) {
                A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                return Boolean.valueOf(!((Y0)object0).isValidOwnerScope());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        }

    }

    public final void observeLayoutModifierSnapshotReads$ui_release(LayoutNode layoutNode0, boolean z, a a0) {
        if(z && layoutNode0.getLookaheadRoot$ui_release() != null) {
            this.observeReads$ui_release(layoutNode0, this.g, a0);
            return;
        }
        this.observeReads$ui_release(layoutNode0, this.f, a0);
    }

    public static void observeLayoutModifierSnapshotReads$ui_release$default(OwnerSnapshotObserver ownerSnapshotObserver0, LayoutNode layoutNode0, boolean z, a a0, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        ownerSnapshotObserver0.observeLayoutModifierSnapshotReads$ui_release(layoutNode0, z, a0);
    }

    public final void observeLayoutSnapshotReads$ui_release(LayoutNode layoutNode0, boolean z, a a0) {
        if(z && layoutNode0.getLookaheadRoot$ui_release() != null) {
            this.observeReads$ui_release(layoutNode0, this.h, a0);
            return;
        }
        this.observeReads$ui_release(layoutNode0, this.e, a0);
    }

    public static void observeLayoutSnapshotReads$ui_release$default(OwnerSnapshotObserver ownerSnapshotObserver0, LayoutNode layoutNode0, boolean z, a a0, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        ownerSnapshotObserver0.observeLayoutSnapshotReads$ui_release(layoutNode0, z, a0);
    }

    public final void observeMeasureSnapshotReads$ui_release(LayoutNode layoutNode0, boolean z, a a0) {
        if(z && layoutNode0.getLookaheadRoot$ui_release() != null) {
            this.observeReads$ui_release(layoutNode0, this.b, a0);
            return;
        }
        this.observeReads$ui_release(layoutNode0, this.c, a0);
    }

    public static void observeMeasureSnapshotReads$ui_release$default(OwnerSnapshotObserver ownerSnapshotObserver0, LayoutNode layoutNode0, boolean z, a a0, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        ownerSnapshotObserver0.observeMeasureSnapshotReads$ui_release(layoutNode0, z, a0);
    }

    public final void observeReads$ui_release(Y0 y00, l l0, a a0) {
        this.a.observeReads(y00, l0, a0);
    }

    public final void observeSemanticsReads$ui_release(LayoutNode layoutNode0, a a0) {
        this.observeReads$ui_release(layoutNode0, this.d, a0);
    }

    public final void startObserving$ui_release() {
        this.a.start();
    }

    public final void stopObserving$ui_release() {
        this.a.stop();
        this.a.clear();
    }
}

