package androidx.compose.ui.node;

import U7.l;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.c;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.v;
import kotlin.jvm.internal.A;

public abstract class l1 {
    public static final k1 findNearestAncestor(j j0, Object object0) {
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v0 = ((v)j0).getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)j0));
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & 0x40000) != 0) {
                while(v0 != null) {
                    if((v0.getKindSet$ui_release() & 0x40000) != 0) {
                        v v1 = v0;
                        e e0 = null;
                        while(v1 != null) {
                            if(v1 instanceof k1) {
                                if(A.areEqual(object0, ((k1)v1).getTraverseKey())) {
                                    return (k1)v1;
                                }
                            }
                            else if((v1.getKindSet$ui_release() & 0x40000) != 0 && v1 instanceof m) {
                                v v2 = ((m)v1).getDelegate$ui_release();
                                int v3 = 0;
                                while(v2 != null) {
                                    if((v2.getKindSet$ui_release() & 0x40000) != 0) {
                                        ++v3;
                                        if(v3 == 1) {
                                            v1 = v2;
                                        }
                                        else {
                                            if(e0 == null) {
                                                e0 = new e(new v[16], 0);
                                            }
                                            if(v1 != null) {
                                                e0.add(v1);
                                                v1 = null;
                                            }
                                            e0.add(v2);
                                        }
                                    }
                                    v2 = v2.getChild$ui_release();
                                }
                                if(v3 != 1) {
                                    goto label_31;
                                }
                                continue;
                            }
                        label_31:
                            v1 = k.access$pop(e0);
                        }
                    }
                    v0 = v0.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v0 = y00.getTail$ui_release();
                    continue;
                }
            }
            v0 = null;
        }
        return null;
    }

    public static final k1 findNearestAncestor(k1 k10) {
        if(!((v)k10).getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v0 = ((v)k10).getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)k10));
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & 0x40000) != 0) {
                while(v0 != null) {
                    if((v0.getKindSet$ui_release() & 0x40000) != 0) {
                        v v1 = v0;
                        e e0 = null;
                        while(v1 != null) {
                            if(v1 instanceof k1) {
                                if(A.areEqual(k10.getTraverseKey(), ((k1)v1).getTraverseKey()) && c.areObjectsOfSameType(k10, ((k1)v1))) {
                                    return (k1)v1;
                                }
                            }
                            else if((v1.getKindSet$ui_release() & 0x40000) != 0 && v1 instanceof m) {
                                v v2 = ((m)v1).getDelegate$ui_release();
                                int v3 = 0;
                                while(v2 != null) {
                                    if((v2.getKindSet$ui_release() & 0x40000) != 0) {
                                        ++v3;
                                        if(v3 == 1) {
                                            v1 = v2;
                                        }
                                        else {
                                            if(e0 == null) {
                                                e0 = new e(new v[16], 0);
                                            }
                                            if(v1 != null) {
                                                e0.add(v1);
                                                v1 = null;
                                            }
                                            e0.add(v2);
                                        }
                                    }
                                    v2 = v2.getChild$ui_release();
                                }
                                if(v3 != 1) {
                                    goto label_31;
                                }
                                continue;
                            }
                        label_31:
                            v1 = k.access$pop(e0);
                        }
                    }
                    v0 = v0.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v0 = y00.getTail$ui_release();
                    continue;
                }
            }
            v0 = null;
        }
        return null;
    }

    public static final void traverseAncestors(j j0, Object object0, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v0 = ((v)j0).getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)j0));
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & 0x40000) != 0) {
                while(v0 != null) {
                    if((v0.getKindSet$ui_release() & 0x40000) != 0) {
                        v v1 = v0;
                        e e0 = null;
                        while(true) {
                            boolean z = true;
                            if(v1 == null) {
                                break;
                            }
                            if(v1 instanceof k1) {
                                if(A.areEqual(object0, ((k1)v1).getTraverseKey())) {
                                    z = ((Boolean)l0.invoke(((k1)v1))).booleanValue();
                                }
                                if(!z) {
                                    return;
                                }
                            }
                            else if((v1.getKindSet$ui_release() & 0x40000) != 0 && v1 instanceof m) {
                                v v2 = ((m)v1).getDelegate$ui_release();
                                int v3 = 0;
                                while(v2 != null) {
                                    if((v2.getKindSet$ui_release() & 0x40000) != 0) {
                                        ++v3;
                                        if(v3 == 1) {
                                            v1 = v2;
                                        }
                                        else {
                                            if(e0 == null) {
                                                e0 = new e(new v[16], 0);
                                            }
                                            if(v1 != null) {
                                                e0.add(v1);
                                                v1 = null;
                                            }
                                            e0.add(v2);
                                        }
                                    }
                                    v2 = v2.getChild$ui_release();
                                }
                                if(v3 != 1) {
                                    goto label_34;
                                }
                                continue;
                            }
                        label_34:
                            v1 = k.access$pop(e0);
                        }
                    }
                    v0 = v0.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v0 = y00.getTail$ui_release();
                    continue;
                }
            }
            v0 = null;
        }
    }

    public static final void traverseAncestors(k1 k10, l l0) {
        if(!((v)k10).getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v0 = ((v)k10).getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(((v)k10));
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & 0x40000) != 0) {
                while(v0 != null) {
                    if((v0.getKindSet$ui_release() & 0x40000) != 0) {
                        v v1 = v0;
                        e e0 = null;
                        while(true) {
                            boolean z = true;
                            if(v1 == null) {
                                break;
                            }
                            if(v1 instanceof k1) {
                                if(A.areEqual(k10.getTraverseKey(), ((k1)v1).getTraverseKey()) && c.areObjectsOfSameType(k10, ((k1)v1))) {
                                    z = ((Boolean)l0.invoke(((k1)v1))).booleanValue();
                                }
                                if(!z) {
                                    return;
                                }
                            }
                            else if((v1.getKindSet$ui_release() & 0x40000) != 0 && v1 instanceof m) {
                                v v2 = ((m)v1).getDelegate$ui_release();
                                int v3 = 0;
                                while(v2 != null) {
                                    if((v2.getKindSet$ui_release() & 0x40000) != 0) {
                                        ++v3;
                                        if(v3 == 1) {
                                            v1 = v2;
                                        }
                                        else {
                                            if(e0 == null) {
                                                e0 = new e(new v[16], 0);
                                            }
                                            if(v1 != null) {
                                                e0.add(v1);
                                                v1 = null;
                                            }
                                            e0.add(v2);
                                        }
                                    }
                                    v2 = v2.getChild$ui_release();
                                }
                                if(v3 != 1) {
                                    goto label_34;
                                }
                                continue;
                            }
                        label_34:
                            v1 = k.access$pop(e0);
                        }
                    }
                    v0 = v0.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v0 = y00.getTail$ui_release();
                    continue;
                }
            }
            v0 = null;
        }
    }

    public static final void traverseChildren(j j0, Object object0, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        e e0 = new e(new v[16], 0);
        v v0 = ((v)j0).getNode().getChild$ui_release();
        if(v0 == null) {
            k.access$addLayoutNodeChildren(e0, ((v)j0).getNode());
        }
        else {
            e0.add(v0);
        }
        while(e0.isNotEmpty()) {
            v v1 = (v)a.g(e0, 1);
            if((v1.getAggregateChildKindSet$ui_release() & 0x40000) == 0) {
                k.access$addLayoutNodeChildren(e0, v1);
            }
            else {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x40000) != 0) {
                        e e1 = null;
                        while(v1 != null) {
                            if(v1 instanceof k1) {
                                if(!(A.areEqual(object0, ((k1)v1).getTraverseKey()) ? ((Boolean)l0.invoke(((k1)v1))).booleanValue() : true)) {
                                    return;
                                }
                            }
                            else if((v1.getKindSet$ui_release() & 0x40000) != 0 && v1 instanceof m) {
                                v v2 = ((m)v1).getDelegate$ui_release();
                                int v3 = 0;
                                while(v2 != null) {
                                    if((v2.getKindSet$ui_release() & 0x40000) != 0) {
                                        ++v3;
                                        if(v3 == 1) {
                                            v1 = v2;
                                        }
                                        else {
                                            if(e1 == null) {
                                                e1 = new e(new v[16], 0);
                                            }
                                            if(v1 != null) {
                                                e1.add(v1);
                                                v1 = null;
                                            }
                                            e1.add(v2);
                                        }
                                    }
                                    v2 = v2.getChild$ui_release();
                                }
                                if(v3 != 1) {
                                    goto label_39;
                                }
                                continue;
                            }
                        label_39:
                            v1 = k.access$pop(e1);
                        }
                        break;
                    }
                    v1 = v1.getChild$ui_release();
                }
            }
        }
    }

    public static final void traverseChildren(k1 k10, l l0) {
        if(!((v)k10).getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        e e0 = new e(new v[16], 0);
        v v0 = ((v)k10).getNode().getChild$ui_release();
        if(v0 == null) {
            k.access$addLayoutNodeChildren(e0, ((v)k10).getNode());
        }
        else {
            e0.add(v0);
        }
        while(e0.isNotEmpty()) {
            v v1 = (v)a.g(e0, 1);
            if((v1.getAggregateChildKindSet$ui_release() & 0x40000) == 0) {
                k.access$addLayoutNodeChildren(e0, v1);
            }
            else {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x40000) != 0) {
                        e e1 = null;
                        while(v1 != null) {
                            if(v1 instanceof k1) {
                                if(!(!A.areEqual(k10.getTraverseKey(), ((k1)v1).getTraverseKey()) || !c.areObjectsOfSameType(k10, ((k1)v1)) ? true : ((Boolean)l0.invoke(((k1)v1))).booleanValue())) {
                                    return;
                                }
                            }
                            else if((v1.getKindSet$ui_release() & 0x40000) != 0 && v1 instanceof m) {
                                v v2 = ((m)v1).getDelegate$ui_release();
                                int v3 = 0;
                                while(v2 != null) {
                                    if((v2.getKindSet$ui_release() & 0x40000) != 0) {
                                        ++v3;
                                        if(v3 == 1) {
                                            v1 = v2;
                                        }
                                        else {
                                            if(e1 == null) {
                                                e1 = new e(new v[16], 0);
                                            }
                                            if(v1 != null) {
                                                e1.add(v1);
                                                v1 = null;
                                            }
                                            e1.add(v2);
                                        }
                                    }
                                    v2 = v2.getChild$ui_release();
                                }
                                if(v3 != 1) {
                                    goto label_39;
                                }
                                continue;
                            }
                        label_39:
                            v1 = k.access$pop(e1);
                        }
                        break;
                    }
                    v1 = v1.getChild$ui_release();
                }
            }
        }
    }

    public static final void traverseDescendants(j j0, Object object0, l l0) {
        if(!((v)j0).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitSubtreeIf called on an unattached node");
        }
        e e0 = new e(new v[16], 0);
        v v0 = ((v)j0).getNode().getChild$ui_release();
        if(v0 == null) {
            k.access$addLayoutNodeChildren(e0, ((v)j0).getNode());
        }
        else {
            e0.add(v0);
        }
    label_8:
        while(e0.isNotEmpty()) {
            v v1 = (v)a.g(e0, 1);
            if((v1.getAggregateChildKindSet$ui_release() & 0x40000) != 0) {
                v v2 = v1;
                while(v2 != null) {
                    if((v2.getKindSet$ui_release() & 0x40000) != 0) {
                        v v3 = v2;
                        e e1 = null;
                        while(v3 != null) {
                            if(v3 instanceof k1) {
                                TraversableNode.Companion.TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction0 = A.areEqual(object0, ((k1)v3).getTraverseKey()) ? ((TraversableNode.Companion.TraverseDescendantsAction)l0.invoke(((k1)v3))) : TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
                                if(traversableNode$Companion$TraverseDescendantsAction0 == TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal) {
                                    return;
                                }
                                if(traversableNode$Companion$TraverseDescendantsAction0 == TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal) {
                                    continue label_8;
                                }
                            }
                            else if((v3.getKindSet$ui_release() & 0x40000) != 0 && v3 instanceof m) {
                                v v4 = ((m)v3).getDelegate$ui_release();
                                int v5 = 0;
                                while(v4 != null) {
                                    if((v4.getKindSet$ui_release() & 0x40000) != 0) {
                                        ++v5;
                                        if(v5 == 1) {
                                            v3 = v4;
                                        }
                                        else {
                                            if(e1 == null) {
                                                e1 = new e(new v[16], 0);
                                            }
                                            if(v3 != null) {
                                                e1.add(v3);
                                                v3 = null;
                                            }
                                            e1.add(v4);
                                        }
                                    }
                                    v4 = v4.getChild$ui_release();
                                }
                                if(v5 != 1) {
                                    goto label_41;
                                }
                                continue;
                            }
                        label_41:
                            v3 = k.access$pop(e1);
                        }
                    }
                    v2 = v2.getChild$ui_release();
                }
            }
            k.access$addLayoutNodeChildren(e0, v1);
        }
    }

    public static final void traverseDescendants(k1 k10, l l0) {
        if(!((v)k10).getNode().isAttached()) {
            W.a.throwIllegalStateException("visitSubtreeIf called on an unattached node");
        }
        e e0 = new e(new v[16], 0);
        v v0 = ((v)k10).getNode().getChild$ui_release();
        if(v0 == null) {
            k.access$addLayoutNodeChildren(e0, ((v)k10).getNode());
        }
        else {
            e0.add(v0);
        }
    label_8:
        while(e0.isNotEmpty()) {
            v v1 = (v)a.g(e0, 1);
            if((v1.getAggregateChildKindSet$ui_release() & 0x40000) != 0) {
                v v2 = v1;
                while(v2 != null) {
                    if((v2.getKindSet$ui_release() & 0x40000) != 0) {
                        v v3 = v2;
                        e e1 = null;
                        while(v3 != null) {
                            if(v3 instanceof k1) {
                                TraversableNode.Companion.TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction0 = !A.areEqual(k10.getTraverseKey(), ((k1)v3).getTraverseKey()) || !c.areObjectsOfSameType(k10, ((k1)v3)) ? TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal : ((TraversableNode.Companion.TraverseDescendantsAction)l0.invoke(((k1)v3)));
                                if(traversableNode$Companion$TraverseDescendantsAction0 == TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal) {
                                    return;
                                }
                                if(traversableNode$Companion$TraverseDescendantsAction0 == TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal) {
                                    continue label_8;
                                }
                            }
                            else if((v3.getKindSet$ui_release() & 0x40000) != 0 && v3 instanceof m) {
                                v v4 = ((m)v3).getDelegate$ui_release();
                                int v5 = 0;
                                while(v4 != null) {
                                    if((v4.getKindSet$ui_release() & 0x40000) != 0) {
                                        ++v5;
                                        if(v5 == 1) {
                                            v3 = v4;
                                        }
                                        else {
                                            if(e1 == null) {
                                                e1 = new e(new v[16], 0);
                                            }
                                            if(v3 != null) {
                                                e1.add(v3);
                                                v3 = null;
                                            }
                                            e1.add(v4);
                                        }
                                    }
                                    v4 = v4.getChild$ui_release();
                                }
                                if(v5 != 1) {
                                    goto label_41;
                                }
                                continue;
                            }
                        label_41:
                            v3 = k.access$pop(e1);
                        }
                    }
                    v2 = v2.getChild$ui_release();
                }
            }
            k.access$addLayoutNodeChildren(e0, v1);
        }
    }
}

