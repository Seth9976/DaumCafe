package androidx.compose.ui.node;

import androidx.compose.runtime.collection.e;
import androidx.compose.ui.u;
import androidx.compose.ui.v;
import kotlin.jvm.internal.A;

public final class w0 implements p {
    public v a;
    public int b;
    public e c;
    public e d;
    public boolean e;
    public final y0 f;

    public w0(y0 y00, v v0, int v1, e e0, e e1, boolean z) {
        this.f = y00;
        super();
        this.a = v0;
        this.b = v1;
        this.c = e0;
        this.d = e1;
        this.e = z;
    }

    @Override  // androidx.compose.ui.node.p
    public boolean areItemsTheSame(int v, int v1) {
        return A0.actionForModifiers(((u)this.c.getContent()[this.b + v]), ((u)this.d.getContent()[this.b + v1])) != 0;
    }

    public final e getAfter() {
        return this.d;
    }

    public final e getBefore() {
        return this.c;
    }

    public final v getNode() {
        return this.a;
    }

    public final int getOffset() {
        return this.b;
    }

    public final boolean getShouldAttachOnInsert() {
        return this.e;
    }

    @Override  // androidx.compose.ui.node.p
    public void insert(int v) {
        y0 y00 = this.f;
        this.a = y0.access$createAndInsertNodeAsChild(y00, ((u)this.d.getContent()[this.b + v]), this.a);
        y0.access$getLogger$p(y00);
        if(this.e) {
            v v1 = this.a.getChild$ui_release();
            A.checkNotNull(v1);
            NodeCoordinator nodeCoordinator0 = v1.getCoordinator$ui_release();
            A.checkNotNull(nodeCoordinator0);
            K k0 = k.asLayoutModifierNode(this.a);
            if(k0 == null) {
                this.a.updateCoordinator$ui_release(nodeCoordinator0);
            }
            else {
                O o0 = new O(y00.getLayoutNode(), k0);
                this.a.updateCoordinator$ui_release(o0);
                y0.access$propagateCoordinator(y00, this.a, o0);
                o0.setWrappedBy$ui_release(nodeCoordinator0.getWrappedBy$ui_release());
                o0.setWrapped$ui_release(nodeCoordinator0);
                nodeCoordinator0.setWrappedBy$ui_release(o0);
            }
            this.a.markAsAttached$ui_release();
            this.a.runAttachLifecycle$ui_release();
            H0.autoInvalidateInsertedNode(this.a);
            return;
        }
        this.a.setInsertedNodeAwaitingAttachForInvalidation$ui_release(true);
    }

    @Override  // androidx.compose.ui.node.p
    public void remove(int v, int v1) {
        v v2 = this.a.getChild$ui_release();
        A.checkNotNull(v2);
        y0 y00 = this.f;
        y0.access$getLogger$p(y00);
        if((2 & v2.getKindSet$ui_release()) != 0) {
            NodeCoordinator nodeCoordinator0 = v2.getCoordinator$ui_release();
            A.checkNotNull(nodeCoordinator0);
            NodeCoordinator nodeCoordinator1 = nodeCoordinator0.getWrappedBy$ui_release();
            NodeCoordinator nodeCoordinator2 = nodeCoordinator0.getWrapped$ui_release();
            A.checkNotNull(nodeCoordinator2);
            if(nodeCoordinator1 != null) {
                nodeCoordinator1.setWrapped$ui_release(nodeCoordinator2);
            }
            nodeCoordinator2.setWrappedBy$ui_release(nodeCoordinator1);
            y0.access$propagateCoordinator(y00, this.a, nodeCoordinator2);
        }
        this.a = y0.access$detachAndRemoveNode(y00, v2);
    }

    @Override  // androidx.compose.ui.node.p
    public void same(int v, int v1) {
        v v2 = this.a.getChild$ui_release();
        A.checkNotNull(v2);
        this.a = v2;
        u u0 = (u)this.c.getContent()[this.b + v];
        u u1 = (u)this.d.getContent()[this.b + v1];
        boolean z = A.areEqual(u0, u1);
        y0 y00 = this.f;
        if(!z) {
            y0.access$updateNode(y00, u0, u1, this.a);
            y0.access$getLogger$p(y00);
            return;
        }
        y0.access$getLogger$p(y00);
    }

    public final void setAfter(e e0) {
        this.d = e0;
    }

    public final void setBefore(e e0) {
        this.c = e0;
    }

    public final void setNode(v v0) {
        this.a = v0;
    }

    public final void setOffset(int v) {
        this.b = v;
    }

    public final void setShouldAttachOnInsert(boolean z) {
        this.e = z;
    }
}

