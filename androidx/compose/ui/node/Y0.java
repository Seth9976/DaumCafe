package androidx.compose.ui.node;

import U7.l;
import W.a;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.layout.v0;
import androidx.compose.ui.u;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.collections.h0;

public final class y0 {
    public static final int $stable = 8;
    public final LayoutNode a;
    public final A b;
    public NodeCoordinator c;
    public final i1 d;
    public v e;
    public e f;
    public e g;
    public w0 h;

    public y0(LayoutNode layoutNode0) {
        super();
        this.a = layoutNode0;
        A a0 = new A(layoutNode0);
        this.b = a0;
        this.c = a0;
        i1 i10 = a0.getTail();
        this.d = i10;
        this.e = i10;
    }

    public static v a(u u0, v v0) {
        v v1;
        if(u0 instanceof r0) {
            v1 = ((r0)u0).create();
            v1.setKindSet$ui_release(H0.calculateNodeKindSetFromIncludingDelegates(v1));
        }
        else {
            v1 = new BackwardsCompatNode(u0);
        }
        if(v1.isAttached()) {
            a.throwIllegalStateException("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        v1.setInsertedNodeAwaitingAttachForInvalidation$ui_release(true);
        v v2 = v0.getChild$ui_release();
        if(v2 != null) {
            v2.setParent$ui_release(v1);
            v1.setChild$ui_release(v2);
        }
        v0.setChild$ui_release(v1);
        v1.setParent$ui_release(v0);
        return v1;
    }

    public static final v access$createAndInsertNodeAsChild(y0 y00, u u0, v v0) {
        y00.getClass();
        return y0.a(u0, v0);
    }

    public static final v access$detachAndRemoveNode(y0 y00, v v0) {
        y00.getClass();
        return y0.b(v0);
    }

    public static final int access$getAggregateChildKindSet(y0 y00) {
        return y00.e.getAggregateChildKindSet$ui_release();
    }

    public static final x0 access$getLogger$p(y0 y00) {
        y00.getClass();
        return null;
    }

    public static final void access$propagateCoordinator(y0 y00, v v0, NodeCoordinator nodeCoordinator0) {
        y00.getClass();
        for(v v1 = v0.getParent$ui_release(); v1 != null; v1 = v1.getParent$ui_release()) {
            if(v1 == A0.a) {
                LayoutNode layoutNode0 = y00.a.getParent$ui_release();
                nodeCoordinator0.setWrappedBy$ui_release((layoutNode0 == null ? null : layoutNode0.getInnerCoordinator$ui_release()));
                y00.c = nodeCoordinator0;
                return;
            }
            if((2 & v1.getKindSet$ui_release()) != 0) {
                break;
            }
            v1.updateCoordinator$ui_release(nodeCoordinator0);
        }
    }

    public static final void access$updateNode(y0 y00, u u0, u u1, v v0) {
        y00.getClass();
        y0.d(u0, u1, v0);
    }

    public static v b(v v0) {
        if(v0.isAttached()) {
            H0.autoInvalidateRemovedNode(v0);
            v0.runDetachLifecycle$ui_release();
            v0.markAsDetached$ui_release();
        }
        v v1 = v0.getChild$ui_release();
        v v2 = v0.getParent$ui_release();
        if(v1 != null) {
            v1.setParent$ui_release(v2);
            v0.setChild$ui_release(null);
        }
        if(v2 != null) {
            v2.setChild$ui_release(v1);
            v0.setParent$ui_release(null);
        }
        kotlin.jvm.internal.A.checkNotNull(v2);
        return v2;
    }

    public final void c(int v, e e0, e e1, v v1, boolean z) {
        w0 w00 = this.h;
        if(w00 == null) {
            w00 = new w0(this, v1, v, e0, e1, z);
            this.h = w00;
        }
        else {
            w00.setNode(v1);
            w00.setOffset(v);
            w00.setBefore(e0);
            w00.setAfter(e1);
            w00.setShouldAttachOnInsert(z);
        }
        u0.executeDiff(e0.getSize() - v, e1.getSize() - v, w00);
        v v2 = this.d.getParent$ui_release();
        int v3 = 0;
        while(v2 != null && v2 != A0.a) {
            v3 |= v2.getKindSet$ui_release();
            v2.setAggregateChildKindSet$ui_release(v3);
            v2 = v2.getParent$ui_release();
        }
    }

    public static void d(u u0, u u1, v v0) {
        if(u0 instanceof r0 && u1 instanceof r0) {
            A0.access$updateUnsafe(((r0)u1), v0);
            if(v0.isAttached()) {
                H0.autoInvalidateUpdatedNode(v0);
                return;
            }
            v0.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(true);
            return;
        }
        if(!(v0 instanceof BackwardsCompatNode)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        ((BackwardsCompatNode)v0).setElement(u1);
        if(v0.isAttached()) {
            H0.autoInvalidateUpdatedNode(v0);
            return;
        }
        v0.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(true);
    }

    public final Object firstFromHead-aLcG6gQ$ui_release(int v, l l0) {
        if((y0.access$getAggregateChildKindSet(this) & v) != 0) {
            for(v v1 = this.getHead$ui_release(); v1 != null; v1 = v1.getChild$ui_release()) {
                if((v1.getKindSet$ui_release() & v) != 0) {
                    for(Object object0 = v1; object0 != null; object0 = k.access$pop(null)) {
                        kotlin.jvm.internal.A.reifiedOperationMarker(3, "T");
                        if(((Boolean)l0.invoke(object0)).booleanValue()) {
                            return object0;
                        }
                    }
                }
                if((v1.getAggregateChildKindSet$ui_release() & v) == 0) {
                    break;
                }
            }
        }
        return null;
    }

    public final v getHead$ui_release() {
        return this.e;
    }

    public final A getInnerCoordinator$ui_release() {
        return this.b;
    }

    public final LayoutNode getLayoutNode() {
        return this.a;
    }

    public final List getModifierInfo() {
        e e0 = this.f;
        if(e0 == null) {
            return h0.emptyList();
        }
        e e1 = new e(new v0[e0.getSize()], 0);
        v v1 = this.getHead$ui_release();
        for(int v = 0; v1 != null && v1 != this.getTail$ui_release(); ++v) {
            NodeCoordinator nodeCoordinator0 = v1.getCoordinator$ui_release();
            if(nodeCoordinator0 == null) {
                throw new IllegalArgumentException("getModifierInfo called on node with no coordinator");
            }
            U0 u00 = nodeCoordinator0.getLayer();
            U0 u01 = this.b.getLayer();
            v v2 = v1.getChild$ui_release();
            if(v2 != this.d || v1.getCoordinator$ui_release() == v2.getCoordinator$ui_release()) {
                u01 = null;
            }
            if(u00 == null) {
                u00 = u01;
            }
            e1.add(new v0(((w)e0.getContent()[v]), nodeCoordinator0, u00));
            v1 = v1.getChild$ui_release();
        }
        return e1.asMutableList();
    }

    public final NodeCoordinator getOuterCoordinator$ui_release() {
        return this.c;
    }

    public final v getTail$ui_release() {
        return this.d;
    }

    public final boolean has$ui_release(int v) {
        return (v & this.e.getAggregateChildKindSet$ui_release()) != 0;
    }

    public final boolean has-H91voCI$ui_release(int v) {
        return (v & this.e.getAggregateChildKindSet$ui_release()) != 0;
    }

    public final Object head-H91voCI$ui_release(int v) {
        if((y0.access$getAggregateChildKindSet(this) & v) != 0) {
            for(Object object0 = this.getHead$ui_release(); object0 != null; object0 = ((v)object0).getChild$ui_release()) {
                if((((v)object0).getKindSet$ui_release() & v) != 0) {
                    kotlin.jvm.internal.A.reifiedOperationMarker(3, "T");
                    return object0;
                }
                if((((v)object0).getAggregateChildKindSet$ui_release() & v) == 0) {
                    break;
                }
            }
        }
        return null;
    }

    public final void headToTail$ui_release(int v, l l0) {
        if((y0.access$getAggregateChildKindSet(this) & v) == 0) {
            return;
        }
        for(v v1 = this.getHead$ui_release(); v1 != null; v1 = v1.getChild$ui_release()) {
            if((v1.getKindSet$ui_release() & v) != 0) {
                l0.invoke(v1);
            }
            if((v1.getAggregateChildKindSet$ui_release() & v) == 0) {
                return;
            }
        }
    }

    public final void headToTail$ui_release(l l0) {
        for(v v0 = this.getHead$ui_release(); v0 != null; v0 = v0.getChild$ui_release()) {
            l0.invoke(v0);
        }
    }

    public final void headToTail-aLcG6gQ$ui_release(int v, l l0) {
        if((y0.access$getAggregateChildKindSet(this) & v) != 0) {
            for(v v1 = this.getHead$ui_release(); v1 != null; v1 = v1.getChild$ui_release()) {
                if((v1.getKindSet$ui_release() & v) != 0) {
                    for(v v2 = v1; v2 != null; v2 = k.access$pop(null)) {
                        kotlin.jvm.internal.A.reifiedOperationMarker(3, "T");
                        l0.invoke(v2);
                    }
                }
                if((v1.getAggregateChildKindSet$ui_release() & v) == 0) {
                    break;
                }
            }
        }
    }

    public final void headToTailExclusive$ui_release(l l0) {
        for(v v0 = this.getHead$ui_release(); v0 != null && v0 != this.getTail$ui_release(); v0 = v0.getChild$ui_release()) {
            l0.invoke(v0);
        }
    }

    public final void markAsAttached() {
        for(v v0 = this.getHead$ui_release(); v0 != null; v0 = v0.getChild$ui_release()) {
            v0.markAsAttached$ui_release();
        }
    }

    public final void markAsDetached$ui_release() {
        for(v v0 = this.getTail$ui_release(); v0 != null; v0 = v0.getParent$ui_release()) {
            if(v0.isAttached()) {
                v0.markAsDetached$ui_release();
            }
        }
    }

    public final void resetState$ui_release() {
        for(v v0 = this.getTail$ui_release(); v0 != null; v0 = v0.getParent$ui_release()) {
            if(v0.isAttached()) {
                v0.reset$ui_release();
            }
        }
        this.runDetachLifecycle$ui_release();
        this.markAsDetached$ui_release();
    }

    public final void runAttachLifecycle() {
        for(v v0 = this.getHead$ui_release(); v0 != null; v0 = v0.getChild$ui_release()) {
            v0.runAttachLifecycle$ui_release();
            if(v0.getInsertedNodeAwaitingAttachForInvalidation$ui_release()) {
                H0.autoInvalidateInsertedNode(v0);
            }
            if(v0.getUpdatedNodeAwaitingAttachForInvalidation$ui_release()) {
                H0.autoInvalidateUpdatedNode(v0);
            }
            v0.setInsertedNodeAwaitingAttachForInvalidation$ui_release(false);
            v0.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(false);
        }
    }

    public final void runDetachLifecycle$ui_release() {
        for(v v0 = this.getTail$ui_release(); v0 != null; v0 = v0.getParent$ui_release()) {
            if(v0.isAttached()) {
                v0.runDetachLifecycle$ui_release();
            }
        }
    }

    public final void syncCoordinators() {
        O o0;
        LayoutNode layoutNode0;
        v v0 = this.d.getParent$ui_release();
        A a0 = this.b;
        while(true) {
            layoutNode0 = this.a;
            if(v0 == null) {
                break;
            }
            K k0 = k.asLayoutModifierNode(v0);
            if(k0 == null) {
                v0.updateCoordinator$ui_release(a0);
            }
            else {
                if(v0.getCoordinator$ui_release() == null) {
                    O o1 = new O(layoutNode0, k0);
                    v0.updateCoordinator$ui_release(o1);
                    o0 = o1;
                }
                else {
                    NodeCoordinator nodeCoordinator0 = v0.getCoordinator$ui_release();
                    kotlin.jvm.internal.A.checkNotNull(nodeCoordinator0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                    o0 = (O)nodeCoordinator0;
                    o0.setLayoutModifierNode$ui_release(k0);
                    if(o0.getLayoutModifierNode() != v0) {
                        o0.onLayoutModifierNodeChanged();
                    }
                }
                a0.setWrappedBy$ui_release(o0);
                o0.setWrapped$ui_release(a0);
                a0 = o0;
            }
            v0 = v0.getParent$ui_release();
        }
        LayoutNode layoutNode1 = layoutNode0.getParent$ui_release();
        a0.setWrappedBy$ui_release((layoutNode1 == null ? null : layoutNode1.getInnerCoordinator$ui_release()));
        this.c = a0;
    }

    public final Object tail-H91voCI$ui_release(int v) {
        if((y0.access$getAggregateChildKindSet(this) & v) != 0) {
            for(Object object0 = this.getTail$ui_release(); object0 != null; object0 = ((v)object0).getParent$ui_release()) {
                if((((v)object0).getKindSet$ui_release() & v) != 0) {
                    kotlin.jvm.internal.A.reifiedOperationMarker(3, "T");
                    return object0;
                }
            }
        }
        return null;
    }

    public final void tailToHead$ui_release(int v, l l0) {
        if((y0.access$getAggregateChildKindSet(this) & v) == 0) {
            return;
        }
        for(v v1 = this.getTail$ui_release(); v1 != null; v1 = v1.getParent$ui_release()) {
            if((v1.getKindSet$ui_release() & v) != 0) {
                l0.invoke(v1);
            }
        }
    }

    public final void tailToHead$ui_release(l l0) {
        for(v v0 = this.getTail$ui_release(); v0 != null; v0 = v0.getParent$ui_release()) {
            l0.invoke(v0);
        }
    }

    public final void tailToHead-aLcG6gQ$ui_release(int v, l l0) {
        if((y0.access$getAggregateChildKindSet(this) & v) != 0) {
            for(v v1 = this.getTail$ui_release(); v1 != null; v1 = v1.getParent$ui_release()) {
                if((v1.getKindSet$ui_release() & v) != 0) {
                    for(v v2 = v1; v2 != null; v2 = k.access$pop(null)) {
                        kotlin.jvm.internal.A.reifiedOperationMarker(3, "T");
                        l0.invoke(v2);
                    }
                }
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("[");
        i1 i10 = this.d;
        if(this.e == i10) {
            stringBuilder0.append("]");
        }
        else {
            for(v v0 = this.getHead$ui_release(); v0 != null && v0 != this.getTail$ui_release(); v0 = v0.getChild$ui_release()) {
                stringBuilder0.append(String.valueOf(v0));
                if(v0.getChild$ui_release() == i10) {
                    stringBuilder0.append("]");
                    break;
                }
                stringBuilder0.append(",");
            }
        }
        String s = stringBuilder0.toString();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public final void updateFrom$ui_release(w w0) {
        if(this.e == A0.a) {
            a.throwIllegalStateException("padChain called on already padded chain");
        }
        v v0 = this.e;
        v0.setParent$ui_release(A0.a);
        A0.a.setChild$ui_release(v0);
        z0 z00 = A0.a;
        e e0 = this.f;
        int v1 = 0;
        int v2 = e0 == null ? 0 : e0.getSize();
        e e1 = A0.access$fillVector(w0, (this.g == null ? new e(new u[16], 0) : this.g));
        v v3 = this.d;
        LayoutNode layoutNode0 = this.a;
        if(e1.getSize() == v2) {
            v v4 = z00.getChild$ui_release();
            int v5 = 0;
        label_15:
            while(v4 != null && v5 < v2) {
                if(e0 == null) {
                    throw androidx.compose.ui.contentcapture.a.y("expected prior modifier list to be non-empty");
                }
                u u0 = (u)e0.getContent()[v5];
                u u1 = (u)e1.getContent()[v5];
                switch(A0.actionForModifiers(u0, u1)) {
                    case 0: {
                        v4 = v4.getParent$ui_release();
                        break label_15;
                    }
                    case 1: {
                        y0.d(u0, u1, v4);
                    }
                }
                v4 = v4.getChild$ui_release();
                ++v5;
            }
            if(v5 < v2) {
                if(e0 == null) {
                    throw androidx.compose.ui.contentcapture.a.y("expected prior modifier list to be non-empty");
                }
                if(v4 == null) {
                    throw androidx.compose.ui.contentcapture.a.y("structuralUpdate requires a non-null tail");
                }
                this.c(v5, e0, e1, v4, !layoutNode0.getApplyingModifierOnAttach$ui_release());
                v1 = 1;
            }
        }
        else if(layoutNode0.getApplyingModifierOnAttach$ui_release() && v2 == 0) {
            v v6 = z00;
            for(int v7 = 0; v7 < e1.getSize(); ++v7) {
                v6 = y0.a(((u)e1.getContent()[v7]), v6);
            }
            for(v v8 = v3.getParent$ui_release(); v8 != null && v8 != A0.a; v8 = v8.getParent$ui_release()) {
                v1 |= v8.getKindSet$ui_release();
                v8.setAggregateChildKindSet$ui_release(v1);
            }
            v1 = 1;
        }
        else if(e1.getSize() == 0) {
            if(e0 == null) {
                throw androidx.compose.ui.contentcapture.a.y("expected prior modifier list to be non-empty");
            }
            v v9 = z00.getChild$ui_release();
            for(int v10 = 0; v9 != null && v10 < e0.getSize(); ++v10) {
                v9 = y0.b(v9).getChild$ui_release();
            }
            LayoutNode layoutNode1 = layoutNode0.getParent$ui_release();
            NodeCoordinator nodeCoordinator0 = layoutNode1 == null ? null : layoutNode1.getInnerCoordinator$ui_release();
            this.b.setWrappedBy$ui_release(nodeCoordinator0);
            this.c = this.b;
        }
        else {
            if(e0 == null) {
                e0 = new e(new u[16], 0);
            }
            this.c(0, e0, e1, z00, !layoutNode0.getApplyingModifierOnAttach$ui_release());
            v1 = 1;
        }
        this.f = e1;
        if(e0 == null) {
            e0 = null;
        }
        else {
            e0.clear();
        }
        this.g = e0;
        if(z00 != A0.a) {
            a.throwIllegalStateException("trimChain called on already trimmed chain");
        }
        v v11 = A0.a.getChild$ui_release();
        if(v11 != null) {
            v3 = v11;
        }
        v3.setParent$ui_release(null);
        A0.a.setChild$ui_release(null);
        A0.a.setAggregateChildKindSet$ui_release(-1);
        A0.a.updateCoordinator$ui_release(null);
        if(v3 == A0.a) {
            a.throwIllegalStateException("trimChain did not update the head");
        }
        this.e = v3;
        if(v1 != 0) {
            this.syncCoordinators();
        }
    }

    public final void useLogger$ui_release(x0 x00) {
    }
}

