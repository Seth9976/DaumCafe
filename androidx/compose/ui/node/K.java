package androidx.compose.ui.node;

import U7.l;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public abstract class k {
    public static final void access$addLayoutNodeChildren(e e0, v v0) {
        e e1 = k.requireLayoutNode(v0).get_children$ui_release();
        int v1 = e1.getSize();
        if(v1 > 0) {
            int v2 = v1 - 1;
            Object[] arr_object = e1.getContent();
            while(true) {
                e0.add(((LayoutNode)arr_object[v2]).getNodes$ui_release().getHead$ui_release());
                --v2;
                if(v2 < 0) {
                    break;
                }
            }
        }
    }

    public static final v access$pop(e e0) {
        return e0 == null || e0.isEmpty() ? null : ((v)a.g(e0, 1));
    }

    public static final List ancestors-64DMado(j j0, int v) {
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v1 = ((v)j0).getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)j0));
        List list0 = null;
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & v) != 0) {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & v) != 0) {
                        for(v v2 = v1; v2 != null; v2 = k.access$pop(null)) {
                            A.reifiedOperationMarker(3, "T");
                            if(list0 == null) {
                                list0 = new ArrayList();
                            }
                            list0.add(v2);
                        }
                    }
                    v1 = v1.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v1 = y00.getTail$ui_release();
                    continue;
                }
            }
            v1 = null;
        }
        return list0;
    }

    public static final K asLayoutModifierNode(v v0) {
        if((2 & v0.getKindSet$ui_release()) != 0) {
            if(v0 instanceof K) {
                return (K)v0;
            }
            if(v0 instanceof m) {
                for(v v1 = ((m)v0).getDelegate$ui_release(); v1 != null; v1 = v1 instanceof m && (2 & v1.getKindSet$ui_release()) != 0 ? ((m)v1).getDelegate$ui_release() : v1.getChild$ui_release()) {
                    if(v1 instanceof K) {
                        return (K)v1;
                    }
                }
            }
        }
        return null;
    }

    public static final void dispatchForKind-6rFNWt0(v v0, int v1, l l0) {
        while(v0 != null) {
            A.reifiedOperationMarker(3, "T");
            l0.invoke(v0);
            v0 = k.access$pop(null);
        }
    }

    public static final boolean has-64DMado(j j0, int v) {
        return (((v)j0).getNode().getAggregateChildKindSet$ui_release() & v) != 0;
    }

    public static final void invalidateSubtree(j j0) {
        if(((v)j0).getNode().isAttached()) {
            LayoutNode.invalidateSubtree$default(k.requireLayoutNode(((v)j0)), false, 1, null);
        }
    }

    public static final boolean isDelegationRoot(j j0) {
        return ((v)j0).getNode() == ((v)j0);
    }

    public static final v nearestAncestor(j j0, int v) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("nearestAncestor called on an unattached node");
        }
        v v1 = ((v)j0).getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)j0));
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & v) != 0) {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & v) != 0) {
                        return v1;
                    }
                    v1 = v1.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v1 = y00.getTail$ui_release();
                    continue;
                }
            }
            v1 = null;
        }
        return null;
    }

    public static final Object nearestAncestor-64DMado(j j0, int v) {
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Object object0 = ((v)j0).getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)j0));
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & v) != 0) {
                while(object0 != null) {
                    if((((v)object0).getKindSet$ui_release() & v) != 0) {
                        A.reifiedOperationMarker(3, "T");
                        return object0;
                    }
                    object0 = ((v)object0).getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    object0 = y00.getTail$ui_release();
                    continue;
                }
            }
            object0 = null;
        }
        return null;
    }

    public static final NodeCoordinator requireCoordinator-64DMado(j j0, int v) {
        NodeCoordinator nodeCoordinator0 = ((v)j0).getNode().getCoordinator$ui_release();
        A.checkNotNull(nodeCoordinator0);
        if(nodeCoordinator0.getTail() == ((v)j0) && H0.getIncludeSelfInTraversal-H91voCI(v)) {
            nodeCoordinator0 = nodeCoordinator0.getWrapped$ui_release();
            A.checkNotNull(nodeCoordinator0);
        }
        return nodeCoordinator0;
    }

    public static final g0.e requireDensity(j j0) {
        return k.requireLayoutNode(j0).getDensity();
    }

    public static final u0 requireGraphicsContext(j j0) {
        return ((AndroidComposeView)k.requireOwner(j0)).getGraphicsContext();
    }

    public static final N requireLayoutCoordinates(j j0) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        N n0 = k.requireCoordinator-64DMado(((v)j0), 2).getCoordinates();
        if(!n0.isAttached()) {
            W.a.throwIllegalStateException("LayoutCoordinates is not attached.");
        }
        return n0;
    }

    public static final LayoutDirection requireLayoutDirection(j j0) {
        return k.requireLayoutNode(j0).getLayoutDirection();
    }

    public static final LayoutNode requireLayoutNode(j j0) {
        NodeCoordinator nodeCoordinator0 = ((v)j0).getNode().getCoordinator$ui_release();
        if(nodeCoordinator0 == null) {
            throw a.y("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        }
        return nodeCoordinator0.getLayoutNode();
    }

    public static final X0 requireOwner(j j0) {
        X0 x00 = k.requireLayoutNode(j0).getOwner$ui_release();
        if(x00 == null) {
            throw a.y("This node does not have an owner.");
        }
        return x00;
    }

    public static final void visitAncestors(j j0, int v, boolean z, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v1 = z ? ((v)j0).getNode() : ((v)j0).getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)j0));
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & v) != 0) {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & v) != 0) {
                        l0.invoke(v1);
                    }
                    v1 = v1.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v1 = y00.getTail$ui_release();
                    continue;
                }
            }
            v1 = null;
        }
    }

    public static void visitAncestors$default(j j0, int v, boolean z, l l0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v2 = z ? ((v)j0).getNode() : ((v)j0).getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)j0));
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & v) != 0) {
                while(v2 != null) {
                    if((v2.getKindSet$ui_release() & v) != 0) {
                        l0.invoke(v2);
                    }
                    v2 = v2.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v2 = y00.getTail$ui_release();
                    continue;
                }
            }
            v2 = null;
        }
    }

    public static final void visitAncestors-Y-YKmho(j j0, int v, boolean z, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v1 = z ? ((v)j0).getNode() : ((v)j0).getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)j0));
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & v) != 0) {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & v) != 0) {
                        for(v v2 = v1; v2 != null; v2 = k.access$pop(null)) {
                            A.reifiedOperationMarker(3, "T");
                            l0.invoke(v2);
                        }
                    }
                    v1 = v1.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v1 = y00.getTail$ui_release();
                    continue;
                }
            }
            v1 = null;
        }
    }

    public static void visitAncestors-Y-YKmho$default(j j0, int v, boolean z, l l0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v2 = z ? ((v)j0).getNode() : ((v)j0).getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)j0));
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & v) != 0) {
                while(v2 != null) {
                    if((v2.getKindSet$ui_release() & v) != 0) {
                        for(v v3 = v2; v3 != null; v3 = k.access$pop(null)) {
                            A.reifiedOperationMarker(3, "T");
                            l0.invoke(v3);
                        }
                    }
                    v2 = v2.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v2 = y00.getTail$ui_release();
                    continue;
                }
            }
            v2 = null;
        }
    }

    public static final void visitChildren(j j0, int v, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        e e0 = new e(new v[16], 0);
        v v1 = ((v)j0).getNode().getChild$ui_release();
        if(v1 == null) {
            k.access$addLayoutNodeChildren(e0, ((v)j0).getNode());
        }
        else {
            e0.add(v1);
        }
        while(e0.isNotEmpty()) {
            v v2 = (v)a.g(e0, 1);
            if((v2.getAggregateChildKindSet$ui_release() & v) == 0) {
                k.access$addLayoutNodeChildren(e0, v2);
            }
            else {
                while(v2 != null) {
                    if((v2.getKindSet$ui_release() & v) != 0) {
                        l0.invoke(v2);
                        break;
                    }
                    v2 = v2.getChild$ui_release();
                }
            }
        }
    }

    public static final void visitChildren-6rFNWt0(j j0, int v, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        e e0 = new e(new v[16], 0);
        v v1 = ((v)j0).getNode().getChild$ui_release();
        if(v1 == null) {
            k.access$addLayoutNodeChildren(e0, ((v)j0).getNode());
        }
        else {
            e0.add(v1);
        }
        while(e0.isNotEmpty()) {
            v v2 = (v)a.g(e0, 1);
            if((v2.getAggregateChildKindSet$ui_release() & v) == 0) {
                k.access$addLayoutNodeChildren(e0, v2);
            }
            else {
                while(v2 != null) {
                    if((v2.getKindSet$ui_release() & v) != 0) {
                        while(v2 != null) {
                            A.reifiedOperationMarker(3, "T");
                            l0.invoke(v2);
                            v2 = k.access$pop(null);
                        }
                        break;
                    }
                    v2 = v2.getChild$ui_release();
                }
            }
        }
    }

    public static final void visitLocalAncestors(j j0, int v, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitLocalAncestors called on an unattached node");
        }
        for(v v1 = ((v)j0).getNode().getParent$ui_release(); v1 != null; v1 = v1.getParent$ui_release()) {
            if((v1.getKindSet$ui_release() & v) != 0) {
                l0.invoke(v1);
            }
        }
    }

    public static final void visitLocalAncestors-6rFNWt0(j j0, int v, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitLocalAncestors called on an unattached node");
        }
        for(v v1 = ((v)j0).getNode().getParent$ui_release(); v1 != null; v1 = v1.getParent$ui_release()) {
            if((v1.getKindSet$ui_release() & v) != 0) {
                for(v v2 = v1; v2 != null; v2 = k.access$pop(null)) {
                    A.reifiedOperationMarker(3, "T");
                    l0.invoke(v2);
                }
            }
        }
    }

    public static final void visitLocalDescendants(j j0, int v, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitLocalDescendants called on an unattached node");
        }
        v v1 = ((v)j0).getNode();
        if((v1.getAggregateChildKindSet$ui_release() & v) != 0) {
            for(v v2 = v1.getChild$ui_release(); v2 != null; v2 = v2.getChild$ui_release()) {
                if((v2.getKindSet$ui_release() & v) != 0) {
                    l0.invoke(v2);
                }
            }
        }
    }

    public static final void visitLocalDescendants(j j0, int v, boolean z, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitLocalDescendants called on an unattached node");
        }
        v v1 = ((v)j0).getNode();
        if((v1.getAggregateChildKindSet$ui_release() & v) == 0) {
            return;
        }
        if(!z) {
            v1 = v1.getChild$ui_release();
        }
        while(v1 != null) {
            if((v1.getKindSet$ui_release() & v) != 0) {
                l0.invoke(v1);
            }
            v1 = v1.getChild$ui_release();
        }
    }

    public static void visitLocalDescendants$default(j j0, int v, boolean z, l l0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitLocalDescendants called on an unattached node");
        }
        v v2 = ((v)j0).getNode();
        if((v2.getAggregateChildKindSet$ui_release() & v) == 0) {
            return;
        }
        if(!z) {
            v2 = v2.getChild$ui_release();
        }
        while(v2 != null) {
            if((v2.getKindSet$ui_release() & v) != 0) {
                l0.invoke(v2);
            }
            v2 = v2.getChild$ui_release();
        }
    }

    public static final void visitLocalDescendants-6rFNWt0(j j0, int v, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitLocalDescendants called on an unattached node");
        }
        v v1 = ((v)j0).getNode();
        if((v1.getAggregateChildKindSet$ui_release() & v) != 0) {
            for(v v2 = v1.getChild$ui_release(); v2 != null; v2 = v2.getChild$ui_release()) {
                if((v2.getKindSet$ui_release() & v) != 0) {
                    for(v v3 = v2; v3 != null; v3 = k.access$pop(null)) {
                        A.reifiedOperationMarker(3, "T");
                        l0.invoke(v3);
                    }
                }
            }
        }
    }

    public static final void visitSelfAndAncestors-5BbP62I(j j0, int v, int v1, l l0) {
        v v2 = ((v)j0).getNode();
        int v3 = v | v1;
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v4 = ((v)j0).getNode();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)j0));
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & v3) != 0) {
                while(v4 != null) {
                    if((v4.getKindSet$ui_release() & v3) != 0) {
                        if(v4 != v2 && (v4.getKindSet$ui_release() & v1) != 0) {
                            return;
                        }
                        if((v4.getKindSet$ui_release() & v) != 0) {
                            for(v v5 = v4; v5 != null; v5 = k.access$pop(null)) {
                                A.reifiedOperationMarker(3, "T");
                                l0.invoke(v5);
                            }
                        }
                    }
                    v4 = v4.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v4 = y00.getTail$ui_release();
                    continue;
                }
            }
            v4 = null;
        }
    }

    public static final void visitSelfAndChildren-6rFNWt0(j j0, int v, l l0) {
        for(v v1 = ((v)j0).getNode(); v1 != null; v1 = k.access$pop(null)) {
            A.reifiedOperationMarker(3, "T");
            l0.invoke(v1);
        }
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        e e0 = new e(new v[16], 0);
        v v2 = ((v)j0).getNode().getChild$ui_release();
        if(v2 == null) {
            k.access$addLayoutNodeChildren(e0, ((v)j0).getNode());
        }
        else {
            e0.add(v2);
        }
        while(e0.isNotEmpty()) {
            v v3 = (v)a.g(e0, 1);
            if((v3.getAggregateChildKindSet$ui_release() & v) == 0) {
                k.access$addLayoutNodeChildren(e0, v3);
            }
            else {
                while(v3 != null) {
                    if((v3.getKindSet$ui_release() & v) != 0) {
                        while(v3 != null) {
                            A.reifiedOperationMarker(3, "T");
                            l0.invoke(v3);
                            v3 = k.access$pop(null);
                        }
                        break;
                    }
                    v3 = v3.getChild$ui_release();
                }
            }
        }
    }

    public static final void visitSelfAndLocalDescendants-6rFNWt0(j j0, int v, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitLocalDescendants called on an unattached node");
        }
        v v1 = ((v)j0).getNode();
        if((v1.getAggregateChildKindSet$ui_release() & v) != 0) {
            while(v1 != null) {
                if((v1.getKindSet$ui_release() & v) != 0) {
                    for(v v2 = v1; v2 != null; v2 = k.access$pop(null)) {
                        A.reifiedOperationMarker(3, "T");
                        l0.invoke(v2);
                    }
                }
                v1 = v1.getChild$ui_release();
            }
        }
    }

    public static final void visitSubtree(j j0, int v, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitSubtree called on an unattached node");
        }
        v v1 = ((v)j0).getNode().getChild$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)j0));
        v0 v00 = new v0();
        while(layoutNode0 != null) {
            if(v1 == null) {
                v1 = layoutNode0.getNodes$ui_release().getHead$ui_release();
            }
            if((v1.getAggregateChildKindSet$ui_release() & v) != 0) {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & v) != 0) {
                        l0.invoke(v1);
                    }
                    v1 = v1.getChild$ui_release();
                }
            }
            v00.push(layoutNode0.get_children$ui_release());
            v1 = null;
            layoutNode0 = v00.isNotEmpty() ? ((LayoutNode)v00.pop()) : null;
        }
    }

    public static final void visitSubtree-6rFNWt0(j j0, int v, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitSubtree called on an unattached node");
        }
        v v1 = ((v)j0).getNode().getChild$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)j0));
        v0 v00 = new v0();
        while(layoutNode0 != null) {
            if(v1 == null) {
                v1 = layoutNode0.getNodes$ui_release().getHead$ui_release();
            }
            if((v1.getAggregateChildKindSet$ui_release() & v) != 0) {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & v) != 0) {
                        for(v v2 = v1; v2 != null; v2 = k.access$pop(null)) {
                            A.reifiedOperationMarker(3, "T");
                            l0.invoke(v2);
                        }
                    }
                    v1 = v1.getChild$ui_release();
                }
            }
            v00.push(layoutNode0.get_children$ui_release());
            layoutNode0 = v00.isNotEmpty() ? ((LayoutNode)v00.pop()) : null;
            v1 = null;
        }
    }

    public static final void visitSubtreeIf(j j0, int v, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitSubtreeIf called on an unattached node");
        }
        e e0 = new e(new v[16], 0);
        v v1 = ((v)j0).getNode().getChild$ui_release();
        if(v1 == null) {
            k.access$addLayoutNodeChildren(e0, ((v)j0).getNode());
        }
        else {
            e0.add(v1);
        }
    label_8:
        while(e0.isNotEmpty()) {
            v v2 = (v)a.g(e0, 1);
            if((v2.getAggregateChildKindSet$ui_release() & v) != 0) {
                v v3 = v2;
                while(v3 != null) {
                    if((v3.getKindSet$ui_release() & v) != 0 && !((Boolean)l0.invoke(v3)).booleanValue()) {
                        continue label_8;
                    }
                    v3 = v3.getChild$ui_release();
                }
            }
            k.access$addLayoutNodeChildren(e0, v2);
        }
    }

    public static final void visitSubtreeIf-6rFNWt0(j j0, int v, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitSubtreeIf called on an unattached node");
        }
        e e0 = new e(new v[16], 0);
        v v1 = ((v)j0).getNode().getChild$ui_release();
        if(v1 == null) {
            k.access$addLayoutNodeChildren(e0, ((v)j0).getNode());
        }
        else {
            e0.add(v1);
        }
    label_8:
        while(e0.isNotEmpty()) {
            v v2 = (v)a.g(e0, 1);
            if((v2.getAggregateChildKindSet$ui_release() & v) != 0) {
                v v3 = v2;
                while(v3 != null) {
                    if((v3.getKindSet$ui_release() & v) != 0) {
                        v v4 = v3;
                        while(v4 != null) {
                            A.reifiedOperationMarker(3, "T");
                            if(!((Boolean)l0.invoke(v4)).booleanValue()) {
                                continue label_8;
                            }
                            v4 = k.access$pop(null);
                        }
                    }
                    v3 = v3.getChild$ui_release();
                }
            }
            k.access$addLayoutNodeChildren(e0, v2);
        }
    }
}

