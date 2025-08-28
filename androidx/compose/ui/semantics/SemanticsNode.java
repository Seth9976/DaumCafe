package androidx.compose.ui.semantics;

import O.i;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.layout.T;
import androidx.compose.ui.layout.b;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.X0;
import androidx.compose.ui.node.e1;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.k;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.v;
import g0.A;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.Lambda;

public final class SemanticsNode {
    public static final int $stable = 8;
    public final v a;
    public final boolean b;
    public final LayoutNode c;
    public final o d;
    public boolean e;
    public SemanticsNode f;
    public final int g;

    public SemanticsNode(v v0, boolean z, LayoutNode layoutNode0, o o0) {
        super();
        this.a = v0;
        this.b = z;
        this.c = layoutNode0;
        this.d = o0;
        this.g = layoutNode0.getSemanticsId();
    }

    public final SemanticsNode a(l l0, U7.l l1) {
        o o0 = new o();
        o0.setMergingSemanticsOfDescendants(false);
        o0.setClearingSemantics(false);
        l1.invoke(o0);
        SemanticsNode semanticsNode0 = new SemanticsNode(new r(l1), false, new LayoutNode(true, (l0 == null ? s.access$contentDescriptionFakeNodeId(this) : s.access$roleFakeNodeId(this))), o0);
        semanticsNode0.e = true;
        semanticsNode0.f = this;
        return semanticsNode0;
    }

