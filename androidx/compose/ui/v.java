package androidx.compose.ui;

import W.a;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.Q0;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.k;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public abstract class v implements j {
    public static final int $stable = 8;
    public v b;
    public V c;
    public int d;
    public int e;
    public v f;
    public v g;
    public Q0 h;
    public NodeCoordinator i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;

    public v() {
        super();
        this.b = this;
        this.e = -1;
    }

    public final int getAggregateChildKindSet$ui_release() {
        return this.e;
    }

    public final v getChild$ui_release() {
        return this.g;
    }

    public final NodeCoordinator getCoordinator$ui_release() {
        return this.i;
    }

    public final V getCoroutineScope() {
        V v0 = this.c;
        if(v0 == null) {
            v0 = W.CoroutineScope(((AndroidComposeView)k.requireOwner(this)).getCoroutineContext().plus(kotlinx.coroutines.Q0.Job(((N0)((AndroidComposeView)k.requireOwner(this)).getCoroutineContext().get(N0.Key)))));
            this.c = v0;
        }
        return v0;
    }

    public final boolean getInsertedNodeAwaitingAttachForInvalidation$ui_release() {
        return this.j;
    }

    public final int getKindSet$ui_release() {
        return this.d;
    }

    @Override  // androidx.compose.ui.node.j
    public final v getNode() {
        return this.b;
    }

    public static void getNode$annotations() {
    }

    public final Q0 getOwnerScope$ui_release() {
        return this.h;
    }

    public final v getParent$ui_release() {
        return this.f;
    }

    public boolean getShouldAutoInvalidate() {
        return true;
    }

    public static void getShouldAutoInvalidate$annotations() {
    }

    public final boolean getUpdatedNodeAwaitingAttachForInvalidation$ui_release() {
        return this.k;
    }

    public final boolean isAttached() {
        return this.n;
    }

    public final boolean isKind-H91voCI$ui_release(int v) {
        return (v & this.getKindSet$ui_release()) != 0;
    }

    public void markAsAttached$ui_release() {
        if(this.n) {
            a.throwIllegalStateException("node attached multiple times");
        }
        if(this.i == null) {
            a.throwIllegalStateException("attach invoked on a node without a coordinator");
        }
        this.n = true;
        this.l = true;
    }

    public void markAsDetached$ui_release() {
        if(!this.n) {
            a.throwIllegalStateException("Cannot detach a node that is not attached");
        }
        if(this.l) {
            a.throwIllegalStateException("Must run runAttachLifecycle() before markAsDetached()");
        }
        if(this.m) {
            a.throwIllegalStateException("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.n = false;
        V v0 = this.c;
        if(v0 != null) {
            W.cancel(v0, new ModifierNodeDetachedCancellationException());
            this.c = null;
        }
    }

    public void onAttach() {
    }

    public void onDetach() {
    }

    public void onReset() {
    }

    public void reset$ui_release() {
        if(!this.n) {
            a.throwIllegalStateException("reset() called on an unattached node");
        }
        this.onReset();
    }

    public void runAttachLifecycle$ui_release() {
        if(!this.n) {
            a.throwIllegalStateException("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if(!this.l) {
            a.throwIllegalStateException("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.l = false;
        this.onAttach();
        this.m = true;
    }

    public void runDetachLifecycle$ui_release() {
        if(!this.n) {
            a.throwIllegalStateException("node detached multiple times");
        }
        if(this.i == null) {
            a.throwIllegalStateException("detach invoked on a node without a coordinator");
        }
        if(!this.m) {
            a.throwIllegalStateException("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.m = false;
        this.onDetach();
    }

    public final void setAggregateChildKindSet$ui_release(int v) {
        this.e = v;
    }

    public void setAsDelegateTo$ui_release(v v0) {
        this.b = v0;
    }

    public final void setChild$ui_release(v v0) {
        this.g = v0;
    }

    public final void setInsertedNodeAwaitingAttachForInvalidation$ui_release(boolean z) {
        this.j = z;
    }

    public final void setKindSet$ui_release(int v) {
        this.d = v;
    }

    public final void setOwnerScope$ui_release(Q0 q00) {
        this.h = q00;
    }

    public final void setParent$ui_release(v v0) {
        this.f = v0;
    }

    public final void setUpdatedNodeAwaitingAttachForInvalidation$ui_release(boolean z) {
        this.k = z;
    }

    public final void sideEffect(U7.a a0) {
        ((AndroidComposeView)k.requireOwner(this)).registerOnEndApplyChangesListener(a0);
    }

    public void updateCoordinator$ui_release(NodeCoordinator nodeCoordinator0) {
        this.i = nodeCoordinator0;
    }
}

