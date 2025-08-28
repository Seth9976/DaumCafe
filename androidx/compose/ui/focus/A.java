package androidx.compose.ui.focus;

import U7.l;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.layout.q;
import androidx.compose.ui.layout.r;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.v;
import kotlin.jvm.internal.A;

public abstract class a {
    public static final Object searchBeyondBounds--OM-vw8(FocusTargetNode focusTargetNode0, int v, l l0) {
        if(!focusTargetNode0.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v1 = focusTargetNode0.getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(focusTargetNode0);
    alab1:
        while(true) {
            v v2 = null;
            if(layoutNode0 == null) {
                break;
            }
            if((androidx.compose.ui.contentcapture.a.e(layoutNode0) & 0x400) != 0) {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x400) != 0) {
                        v2 = v1;
                        e e0 = null;
                        while(v2 != null) {
                            if(v2 instanceof FocusTargetNode) {
                                break alab1;
                            }
                            if((v2.getKindSet$ui_release() & 0x400) != 0 && v2 instanceof m) {
                                v v3 = ((m)v2).getDelegate$ui_release();
                                int v4 = 0;
                                while(v3 != null) {
                                    if((v3.getKindSet$ui_release() & 0x400) != 0) {
                                        ++v4;
                                        if(v4 == 1) {
                                            v2 = v3;
                                        }
                                        else {
                                            if(e0 == null) {
                                                e0 = new e(new v[16], 0);
                                            }
                                            if(v2 != null) {
                                                e0.add(v2);
                                                v2 = null;
                                            }
                                            e0.add(v3);
                                        }
                                    }
                                    v3 = v3.getChild$ui_release();
                                }
                                if(v4 != 1) {
                                    v2 = k.access$pop(e0);
                                }
                            }
                            else {
                                v2 = k.access$pop(e0);
                            }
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
        if(((FocusTargetNode)v2) != null && A.areEqual(((FocusTargetNode)v2).getBeyondBoundsLayoutParent(), focusTargetNode0.getBeyondBoundsLayoutParent())) {
            return null;
        }
        r r0 = focusTargetNode0.getBeyondBoundsLayoutParent();
        if(r0 != null) {
            d d0 = androidx.compose.ui.focus.e.Companion;
            if(androidx.compose.ui.focus.e.equals-impl0(v, d0.getUp-dhqQ-8s())) {
                return ((androidx.compose.foundation.lazy.layout.r)r0).layout-o7g1Pn8(q.Companion.getAbove-hoxUOeE(), l0);
            }
            if(androidx.compose.ui.focus.e.equals-impl0(v, d0.getDown-dhqQ-8s())) {
                return ((androidx.compose.foundation.lazy.layout.r)r0).layout-o7g1Pn8(q.Companion.getBelow-hoxUOeE(), l0);
            }
            if(androidx.compose.ui.focus.e.equals-impl0(v, d0.getLeft-dhqQ-8s())) {
                return ((androidx.compose.foundation.lazy.layout.r)r0).layout-o7g1Pn8(q.Companion.getLeft-hoxUOeE(), l0);
            }
            if(androidx.compose.ui.focus.e.equals-impl0(v, d0.getRight-dhqQ-8s())) {
                return ((androidx.compose.foundation.lazy.layout.r)r0).layout-o7g1Pn8(q.Companion.getRight-hoxUOeE(), l0);
            }
            if(androidx.compose.ui.focus.e.equals-impl0(v, d0.getNext-dhqQ-8s())) {
                return ((androidx.compose.foundation.lazy.layout.r)r0).layout-o7g1Pn8(q.Companion.getAfter-hoxUOeE(), l0);
            }
            if(!androidx.compose.ui.focus.e.equals-impl0(v, d0.getPrevious-dhqQ-8s())) {
                throw new IllegalStateException("Unsupported direction for beyond bounds layout");
            }
            return ((androidx.compose.foundation.lazy.layout.r)r0).layout-o7g1Pn8(q.Companion.getBefore-hoxUOeE(), l0);
        }
        return null;
    }
}