    public final void b(LayoutNode layoutNode0, ArrayList arrayList0, boolean z) {
        e e0 = layoutNode0.getZSortedChildren();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                LayoutNode layoutNode1 = (LayoutNode)arr_object[v1];
                if(layoutNode1.isAttached() && (z || !layoutNode1.isDeactivated())) {
                    if(layoutNode1.getNodes$ui_release().has-H91voCI$ui_release(8)) {
                        arrayList0.add(s.SemanticsNode(layoutNode1, this.b));
                    }
                    else {
                        this.b(layoutNode1, arrayList0, z);
                    }
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final void c(List list0) {
        List list1 = SemanticsNode.unmergedChildren$ui_release$default(this, false, false, 3, null);
        int v1 = list1.size();
        for(int v = 0; v < v1; ++v) {
            SemanticsNode semanticsNode0 = (SemanticsNode)list1.get(v);
            if(semanticsNode0.d()) {
                list0.add(semanticsNode0);
            }
            else if(!semanticsNode0.d.isClearingSemantics()) {
                semanticsNode0.c(list0);
            }
        }
    }

    public final SemanticsNode copyWithMergingEnabled$ui_release() {
        return new SemanticsNode(this.a, true, this.c, this.d);
    }

    // 去混淆评级： 低(20)
    public final boolean d() {
        return this.b && this.d.isMergingSemanticsOfDescendants();
    }

    public final void e(o o0) {
        if(!this.d.isClearingSemantics()) {
            List list0 = SemanticsNode.unmergedChildren$ui_release$default(this, false, false, 3, null);
            int v1 = list0.size();
            for(int v = 0; v < v1; ++v) {
                SemanticsNode semanticsNode0 = (SemanticsNode)list0.get(v);
                if(!semanticsNode0.d()) {
                    o0.mergeChild$ui_release(semanticsNode0.d);
                    semanticsNode0.e(o0);
                }
            }
        }
    }

    public final NodeCoordinator findCoordinatorToGetBounds$ui_release() {
        if(this.e) {
            SemanticsNode semanticsNode0 = this.getParent();
            return semanticsNode0 == null ? null : semanticsNode0.findCoordinatorToGetBounds$ui_release();
        }
        f1 f10 = s.getOuterMergingSemantics(this.c);
        if(f10 == null) {
            f10 = this.a;
        }
        return k.requireCoordinator-64DMado(f10, 8);
    }

    public final int getAlignmentLinePosition(b b0) {
        NodeCoordinator nodeCoordinator0 = this.findCoordinatorToGetBounds$ui_release();
        return nodeCoordinator0 == null ? 0x80000000 : nodeCoordinator0.get(b0);
    }

    public final O.l getBoundsInParent$ui_release() {
        SemanticsNode semanticsNode0 = this.getParent();
        if(semanticsNode0 == null) {
            return O.l.Companion.getZero();
        }
        NodeCoordinator nodeCoordinator0 = this.findCoordinatorToGetBounds$ui_release();
        if(nodeCoordinator0 != null) {
            if(!nodeCoordinator0.isAttached()) {
                nodeCoordinator0 = null;
            }
            return nodeCoordinator0 == null ? O.l.Companion.getZero() : N.localBoundingBoxOf$default(k.requireCoordinator-64DMado(semanticsNode0.a, 8), nodeCoordinator0, false, 2, null);
        }
        return O.l.Companion.getZero();
    }

    public final O.l getBoundsInRoot() {
        NodeCoordinator nodeCoordinator0 = this.findCoordinatorToGetBounds$ui_release();
        if(nodeCoordinator0 != null) {
            if(!nodeCoordinator0.isAttached()) {
                nodeCoordinator0 = null;
            }
            if(nodeCoordinator0 != null) {
                O.l l0 = O.boundsInRoot(nodeCoordinator0);
                return l0 == null ? O.l.Companion.getZero() : l0;
            }
        }
        return O.l.Companion.getZero();
    }

    public final O.l getBoundsInWindow() {
        NodeCoordinator nodeCoordinator0 = this.findCoordinatorToGetBounds$ui_release();
        if(nodeCoordinator0 != null) {
            if(!nodeCoordinator0.isAttached()) {
                nodeCoordinator0 = null;
            }
            if(nodeCoordinator0 != null) {
                O.l l0 = O.boundsInWindow(nodeCoordinator0);
                return l0 == null ? O.l.Companion.getZero() : l0;
            }
        }
        return O.l.Companion.getZero();
    }

    public final List getChildren() {
        return SemanticsNode.getChildren$ui_release$default(this, false, false, false, 7, null);
    }

    public final List getChildren$ui_release(boolean z, boolean z1, boolean z2) {
        if(!z && this.d.isClearingSemantics()) {
            return h0.emptyList();
        }
        if(this.d()) {
            List list0 = new ArrayList();
            this.c(list0);
            return list0;
        }
        return this.unmergedChildren$ui_release(z1, z2);
    }

    public static List getChildren$ui_release$default(SemanticsNode semanticsNode0, boolean z, boolean z1, boolean z2, int v, Object object0) {
        if((v & 1) != 0) {
            z = !semanticsNode0.b;
        }
        if((v & 2) != 0) {
            z1 = false;
        }
        if((v & 4) != 0) {
            z2 = false;
        }
        return semanticsNode0.getChildren$ui_release(z, z1, z2);
    }

    public final o getConfig() {
        o o0 = this.d;
        if(this.d()) {
            o o1 = o0.copy();
            this.e(o1);
            return o1;
        }
        return o0;
    }

    public final int getId() {
        return this.g;
    }

    public final T getLayoutInfo() {
        return this.c;
    }

    public final LayoutNode getLayoutNode$ui_release() {
        return this.c;
    }

    public final boolean getMergingEnabled() {
        return this.b;
    }

    public final v getOuterSemanticsNode$ui_release() {
        return this.a;
    }

    public final SemanticsNode getParent() {
        SemanticsNode semanticsNode0 = this.f;
        if(semanticsNode0 != null) {
            return semanticsNode0;
        }
        LayoutNode layoutNode0 = this.c;
        boolean z = this.b;
        LayoutNode layoutNode1 = z ? s.findClosestParentNode(layoutNode0, androidx.compose.ui.semantics.SemanticsNode.parent.1.INSTANCE) : null;
        if(layoutNode1 == null) {
            layoutNode1 = s.findClosestParentNode(layoutNode0, androidx.compose.ui.semantics.SemanticsNode.parent.2.INSTANCE);
        }
        return layoutNode1 == null ? null : s.SemanticsNode(layoutNode1, z);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/node/LayoutNode;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.semantics.SemanticsNode.parent.1 extends Lambda implements U7.l {
            public static final androidx.compose.ui.semantics.SemanticsNode.parent.1 INSTANCE;

            static {
                androidx.compose.ui.semantics.SemanticsNode.parent.1.INSTANCE = new androidx.compose.ui.semantics.SemanticsNode.parent.1();
            }

            public androidx.compose.ui.semantics.SemanticsNode.parent.1() {
                super(1);
            }

            public final Boolean invoke(LayoutNode layoutNode0) {
                o o0 = layoutNode0.getCollapsedSemantics$ui_release();
                return Boolean.valueOf(o0 != null && o0.isMergingSemanticsOfDescendants());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((LayoutNode)object0));
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/node/LayoutNode;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.semantics.SemanticsNode.parent.2 extends Lambda implements U7.l {
            public static final androidx.compose.ui.semantics.SemanticsNode.parent.2 INSTANCE;

            static {
                androidx.compose.ui.semantics.SemanticsNode.parent.2.INSTANCE = new androidx.compose.ui.semantics.SemanticsNode.parent.2();
            }

            public androidx.compose.ui.semantics.SemanticsNode.parent.2() {
                super(1);
            }

            public final Boolean invoke(LayoutNode layoutNode0) {
                return Boolean.valueOf(layoutNode0.getNodes$ui_release().has-H91voCI$ui_release(8));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((LayoutNode)object0));
            }
        }

    }

    public final long getPositionInRoot-F1C5BW0() {
        NodeCoordinator nodeCoordinator0 = this.findCoordinatorToGetBounds$ui_release();
        if(nodeCoordinator0 != null) {
            if(!nodeCoordinator0.isAttached()) {
                nodeCoordinator0 = null;
            }
            return nodeCoordinator0 == null ? i.Companion.getZero-F1C5BW0() : O.positionInRoot(nodeCoordinator0);
        }
        return i.Companion.getZero-F1C5BW0();
    }

    public final long getPositionInWindow-F1C5BW0() {
        NodeCoordinator nodeCoordinator0 = this.findCoordinatorToGetBounds$ui_release();
        if(nodeCoordinator0 != null) {
            if(!nodeCoordinator0.isAttached()) {
                nodeCoordinator0 = null;
            }
            return nodeCoordinator0 == null ? i.Companion.getZero-F1C5BW0() : O.positionInWindow(nodeCoordinator0);
        }
        return i.Companion.getZero-F1C5BW0();
    }

    public final long getPositionOnScreen-F1C5BW0() {
        NodeCoordinator nodeCoordinator0 = this.findCoordinatorToGetBounds$ui_release();
        if(nodeCoordinator0 != null) {
            if(!nodeCoordinator0.isAttached()) {
                nodeCoordinator0 = null;
            }
            return nodeCoordinator0 == null ? i.Companion.getZero-F1C5BW0() : O.positionOnScreen(nodeCoordinator0);
        }
        return i.Companion.getZero-F1C5BW0();
    }

    public final List getReplacedChildren$ui_release() {
        return SemanticsNode.getChildren$ui_release$default(this, false, true, false, 4, null);
    }

    public final e1 getRoot() {
        X0 x00 = this.c.getOwner$ui_release();
        return x00 == null ? null : ((AndroidComposeView)x00).getRootForTest();
    }

    public final long getSize-YbymL2g() {
        NodeCoordinator nodeCoordinator0 = this.findCoordinatorToGetBounds$ui_release();
        return nodeCoordinator0 == null ? A.Companion.getZero-YbymL2g() : nodeCoordinator0.getSize-YbymL2g();
    }

    public final O.l getTouchBoundsInRoot() {
        o o0 = this.d;
        v v0 = this.a;
        if(o0.isMergingSemanticsOfDescendants()) {
            f1 f10 = s.getOuterMergingSemantics(this.c);
            if(f10 != null) {
                v0 = f10;
            }
        }
        return g1.touchBoundsInRoot(v0.getNode(), g1.getUseMinimumTouchTarget(o0));
    }

    public final o getUnmergedConfig$ui_release() {
        return this.d;
    }

    public final boolean isFake$ui_release() {
        return this.e;
    }

    public final boolean isRoot() {
        return this.getParent() == null;
    }

    public final boolean isTransparent$ui_release() {
        NodeCoordinator nodeCoordinator0 = this.findCoordinatorToGetBounds$ui_release();
        return nodeCoordinator0 == null ? false : nodeCoordinator0.isTransparent();
    }

    // 去混淆评级： 低(20)
    public final boolean isUnmergedLeafNode$ui_release() {
        return !this.e && this.getReplacedChildren$ui_release().isEmpty() && s.findClosestParentNode(this.c, androidx.compose.ui.semantics.SemanticsNode.isUnmergedLeafNode.1.INSTANCE) == null;

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/node/LayoutNode;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.semantics.SemanticsNode.isUnmergedLeafNode.1 extends Lambda implements U7.l {
            public static final androidx.compose.ui.semantics.SemanticsNode.isUnmergedLeafNode.1 INSTANCE;

            static {
                androidx.compose.ui.semantics.SemanticsNode.isUnmergedLeafNode.1.INSTANCE = new androidx.compose.ui.semantics.SemanticsNode.isUnmergedLeafNode.1();
            }

            public androidx.compose.ui.semantics.SemanticsNode.isUnmergedLeafNode.1() {
                super(1);
            }

            public final Boolean invoke(LayoutNode layoutNode0) {
                o o0 = layoutNode0.getCollapsedSemantics$ui_release();
                return Boolean.valueOf(o0 != null && o0.isMergingSemanticsOfDescendants());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((LayoutNode)object0));
            }
        }

    }

    public final void setFake$ui_release(boolean z) {
        this.e = z;
    }

    public final List unmergedChildren$ui_release(boolean z, boolean z1) {
        if(this.e) {
            return h0.emptyList();
        }
        List list0 = new ArrayList();
        this.b(this.c, ((ArrayList)list0), z1);
        if(z) {
            l l0 = s.access$getRole(this);
            o o0 = this.d;
            if(l0 != null && o0.isMergingSemanticsOfDescendants() && !((ArrayList)list0).isEmpty()) {
                ((ArrayList)list0).add(this.a(l0, new SemanticsNode.emitFakeNodes.fakeNode.1(l0)));
            }
            u u0 = u.INSTANCE;
            if(o0.contains(u0.getContentDescription()) && !((ArrayList)list0).isEmpty() && o0.isMergingSemanticsOfDescendants()) {
                List list1 = (List)SemanticsConfigurationKt.getOrNull(o0, u0.getContentDescription());
                String s = list1 == null ? null : ((String)s0.firstOrNull(list1));
                if(s != null) {
                    ((ArrayList)list0).add(0, this.a(null, new SemanticsNode.emitFakeNodes.fakeNode.2(s)));
                }
            }
        }
        return list0;
    }

    public static List unmergedChildren$ui_release$default(SemanticsNode semanticsNode0, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            z1 = false;
        }
        return semanticsNode0.unmergedChildren$ui_release(z, z1);
    }
}

