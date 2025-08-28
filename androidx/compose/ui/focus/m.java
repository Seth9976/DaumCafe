package androidx.compose.ui.focus;

import O.l;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.v;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public abstract class M {
    public static final FocusRequester customFocusSearch--OM-vw8(FocusTargetNode focusTargetNode0, int v, LayoutDirection layoutDirection0) {
        FocusRequester focusRequester0;
        FocusProperties focusProperties0 = focusTargetNode0.fetchFocusProperties$ui_release();
        d d0 = e.Companion;
        if(e.equals-impl0(v, d0.getNext-dhqQ-8s())) {
            return focusProperties0.getNext();
        }
        if(e.equals-impl0(v, d0.getPrevious-dhqQ-8s())) {
            return focusProperties0.getPrevious();
        }
        if(e.equals-impl0(v, d0.getUp-dhqQ-8s())) {
            return focusProperties0.getUp();
        }
        if(e.equals-impl0(v, d0.getDown-dhqQ-8s())) {
            return focusProperties0.getDown();
        }
        if(e.equals-impl0(v, d0.getLeft-dhqQ-8s())) {
            switch(L.$EnumSwitchMapping$0[layoutDirection0.ordinal()]) {
                case 1: {
                    focusRequester0 = focusProperties0.getStart();
                    break;
                }
                case 2: {
                    focusRequester0 = focusProperties0.getEnd();
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if(focusRequester0 == FocusRequester.Companion.getDefault()) {
                focusRequester0 = null;
            }
            return focusRequester0 == null ? focusProperties0.getLeft() : focusRequester0;
        }
        if(e.equals-impl0(v, d0.getRight-dhqQ-8s())) {
            switch(L.$EnumSwitchMapping$0[layoutDirection0.ordinal()]) {
                case 1: {
                    focusRequester0 = focusProperties0.getEnd();
                    break;
                }
                case 2: {
                    focusRequester0 = focusProperties0.getStart();
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if(focusRequester0 == FocusRequester.Companion.getDefault()) {
                focusRequester0 = null;
            }
            return focusRequester0 == null ? focusProperties0.getRight() : focusRequester0;
        }
        if(e.equals-impl0(v, d0.getEnter-dhqQ-8s())) {
            return (FocusRequester)focusProperties0.getEnter().invoke(e.box-impl(v));
        }
        if(!e.equals-impl0(v, d0.getExit-dhqQ-8s())) {
            throw new IllegalStateException("invalid FocusDirection");
        }
        return (FocusRequester)focusProperties0.getExit().invoke(e.box-impl(v));
    }

    public static final FocusTargetNode findActiveFocusNode(FocusTargetNode focusTargetNode0) {
        switch(L.$EnumSwitchMapping$1[focusTargetNode0.getFocusState().ordinal()]) {
            case 2: {
                if(!focusTargetNode0.getNode().isAttached()) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                androidx.compose.runtime.collection.e e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
                v v0 = focusTargetNode0.getNode().getChild$ui_release();
                if(v0 == null) {
                    k.access$addLayoutNodeChildren(e0, focusTargetNode0.getNode());
                }
                else {
                    e0.add(v0);
                }
                while(e0.isNotEmpty()) {
                    v v1 = (v)a.g(e0, 1);
                    if((v1.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                        k.access$addLayoutNodeChildren(e0, v1);
                    }
                    else {
                        while(v1 != null) {
                            if((v1.getKindSet$ui_release() & 0x400) != 0) {
                                androidx.compose.runtime.collection.e e1 = null;
                                while(v1 != null) {
                                    if(v1 instanceof FocusTargetNode) {
                                        FocusTargetNode focusTargetNode1 = M.findActiveFocusNode(((FocusTargetNode)v1));
                                        if(focusTargetNode1 != null) {
                                            return focusTargetNode1;
                                        }
                                    }
                                    else if((v1.getKindSet$ui_release() & 0x400) != 0 && v1 instanceof m) {
                                        v v2 = ((m)v1).getDelegate$ui_release();
                                        int v3 = 0;
                                        while(v2 != null) {
                                            if((v2.getKindSet$ui_release() & 0x400) != 0) {
                                                ++v3;
                                                if(v3 == 1) {
                                                    v1 = v2;
                                                }
                                                else {
                                                    if(e1 == null) {
                                                        e1 = new androidx.compose.runtime.collection.e(new v[16], 0);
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
                                            goto label_43;
                                        }
                                        continue;
                                    }
                                label_43:
                                    v1 = k.access$pop(e1);
                                }
                                break;
                            }
                            v1 = v1.getChild$ui_release();
                        }
                    }
                }
                return null;
            }
            case 1: 
            case 3: {
                return focusTargetNode0;
            }
            case 4: {
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final l focusRect(FocusTargetNode focusTargetNode0) {
        NodeCoordinator nodeCoordinator0 = focusTargetNode0.getCoordinator$ui_release();
        if(nodeCoordinator0 != null) {
            l l0 = O.findRootCoordinates(nodeCoordinator0).localBoundingBoxOf(nodeCoordinator0, false);
            return l0 == null ? l.Companion.getZero() : l0;
        }
        return l.Companion.getZero();
    }

    public static final Boolean focusSearch-0X8WOeE(FocusTargetNode focusTargetNode0, int v, LayoutDirection layoutDirection0, l l0, U7.l l1) {
        int v1;
        Object object0 = null;
        d d0 = e.Companion;
        if((e.equals-impl0(v, d0.getNext-dhqQ-8s()) ? true : e.equals-impl0(v, d0.getPrevious-dhqQ-8s()))) {
            return Boolean.valueOf(P.oneDimensionalFocusSearch--OM-vw8(focusTargetNode0, v, l1));
        }
        if((((e.equals-impl0(v, d0.getLeft-dhqQ-8s()) ? true : e.equals-impl0(v, d0.getRight-dhqQ-8s())) ? true : e.equals-impl0(v, d0.getUp-dhqQ-8s())) ? true : e.equals-impl0(v, d0.getDown-dhqQ-8s()))) {
            return S.twoDimensionalFocusSearch-sMXa3k8(focusTargetNode0, v, l0, l1);
        }
        if(e.equals-impl0(v, d0.getEnter-dhqQ-8s())) {
            switch(L.$EnumSwitchMapping$0[layoutDirection0.ordinal()]) {
                case 1: {
                    v1 = d0.getRight-dhqQ-8s();
                    break;
                }
                case 2: {
                    v1 = d0.getLeft-dhqQ-8s();
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            FocusTargetNode focusTargetNode1 = M.findActiveFocusNode(focusTargetNode0);
            return focusTargetNode1 == null ? null : S.twoDimensionalFocusSearch-sMXa3k8(focusTargetNode1, v1, l0, l1);
        }
        if(!e.equals-impl0(v, d0.getExit-dhqQ-8s())) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + e.toString-impl(v)).toString());
        }
        FocusTargetNode focusTargetNode2 = M.findActiveFocusNode(focusTargetNode0);
        boolean z = false;
        if(focusTargetNode2 != null) {
            if(!focusTargetNode2.getNode().isAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            v v2 = focusTargetNode2.getNode().getParent$ui_release();
            LayoutNode layoutNode0 = k.requireLayoutNode(focusTargetNode2);
        label_21:
            while(layoutNode0 != null) {
                if((a.e(layoutNode0) & 0x400) != 0) {
                    while(v2 != null) {
                        if((v2.getKindSet$ui_release() & 0x400) != 0) {
                            v v3 = v2;
                            androidx.compose.runtime.collection.e e0 = null;
                            while(v3 != null) {
                                if(!(v3 instanceof FocusTargetNode)) {
                                    if((v3.getKindSet$ui_release() & 0x400) != 0 && v3 instanceof m) {
                                        v v4 = ((m)v3).getDelegate$ui_release();
                                        int v5 = 0;
                                        while(v4 != null) {
                                            if((v4.getKindSet$ui_release() & 0x400) != 0) {
                                                ++v5;
                                                if(v5 == 1) {
                                                    v3 = v4;
                                                }
                                                else {
                                                    if(e0 == null) {
                                                        e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                                    }
                                                    if(v3 != null) {
                                                        e0.add(v3);
                                                        v3 = null;
                                                    }
                                                    e0.add(v4);
                                                }
                                            }
                                            v4 = v4.getChild$ui_release();
                                        }
                                        if(v5 != 1) {
                                            goto label_50;
                                        }
                                        continue;
                                    }
                                }
                                else if(((FocusTargetNode)v3).fetchFocusProperties$ui_release().getCanFocus()) {
                                    object0 = (FocusTargetNode)v3;
                                    break label_21;
                                }
                            label_50:
                                v3 = k.access$pop(e0);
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
        if(object0 != null && !A.areEqual(object0, focusTargetNode0)) {
            z = ((Boolean)l1.invoke(object0)).booleanValue();
        }
        return Boolean.valueOf(z);
    }

    public static final FocusTargetNode getActiveChild(FocusTargetNode focusTargetNode0) {
        if(!focusTargetNode0.getNode().isAttached()) {
            return null;
        }
        if(!focusTargetNode0.getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.e e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
        v v0 = focusTargetNode0.getNode().getChild$ui_release();
        if(v0 == null) {
            k.access$addLayoutNodeChildren(e0, focusTargetNode0.getNode());
        }
        else {
            e0.add(v0);
        }
        while(e0.isNotEmpty()) {
            v v1 = (v)a.g(e0, 1);
            if((v1.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                k.access$addLayoutNodeChildren(e0, v1);
            }
            else {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x400) != 0) {
                        androidx.compose.runtime.collection.e e1 = null;
                        while(v1 != null) {
                            if(v1 instanceof FocusTargetNode) {
                                if(((FocusTargetNode)v1).getNode().isAttached()) {
                                    switch(L.$EnumSwitchMapping$1[((FocusTargetNode)v1).getFocusState().ordinal()]) {
                                        case 1: 
                                        case 2: 
                                        case 3: {
                                            return (FocusTargetNode)v1;
                                        }
                                    }
                                }
                            }
                            else if((v1.getKindSet$ui_release() & 0x400) != 0 && v1 instanceof m) {
                                v v2 = ((m)v1).getDelegate$ui_release();
                                int v3 = 0;
                                while(v2 != null) {
                                    if((v2.getKindSet$ui_release() & 0x400) != 0) {
                                        ++v3;
                                        if(v3 == 1) {
                                            v1 = v2;
                                        }
                                        else {
                                            if(e1 == null) {
                                                e1 = new androidx.compose.runtime.collection.e(new v[16], 0);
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
                                    goto label_43;
                                }
                                continue;
                            }
                        label_43:
                            v1 = k.access$pop(e1);
                        }
                        break;
                    }
                    v1 = v1.getChild$ui_release();
                }
            }
        }
        return null;
    }

    public static final boolean isEligibleForFocusSearch(FocusTargetNode focusTargetNode0) {
        NodeCoordinator nodeCoordinator0 = focusTargetNode0.getCoordinator$ui_release();
        if(nodeCoordinator0 != null) {
            LayoutNode layoutNode0 = nodeCoordinator0.getLayoutNode();
            if(layoutNode0 != null && layoutNode0.isPlaced()) {
                NodeCoordinator nodeCoordinator1 = focusTargetNode0.getCoordinator$ui_release();
                if(nodeCoordinator1 != null) {
                    LayoutNode layoutNode1 = nodeCoordinator1.getLayoutNode();
                    return layoutNode1 != null && layoutNode1.isAttached();
                }
            }
        }
        return false;
    }
}

