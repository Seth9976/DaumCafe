package androidx.compose.ui.focus;

import U7.l;
import W.a;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.layout.r;
import androidx.compose.ui.layout.s;
import androidx.compose.ui.modifier.c;
import androidx.compose.ui.modifier.f;
import androidx.compose.ui.modifier.g;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.N0;
import androidx.compose.ui.node.O0;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.v;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class FocusTargetNode extends v implements F, g, N0, h {
    public static final int $stable = 8;
    public boolean o;
    public boolean p;
    public FocusStateImpl q;
    public int r;

    public FocusTargetNode() {
        super();
    }

    public static final boolean b(FocusTargetNode focusTargetNode0) {
        if(!focusTargetNode0.getNode().isAttached()) {
            a.throwIllegalStateException("visitSubtreeIf called on an unattached node");
        }
        e e0 = new e(new v[16], 0);
        v v0 = focusTargetNode0.getNode().getChild$ui_release();
        if(v0 == null) {
            k.access$addLayoutNodeChildren(e0, focusTargetNode0.getNode());
        }
        else {
            e0.add(v0);
        }
        while(e0.isNotEmpty()) {
            v v1 = (v)androidx.compose.ui.contentcapture.a.g(e0, 1);
            if((v1.getAggregateChildKindSet$ui_release() & 0x400) != 0) {
                v v2 = v1;
                while(v2 != null) {
                    if((v2.getKindSet$ui_release() & 0x400) != 0) {
                        v v3 = v2;
                        e e1 = null;
                        while(v3 != null) {
                            if(v3 instanceof FocusTargetNode) {
                                if(((FocusTargetNode)v3).q != null) {
                                    switch(H.$EnumSwitchMapping$0[((FocusTargetNode)v3).getFocusState().ordinal()]) {
                                        case 1: 
                                        case 2: 
                                        case 3: {
                                            return true;
                                        }
                                        case 4: {
                                            return false;
                                        }
                                        default: {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                }
                            }
                            else if((v3.getKindSet$ui_release() & 0x400) != 0 && v3 instanceof m) {
                                v v4 = ((m)v3).getDelegate$ui_release();
                                int v5 = 0;
                                while(v4 != null) {
                                    if((v4.getKindSet$ui_release() & 0x400) != 0) {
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
        return false;
    }

    public static final boolean c(FocusTargetNode focusTargetNode0) {
        if(!focusTargetNode0.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v0 = focusTargetNode0.getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(focusTargetNode0);
        while(layoutNode0 != null) {
            if((androidx.compose.ui.contentcapture.a.e(layoutNode0) & 0x400) != 0) {
                while(v0 != null) {
                    if((v0.getKindSet$ui_release() & 0x400) != 0) {
                        v v1 = v0;
                        e e0 = null;
                        while(v1 != null) {
                            if(v1 instanceof FocusTargetNode) {
                                if(((FocusTargetNode)v1).q != null) {
                                    switch(H.$EnumSwitchMapping$0[((FocusTargetNode)v1).getFocusState().ordinal()]) {
                                        case 3: {
                                            return true;
                                        }
                                        case 1: 
                                        case 2: 
                                        case 4: {
                                            return false;
                                        }
                                        default: {
                                            throw new NoWhenBranchMatchedException();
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
        return false;
    }

    public final void commitFocusState$ui_release() {
        FocusStateImpl focusStateImpl0 = I.requireTransactionManager(this).getUncommittedFocusState(this);
        if(focusStateImpl0 == null) {
            throw androidx.compose.ui.contentcapture.a.y("committing a node that was not updated in the current transaction");
        }
        this.q = focusStateImpl0;
    }

    public final void fetchCustomEnter-aToIllA$ui_release(int v, l l0) {
        if(!this.p) {
            this.p = true;
            try {
                FocusRequester focusRequester0 = (FocusRequester)this.fetchFocusProperties$ui_release().getEnter().invoke(androidx.compose.ui.focus.e.box-impl(v));
                if(focusRequester0 != FocusRequester.Companion.getDefault()) {
                    l0.invoke(focusRequester0);
                }
            }
            catch(Throwable throwable0) {
                this.p = false;
                throw throwable0;
            }
            this.p = false;
        }
    }

    public final void fetchCustomExit-aToIllA$ui_release(int v, l l0) {
        if(!this.o) {
            this.o = true;
            try {
                FocusRequester focusRequester0 = (FocusRequester)this.fetchFocusProperties$ui_release().getExit().invoke(androidx.compose.ui.focus.e.box-impl(v));
                if(focusRequester0 != FocusRequester.Companion.getDefault()) {
                    l0.invoke(focusRequester0);
                }
            }
            catch(Throwable throwable0) {
                this.o = false;
                throw throwable0;
            }
            this.o = false;
        }
    }

    public final FocusProperties fetchFocusProperties$ui_release() {
        FocusProperties focusProperties0 = new FocusPropertiesImpl();
        v v0 = this.getNode();
        if(!this.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v1 = this.getNode();
        LayoutNode layoutNode0 = k.requireLayoutNode(this);
    label_5:
        while(layoutNode0 != null) {
            if((androidx.compose.ui.contentcapture.a.e(layoutNode0) & 0xC00) != 0) {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0xC00) != 0) {
                        if(v1 != v0 && (v1.getKindSet$ui_release() & 0x400) != 0) {
                            break label_5;
                        }
                        if((v1.getKindSet$ui_release() & 0x800) != 0) {
                            v v2 = v1;
                            e e0 = null;
                            while(v2 != null) {
                                if(v2 instanceof u) {
                                    ((u)v2).applyFocusProperties(focusProperties0);
                                }
                                else if((v2.getKindSet$ui_release() & 0x800) != 0 && v2 instanceof m) {
                                    v v3 = ((m)v2).getDelegate$ui_release();
                                    int v4 = 0;
                                    while(v3 != null) {
                                        if((v3.getKindSet$ui_release() & 0x800) != 0) {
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
                                        goto label_35;
                                    }
                                    continue;
                                }
                            label_35:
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
        return focusProperties0;
    }

    public final r getBeyondBoundsLayoutParent() {
        return (r)this.getCurrent(s.getModifierLocalBeyondBoundsLayout());
    }

    @Override  // androidx.compose.ui.modifier.g
    public Object getCurrent(c c0) {
        return g.super.getCurrent(c0);
    }

    @Override  // androidx.compose.ui.focus.F
    public D getFocusState() {
        return this.getFocusState();
    }

    public FocusStateImpl getFocusState() {
        J j0 = I.access$getFocusTransactionManager(this);
        if(j0 != null) {
            FocusStateImpl focusStateImpl0 = j0.getUncommittedFocusState(this);
            if(focusStateImpl0 != null) {
                return focusStateImpl0;
            }
        }
        return this.q == null ? FocusStateImpl.Inactive : this.q;
    }

    @Override  // androidx.compose.ui.focus.F
    public static void getFocusState$annotations() {
    }

    public final int getPreviouslyFocusedChildHash() {
        return this.r;
    }

    @Override  // androidx.compose.ui.modifier.g
    public f getProvidedValues() {
        return g.super.getProvidedValues();
    }

    @Override  // androidx.compose.ui.v
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final void invalidateFocus$ui_release() {
        FocusProperties focusProperties0;
        if(this.q == null) {
            J j0 = I.requireTransactionManager(this);
            try {
                if(J.access$getOngoingTransaction$p(j0)) {
                    J.access$cancelTransaction(j0);
                }
                J.access$beginTransaction(j0);
                this.setFocusState((!FocusTargetNode.c(this) || !FocusTargetNode.b(this) ? FocusStateImpl.Inactive : FocusStateImpl.ActiveParent));
            }
            catch(Throwable throwable0) {
                J.access$commitTransaction(j0);
                throw throwable0;
            }
            J.access$commitTransaction(j0);
        }
        switch(H.$EnumSwitchMapping$0[this.getFocusState().ordinal()]) {
            case 1: 
            case 2: {
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                O0.observeReads(this, new U7.a(this) {
                    final Ref.ObjectRef $focusProperties;

                    {
                        this.$focusProperties = ref$ObjectRef0;
                        FocusTargetNode.this = focusTargetNode0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$focusProperties.element = FocusTargetNode.this.fetchFocusProperties$ui_release();
                    }
                });
                Object object0 = ref$ObjectRef0.element;
                if(object0 == null) {
                    A.throwUninitializedPropertyAccessException("focusProperties");
                    focusProperties0 = null;
                }
                else {
                    focusProperties0 = (FocusProperties)object0;
                }
                if(!focusProperties0.getCanFocus()) {
                    ((FocusOwnerImpl)((AndroidComposeView)k.requireOwner(this)).getFocusOwner()).clearFocus(true);
                }
            }
        }
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        switch(H.$EnumSwitchMapping$0[this.getFocusState().ordinal()]) {
            case 1: 
            case 2: {
                ((FocusOwnerImpl)((AndroidComposeView)k.requireOwner(this)).getFocusOwner()).clearFocus-I7lrPNg(true, true, false, androidx.compose.ui.focus.e.Companion.getExit-dhqQ-8s());
                I.invalidateFocusTarget(this);
                break;
            }
            case 3: {
                J j0 = I.requireTransactionManager(this);
                try {
                    if(J.access$getOngoingTransaction$p(j0)) {
                        J.access$cancelTransaction(j0);
                    }
                    J.access$beginTransaction(j0);
                    this.setFocusState(FocusStateImpl.Inactive);
                }
                catch(Throwable throwable0) {
                    J.access$commitTransaction(j0);
                    throw throwable0;
                }
                J.access$commitTransaction(j0);
            }
        }
        this.q = null;
    }

    @Override  // androidx.compose.ui.node.N0
    public void onObservedReadsChanged() {
        FocusStateImpl focusStateImpl0 = this.getFocusState();
        this.invalidateFocus$ui_release();
        if(focusStateImpl0 != this.getFocusState()) {
            androidx.compose.ui.focus.h.refreshFocusEventNodes(this);
        }
    }

    @Override  // androidx.compose.ui.modifier.g
    public void provide(c c0, Object object0) {
        g.super.provide(c0, object0);
    }

    public void setFocusState(FocusStateImpl focusStateImpl0) {
        I.requireTransactionManager(this).setUncommittedFocusState(this, focusStateImpl0);
    }

    public final void setPreviouslyFocusedChildHash(int v) {
        this.r = v;
    }
}

