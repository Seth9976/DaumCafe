package androidx.compose.ui.focus;

import T.f;
import T.g;
import T.h;
import U7.a;
import U7.l;
import U7.p;
import V.b;
import V.c;
import android.view.KeyEvent;
import androidx.collection.V;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class FocusOwnerImpl implements FocusOwner {
    public static final int $stable = 8;
    public final p a;
    public final l b;
    public final a c;
    public final a d;
    public final a e;
    public FocusTargetNode f;
    public final androidx.compose.ui.focus.l g;
    public final J h;
    public final w i;
    public V j;

    public FocusOwnerImpl(l l0, p p0, l l1, a a0, a a1, a a2) {
        super();
        this.a = p0;
        this.b = l1;
        this.c = a0;
        this.d = a1;
        this.e = a2;
        this.f = new FocusTargetNode();
        this.g = new androidx.compose.ui.focus.l(l0, new a() {
            {
                super(0, object0, FocusOwnerImpl.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                FocusOwnerImpl.access$invalidateOwnerFocusState(((FocusOwnerImpl)this.receiver));
            }
        });
        this.h = new J();
        this.i = t.focusProperties(w.Companion, androidx.compose.ui.focus.FocusOwnerImpl.modifier.1.INSTANCE).then(new r0() {
            public final FocusOwnerImpl c;

            {
                this.c = focusOwnerImpl0;
                super();
            }

            @Override  // androidx.compose.ui.node.r0
            public boolean all(l l0) {
                return super.all(l0);
            }

            @Override  // androidx.compose.ui.node.r0
            public boolean any(l l0) {
                return super.any(l0);
            }

            public FocusTargetNode create() {
                return this.c.getRootFocusNode$ui_release();
            }

            @Override  // androidx.compose.ui.node.r0
            public v create() {
                return this.create();
            }

            @Override  // androidx.compose.ui.node.r0
            public boolean equals(Object object0) {
                return object0 == this;
            }

            @Override  // androidx.compose.ui.node.r0
            public Object foldIn(Object object0, p p0) {
                return super.foldIn(object0, p0);
            }

            @Override  // androidx.compose.ui.node.r0
            public Object foldOut(Object object0, p p0) {
                return super.foldOut(object0, p0);
            }

            @Override  // androidx.compose.ui.node.r0
            public int hashCode() {
                return this.c.getRootFocusNode$ui_release().hashCode();
            }

            @Override  // androidx.compose.ui.node.r0
            public void inspectableProperties(N0 n00) {
                n00.setName("RootFocusTarget");
            }

            @Override  // androidx.compose.ui.node.r0
            public w then(w w0) {
                return super.then(w0);
            }

            public void update(FocusTargetNode focusTargetNode0) {
            }

            @Override  // androidx.compose.ui.node.r0
            public void update(v v0) {
                this.update(((FocusTargetNode)v0));
            }
        });

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusProperties;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/focus/FocusProperties;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.focus.FocusOwnerImpl.modifier.1 extends Lambda implements l {
            public static final androidx.compose.ui.focus.FocusOwnerImpl.modifier.1 INSTANCE;

            static {
                androidx.compose.ui.focus.FocusOwnerImpl.modifier.1.INSTANCE = new androidx.compose.ui.focus.FocusOwnerImpl.modifier.1();
            }

            public androidx.compose.ui.focus.FocusOwnerImpl.modifier.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((FocusProperties)object0));
                return L.INSTANCE;
            }

            public final void invoke(FocusProperties focusProperties0) {
                focusProperties0.setCanFocus(false);
            }
        }

    }

    public static final void access$invalidateOwnerFocusState(FocusOwnerImpl focusOwnerImpl0) {
        if(focusOwnerImpl0.f.getFocusState() == FocusStateImpl.Inactive) {
            focusOwnerImpl0.c.invoke();
        }
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public void clearFocus(boolean z) {
        this.clearFocus-I7lrPNg(z, true, true, e.Companion.getExit-dhqQ-8s());
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public boolean clearFocus-I7lrPNg(boolean z, boolean z1, boolean z2, int v) {
        boolean z3;
        J j0;
        try {
            j0 = this.getFocusTransactionManager();
            androidx.compose.ui.focus.FocusOwnerImpl.clearFocus.clearedFocusSuccessfully.1 focusOwnerImpl$clearFocus$clearedFocusSuccessfully$10 = androidx.compose.ui.focus.FocusOwnerImpl.clearFocus.clearedFocusSuccessfully.1.INSTANCE;
            if(J.access$getOngoingTransaction$p(j0)) {
                J.access$cancelTransaction(j0);
            }
            J.access$beginTransaction(j0);
            if(focusOwnerImpl$clearFocus$clearedFocusSuccessfully$10 != null) {
                J.access$getCancellationListener$p(j0).add(focusOwnerImpl$clearFocus$clearedFocusSuccessfully$10);
            }
            if(z) {
                z3 = FocusTransactionsKt.clearFocus(this.f, true, z1);
            }
            else {
                switch(q.$EnumSwitchMapping$0[FocusTransactionsKt.performCustomClearFocus-Mxy_nc0(this.f, v).ordinal()]) {
                    case 1: 
                    case 2: 
                    case 3: {
                        z3 = false;
                        break;
                    }
                    default: {
                        z3 = FocusTransactionsKt.clearFocus(this.f, false, z1);
                    }
                }
            }
        }
        catch(Throwable throwable0) {
            J.access$commitTransaction(j0);
            throw throwable0;
        }
        J.access$commitTransaction(j0);
        if(z3 && z2) {
            this.c.invoke();
        }
        return z3;

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.focus.FocusOwnerImpl.clearFocus.clearedFocusSuccessfully.1 extends Lambda implements a {
            public static final androidx.compose.ui.focus.FocusOwnerImpl.clearFocus.clearedFocusSuccessfully.1 INSTANCE;

            static {
                androidx.compose.ui.focus.FocusOwnerImpl.clearFocus.clearedFocusSuccessfully.1.INSTANCE = new androidx.compose.ui.focus.FocusOwnerImpl.clearFocus.clearedFocusSuccessfully.1();
            }

            public androidx.compose.ui.focus.FocusOwnerImpl.clearFocus.clearedFocusSuccessfully.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public boolean dispatchInterceptedSoftKeyboardEvent-ZmokQxo(KeyEvent keyEvent0) {
        j j0;
        v v1;
        if(this.g.hasPendingInvalidation()) {
            System.out.println("FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            return false;
        }
        FocusTargetNode focusTargetNode0 = M.findActiveFocusNode(this.f);
        if(focusTargetNode0 == null) {
            j0 = null;
        }
        else {
            if(!focusTargetNode0.getNode().isAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            v v0 = focusTargetNode0.getNode();
            LayoutNode layoutNode0 = k.requireLayoutNode(focusTargetNode0);
        alab1:
            while(true) {
                v1 = null;
                if(layoutNode0 == null) {
                    break;
                }
                if((androidx.compose.ui.contentcapture.a.e(layoutNode0) & 0x20000) != 0) {
                    while(v0 != null) {
                        if((v0.getKindSet$ui_release() & 0x20000) != 0) {
                            androidx.compose.runtime.collection.e e0 = null;
                            v1 = v0;
                            while(v1 != null) {
                                if(v1 instanceof T.k) {
                                    break alab1;
                                }
                                if((v1.getKindSet$ui_release() & 0x20000) != 0 && v1 instanceof m) {
                                    v v2 = ((m)v1).getDelegate$ui_release();
                                    int v3 = 0;
                                    while(v2 != null) {
                                        if((v2.getKindSet$ui_release() & 0x20000) != 0) {
                                            ++v3;
                                            if(v3 == 1) {
                                                v1 = v2;
                                            }
                                            else {
                                                if(e0 == null) {
                                                    e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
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
                                        v1 = k.access$pop(e0);
                                    }
                                }
                                else {
                                    v1 = k.access$pop(e0);
                                }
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
            j0 = (T.k)v1;
        }
        if(j0 != null) {
            if(!((v)j0).getNode().isAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            v v4 = ((v)j0).getNode().getParent$ui_release();
            LayoutNode layoutNode1 = k.requireLayoutNode(j0);
            List list0 = null;
            while(layoutNode1 != null) {
                if((androidx.compose.ui.contentcapture.a.e(layoutNode1) & 0x20000) != 0) {
                    while(v4 != null) {
                        if((v4.getKindSet$ui_release() & 0x20000) != 0) {
                            v v5 = v4;
                            androidx.compose.runtime.collection.e e1 = null;
                            while(v5 != null) {
                                if(v5 instanceof T.k) {
                                    if(list0 == null) {
                                        list0 = new ArrayList();
                                    }
                                    list0.add(v5);
                                }
                                else if((v5.getKindSet$ui_release() & 0x20000) != 0 && v5 instanceof m) {
                                    v v6 = ((m)v5).getDelegate$ui_release();
                                    int v7 = 0;
                                    while(v6 != null) {
                                        if((v6.getKindSet$ui_release() & 0x20000) != 0) {
                                            ++v7;
                                            if(v7 == 1) {
                                                v5 = v6;
                                            }
                                            else {
                                                if(e1 == null) {
                                                    e1 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                                }
                                                if(v5 != null) {
                                                    e1.add(v5);
                                                    v5 = null;
                                                }
                                                e1.add(v6);
                                            }
                                        }
                                        v6 = v6.getChild$ui_release();
                                    }
                                    if(v7 != 1) {
                                        goto label_87;
                                    }
                                    continue;
                                }
                            label_87:
                                v5 = k.access$pop(e1);
                            }
                        }
                        v4 = v4.getParent$ui_release();
                    }
                }
                layoutNode1 = layoutNode1.getParent$ui_release();
                if(layoutNode1 != null) {
                    y0 y01 = layoutNode1.getNodes$ui_release();
                    if(y01 != null) {
                        v4 = y01.getTail$ui_release();
                        continue;
                    }
                }
                v4 = null;
            }
            if(list0 != null) {
                int v8 = list0.size() - 1;
                if(v8 >= 0) {
                    while(true) {
                        if(((T.a)(((T.k)list0.get(v8)))).onPreInterceptKeyBeforeSoftKeyboard-ZmokQxo(keyEvent0)) {
                            return true;
                        }
                        if(v8 - 1 < 0) {
                            break;
                        }
                        --v8;
                    }
                }
            }
            v v9 = ((v)j0).getNode();
            androidx.compose.runtime.collection.e e2 = null;
            while(v9 != null) {
                if(v9 instanceof T.k) {
                    if(((T.a)(((T.k)v9))).onPreInterceptKeyBeforeSoftKeyboard-ZmokQxo(keyEvent0)) {
                        return true;
                    }
                }
                else if((v9.getKindSet$ui_release() & 0x20000) != 0 && v9 instanceof m) {
                    v v10 = ((m)v9).getDelegate$ui_release();
                    int v11 = 0;
                    while(v10 != null) {
                        if((v10.getKindSet$ui_release() & 0x20000) != 0) {
                            ++v11;
                            if(v11 == 1) {
                                v9 = v10;
                            }
                            else {
                                if(e2 == null) {
                                    e2 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                }
                                if(v9 != null) {
                                    e2.add(v9);
                                    v9 = null;
                                }
                                e2.add(v10);
                            }
                        }
                        v10 = v10.getChild$ui_release();
                    }
                    if(v11 != 1) {
                        goto label_131;
                    }
                    continue;
                }
            label_131:
                v9 = k.access$pop(e2);
            }
            v v12 = ((v)j0).getNode();
            androidx.compose.runtime.collection.e e3 = null;
            while(v12 != null) {
                if(v12 instanceof T.k) {
                    if(((T.a)(((T.k)v12))).onInterceptKeyBeforeSoftKeyboard-ZmokQxo(keyEvent0)) {
                        return true;
                    }
                }
                else if((v12.getKindSet$ui_release() & 0x20000) != 0 && v12 instanceof m) {
                    v v13 = ((m)v12).getDelegate$ui_release();
                    int v14 = 0;
                    while(v13 != null) {
                        if((v13.getKindSet$ui_release() & 0x20000) != 0) {
                            ++v14;
                            if(v14 == 1) {
                                v12 = v13;
                            }
                            else {
                                if(e3 == null) {
                                    e3 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                }
                                if(v12 != null) {
                                    e3.add(v12);
                                    v12 = null;
                                }
                                e3.add(v13);
                            }
                        }
                        v13 = v13.getChild$ui_release();
                    }
                    if(v14 != 1) {
                        goto label_157;
                    }
                    continue;
                }
            label_157:
                v12 = k.access$pop(e3);
            }
            if(list0 != null) {
                int v15 = list0.size();
                for(int v16 = 0; v16 < v15; ++v16) {
                    if(((T.a)(((T.k)list0.get(v16)))).onInterceptKeyBeforeSoftKeyboard-ZmokQxo(keyEvent0)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public boolean dispatchKeyEvent-YhN2O0w(KeyEvent keyEvent0, a a0) {
        v v12;
        v v8;
        v v6;
        if(this.g.hasPendingInvalidation()) {
            System.out.println("FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
            return false;
        }
        long v = g.getKey-ZmokQxo(keyEvent0);
        int v1 = g.getType-ZmokQxo(keyEvent0);
        T.e e0 = f.Companion;
        if(f.equals-impl0(v1, e0.getKeyDown-CS__XNY())) {
            V v2 = this.j;
            if(v2 == null) {
                v2 = new V(3);
                this.j = v2;
            }
            v2.plusAssign(v);
        }
        else if(f.equals-impl0(v1, e0.getKeyUp-CS__XNY())) {
            if(this.j == null || !this.j.contains(v)) {
                return false;
            }
            V v3 = this.j;
            if(v3 != null) {
                v3.remove(v);
            }
        }
        FocusTargetNode focusTargetNode0 = M.findActiveFocusNode(this.f);
        if(focusTargetNode0 == null) {
        label_37:
            if(focusTargetNode0 != null) {
                if(!focusTargetNode0.getNode().isAttached()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                v v7 = focusTargetNode0.getNode();
                LayoutNode layoutNode0 = k.requireLayoutNode(focusTargetNode0);
            alab1:
                while(true) {
                    v8 = null;
                    if(layoutNode0 == null) {
                        break;
                    }
                    if((androidx.compose.ui.contentcapture.a.e(layoutNode0) & 0x2000) != 0) {
                        while(v7 != null) {
                            if((v7.getKindSet$ui_release() & 0x2000) != 0) {
                                androidx.compose.runtime.collection.e e1 = null;
                                v8 = v7;
                                while(v8 != null) {
                                    if(v8 instanceof h) {
                                        break alab1;
                                    }
                                    if((v8.getKindSet$ui_release() & 0x2000) != 0 && v8 instanceof m) {
                                        v v9 = ((m)v8).getDelegate$ui_release();
                                        int v10 = 0;
                                        while(v9 != null) {
                                            if((v9.getKindSet$ui_release() & 0x2000) != 0) {
                                                ++v10;
                                                if(v10 == 1) {
                                                    v8 = v9;
                                                }
                                                else {
                                                    if(e1 == null) {
                                                        e1 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                                    }
                                                    if(v8 != null) {
                                                        e1.add(v8);
                                                        v8 = null;
                                                    }
                                                    e1.add(v9);
                                                }
                                            }
                                            v9 = v9.getChild$ui_release();
                                        }
                                        if(v10 != 1) {
                                            v8 = k.access$pop(e1);
                                        }
                                    }
                                    else {
                                        v8 = k.access$pop(e1);
                                    }
                                }
                            }
                            v7 = v7.getParent$ui_release();
                        }
                    }
                    layoutNode0 = layoutNode0.getParent$ui_release();
                    if(layoutNode0 != null) {
                        y0 y00 = layoutNode0.getNodes$ui_release();
                        if(y00 != null) {
                            v7 = y00.getTail$ui_release();
                            continue;
                        }
                    }
                    v7 = null;
                }
                if(((h)v8) != null) {
                    v6 = ((v)(((h)v8))).getNode();
                    goto label_130;
                }
            }
            FocusTargetNode focusTargetNode1 = this.f;
            if(!focusTargetNode1.getNode().isAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            v v11 = focusTargetNode1.getNode().getParent$ui_release();
            LayoutNode layoutNode1 = k.requireLayoutNode(focusTargetNode1);
        alab2:
            while(true) {
                v12 = null;
                if(layoutNode1 == null) {
                    break;
                }
                if((androidx.compose.ui.contentcapture.a.e(layoutNode1) & 0x2000) != 0) {
                    while(v11 != null) {
                        if((v11.getKindSet$ui_release() & 0x2000) != 0) {
                            androidx.compose.runtime.collection.e e2 = null;
                            v12 = v11;
                            while(v12 != null) {
                                if(v12 instanceof h) {
                                    break alab2;
                                }
                                if((v12.getKindSet$ui_release() & 0x2000) != 0 && v12 instanceof m) {
                                    v v13 = ((m)v12).getDelegate$ui_release();
                                    int v14 = 0;
                                    while(v13 != null) {
                                        if((v13.getKindSet$ui_release() & 0x2000) != 0) {
                                            ++v14;
                                            if(v14 == 1) {
                                                v12 = v13;
                                            }
                                            else {
                                                if(e2 == null) {
                                                    e2 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                                }
                                                if(v12 != null) {
                                                    e2.add(v12);
                                                    v12 = null;
                                                }
                                                e2.add(v13);
                                            }
                                        }
                                        v13 = v13.getChild$ui_release();
                                    }
                                    if(v14 != 1) {
                                        v12 = k.access$pop(e2);
                                    }
                                }
                                else {
                                    v12 = k.access$pop(e2);
                                }
                            }
                        }
                        v11 = v11.getParent$ui_release();
                    }
                }
                layoutNode1 = layoutNode1.getParent$ui_release();
                if(layoutNode1 != null) {
                    y0 y01 = layoutNode1.getNodes$ui_release();
                    if(y01 != null) {
                        v11 = y01.getTail$ui_release();
                        continue;
                    }
                }
                v11 = null;
            }
            v6 = ((h)v12) == null ? null : ((v)(((h)v12))).getNode();
        }
        else {
            if(!focusTargetNode0.getNode().isAttached()) {
                W.a.throwIllegalStateException("visitLocalDescendants called on an unattached node");
            }
            v v4 = focusTargetNode0.getNode();
            if((v4.getAggregateChildKindSet$ui_release() & 0x2400) == 0) {
                v6 = null;
            }
            else {
                v v5 = v4.getChild$ui_release();
                v6 = null;
                while(v5 != null) {
                    if((v5.getKindSet$ui_release() & 0x2400) != 0) {
                        if((0x400 & v5.getKindSet$ui_release()) != 0) {
                            break;
                        }
                        v6 = v5;
                    }
                    v5 = v5.getChild$ui_release();
                }
            }
            if(v6 == null) {
                goto label_37;
            }
        }
    label_130:
        if(v6 != null) {
            if(!v6.getNode().isAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            v v15 = v6.getNode().getParent$ui_release();
            LayoutNode layoutNode2 = k.requireLayoutNode(v6);
            List list0 = null;
            while(layoutNode2 != null) {
                if((androidx.compose.ui.contentcapture.a.e(layoutNode2) & 0x2000) != 0) {
                    while(v15 != null) {
                        if((v15.getKindSet$ui_release() & 0x2000) != 0) {
                            v v16 = v15;
                            androidx.compose.runtime.collection.e e3 = null;
                            while(v16 != null) {
                                if(v16 instanceof h) {
                                    if(list0 == null) {
                                        list0 = new ArrayList();
                                    }
                                    list0.add(v16);
                                }
                                else if((v16.getKindSet$ui_release() & 0x2000) != 0 && v16 instanceof m) {
                                    v v17 = ((m)v16).getDelegate$ui_release();
                                    int v18 = 0;
                                    while(v17 != null) {
                                        if((v17.getKindSet$ui_release() & 0x2000) != 0) {
                                            ++v18;
                                            if(v18 == 1) {
                                                v16 = v17;
                                            }
                                            else {
                                                if(e3 == null) {
                                                    e3 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                                }
                                                if(v16 != null) {
                                                    e3.add(v16);
                                                    v16 = null;
                                                }
                                                e3.add(v17);
                                            }
                                        }
                                        v17 = v17.getChild$ui_release();
                                    }
                                    if(v18 != 1) {
                                        goto label_165;
                                    }
                                    continue;
                                }
                            label_165:
                                v16 = k.access$pop(e3);
                            }
                        }
                        v15 = v15.getParent$ui_release();
                    }
                }
                layoutNode2 = layoutNode2.getParent$ui_release();
                if(layoutNode2 != null) {
                    y0 y02 = layoutNode2.getNodes$ui_release();
                    if(y02 != null) {
                        v15 = y02.getTail$ui_release();
                        continue;
                    }
                }
                v15 = null;
            }
            if(list0 != null) {
                int v19 = list0.size() - 1;
                if(v19 >= 0) {
                    while(true) {
                        if(((h)list0.get(v19)).onPreKeyEvent-ZmokQxo(keyEvent0)) {
                            return true;
                        }
                        if(v19 - 1 < 0) {
                            break;
                        }
                        --v19;
                    }
                }
            }
            v v20 = v6.getNode();
            androidx.compose.runtime.collection.e e4 = null;
            while(v20 != null) {
                if(v20 instanceof h) {
                    if(((h)v20).onPreKeyEvent-ZmokQxo(keyEvent0)) {
                        return true;
                    }
                }
                else if((v20.getKindSet$ui_release() & 0x2000) != 0 && v20 instanceof m) {
                    v v21 = ((m)v20).getDelegate$ui_release();
                    int v22 = 0;
                    while(v21 != null) {
                        if((v21.getKindSet$ui_release() & 0x2000) != 0) {
                            ++v22;
                            if(v22 == 1) {
                                v20 = v21;
                            }
                            else {
                                if(e4 == null) {
                                    e4 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                }
                                if(v20 != null) {
                                    e4.add(v20);
                                    v20 = null;
                                }
                                e4.add(v21);
                            }
                        }
                        v21 = v21.getChild$ui_release();
                    }
                    if(v22 != 1) {
                        goto label_209;
                    }
                    continue;
                }
            label_209:
                v20 = k.access$pop(e4);
            }
            if(((Boolean)a0.invoke()).booleanValue()) {
                return true;
            }
            v v23 = v6.getNode();
            androidx.compose.runtime.collection.e e5 = null;
            while(v23 != null) {
                if(v23 instanceof h) {
                    if(((h)v23).onKeyEvent-ZmokQxo(keyEvent0)) {
                        return true;
                    }
                }
                else if((v23.getKindSet$ui_release() & 0x2000) != 0 && v23 instanceof m) {
                    v v24 = ((m)v23).getDelegate$ui_release();
                    int v25 = 0;
                    while(v24 != null) {
                        if((v24.getKindSet$ui_release() & 0x2000) != 0) {
                            ++v25;
                            if(v25 == 1) {
                                v23 = v24;
                            }
                            else {
                                if(e5 == null) {
                                    e5 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                }
                                if(v23 != null) {
                                    e5.add(v23);
                                    v23 = null;
                                }
                                e5.add(v24);
                            }
                        }
                        v24 = v24.getChild$ui_release();
                    }
                    if(v25 != 1) {
                        goto label_237;
                    }
                    continue;
                }
            label_237:
                v23 = k.access$pop(e5);
            }
            if(list0 != null) {
                int v26 = list0.size();
                for(int v27 = 0; v27 < v26; ++v27) {
                    if(((h)list0.get(v27)).onKeyEvent-ZmokQxo(keyEvent0)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public boolean dispatchRotaryEvent(c c0) {
        j j0;
        v v1;
        if(this.g.hasPendingInvalidation()) {
            throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.");
        }
        FocusTargetNode focusTargetNode0 = M.findActiveFocusNode(this.f);
        if(focusTargetNode0 == null) {
            j0 = null;
        }
        else {
            if(!focusTargetNode0.getNode().isAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            v v0 = focusTargetNode0.getNode();
            LayoutNode layoutNode0 = k.requireLayoutNode(focusTargetNode0);
        alab1:
            while(true) {
                v1 = null;
                if(layoutNode0 == null) {
                    break;
                }
                if((androidx.compose.ui.contentcapture.a.e(layoutNode0) & 0x4000) != 0) {
                    while(v0 != null) {
                        if((v0.getKindSet$ui_release() & 0x4000) != 0) {
                            androidx.compose.runtime.collection.e e0 = null;
                            v1 = v0;
                            while(v1 != null) {
                                if(v1 instanceof V.a) {
                                    break alab1;
                                }
                                if((v1.getKindSet$ui_release() & 0x4000) != 0 && v1 instanceof m) {
                                    v v2 = ((m)v1).getDelegate$ui_release();
                                    int v3 = 0;
                                    while(v2 != null) {
                                        if((v2.getKindSet$ui_release() & 0x4000) != 0) {
                                            ++v3;
                                            if(v3 == 1) {
                                                v1 = v2;
                                            }
                                            else {
                                                if(e0 == null) {
                                                    e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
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
                                        v1 = k.access$pop(e0);
                                    }
                                }
                                else {
                                    v1 = k.access$pop(e0);
                                }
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
            j0 = (V.a)v1;
        }
        if(j0 != null) {
            if(!((v)j0).getNode().isAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            v v4 = ((v)j0).getNode().getParent$ui_release();
            LayoutNode layoutNode1 = k.requireLayoutNode(j0);
            List list0 = null;
            while(layoutNode1 != null) {
                if((androidx.compose.ui.contentcapture.a.e(layoutNode1) & 0x4000) != 0) {
                    while(v4 != null) {
                        if((v4.getKindSet$ui_release() & 0x4000) != 0) {
                            v v5 = v4;
                            androidx.compose.runtime.collection.e e1 = null;
                            while(v5 != null) {
                                if(v5 instanceof V.a) {
                                    if(list0 == null) {
                                        list0 = new ArrayList();
                                    }
                                    list0.add(v5);
                                }
                                else if((v5.getKindSet$ui_release() & 0x4000) != 0 && v5 instanceof m) {
                                    v v6 = ((m)v5).getDelegate$ui_release();
                                    int v7 = 0;
                                    while(v6 != null) {
                                        if((v6.getKindSet$ui_release() & 0x4000) != 0) {
                                            ++v7;
                                            if(v7 == 1) {
                                                v5 = v6;
                                            }
                                            else {
                                                if(e1 == null) {
                                                    e1 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                                }
                                                if(v5 != null) {
                                                    e1.add(v5);
                                                    v5 = null;
                                                }
                                                e1.add(v6);
                                            }
                                        }
                                        v6 = v6.getChild$ui_release();
                                    }
                                    if(v7 != 1) {
                                        goto label_85;
                                    }
                                    continue;
                                }
                            label_85:
                                v5 = k.access$pop(e1);
                            }
                        }
                        v4 = v4.getParent$ui_release();
                    }
                }
                layoutNode1 = layoutNode1.getParent$ui_release();
                if(layoutNode1 != null) {
                    y0 y01 = layoutNode1.getNodes$ui_release();
                    if(y01 != null) {
                        v4 = y01.getTail$ui_release();
                        continue;
                    }
                }
                v4 = null;
            }
            if(list0 != null) {
                int v8 = list0.size() - 1;
                if(v8 >= 0) {
                    while(true) {
                        if(((b)(((V.a)list0.get(v8)))).onPreRotaryScrollEvent(c0)) {
                            return true;
                        }
                        if(v8 - 1 < 0) {
                            break;
                        }
                        --v8;
                    }
                }
            }
            v v9 = ((v)j0).getNode();
            androidx.compose.runtime.collection.e e2 = null;
            while(v9 != null) {
                if(v9 instanceof V.a) {
                    if(((b)(((V.a)v9))).onPreRotaryScrollEvent(c0)) {
                        return true;
                    }
                }
                else if((v9.getKindSet$ui_release() & 0x4000) != 0 && v9 instanceof m) {
                    v v10 = ((m)v9).getDelegate$ui_release();
                    int v11 = 0;
                    while(v10 != null) {
                        if((v10.getKindSet$ui_release() & 0x4000) != 0) {
                            ++v11;
                            if(v11 == 1) {
                                v9 = v10;
                            }
                            else {
                                if(e2 == null) {
                                    e2 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                }
                                if(v9 != null) {
                                    e2.add(v9);
                                    v9 = null;
                                }
                                e2.add(v10);
                            }
                        }
                        v10 = v10.getChild$ui_release();
                    }
                    if(v11 != 1) {
                        goto label_129;
                    }
                    continue;
                }
            label_129:
                v9 = k.access$pop(e2);
            }
            v v12 = ((v)j0).getNode();
            androidx.compose.runtime.collection.e e3 = null;
            while(v12 != null) {
                if(v12 instanceof V.a) {
                    if(((b)(((V.a)v12))).onRotaryScrollEvent(c0)) {
                        return true;
                    }
                }
                else if((v12.getKindSet$ui_release() & 0x4000) != 0 && v12 instanceof m) {
                    v v13 = ((m)v12).getDelegate$ui_release();
                    int v14 = 0;
                    while(v13 != null) {
                        if((v13.getKindSet$ui_release() & 0x4000) != 0) {
                            ++v14;
                            if(v14 == 1) {
                                v12 = v13;
                            }
                            else {
                                if(e3 == null) {
                                    e3 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                }
                                if(v12 != null) {
                                    e3.add(v12);
                                    v12 = null;
                                }
                                e3.add(v13);
                            }
                        }
                        v13 = v13.getChild$ui_release();
                    }
                    if(v14 != 1) {
                        goto label_155;
                    }
                    continue;
                }
            label_155:
                v12 = k.access$pop(e3);
            }
            if(list0 != null) {
                int v15 = list0.size();
                for(int v16 = 0; v16 < v15; ++v16) {
                    if(((b)(((V.a)list0.get(v16)))).onRotaryScrollEvent(c0)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public Boolean focusSearch-ULY8qGw(int v, O.l l0, l l1) {
        FocusTargetNode focusTargetNode0 = M.findActiveFocusNode(this.f);
        a a0 = this.e;
        if(focusTargetNode0 != null) {
            FocusRequester focusRequester0 = M.customFocusSearch--OM-vw8(focusTargetNode0, v, ((LayoutDirection)a0.invoke()));
            z z0 = FocusRequester.Companion;
            if(A.areEqual(focusRequester0, z0.getCancel())) {
                return null;
            }
            return A.areEqual(focusRequester0, z0.getDefault()) ? M.focusSearch-0X8WOeE(this.f, v, ((LayoutDirection)a0.invoke()), l0, new l(this, l1) {
                final l $onFound;
                final FocusTargetNode $source;

                {
                    this.$source = focusTargetNode0;
                    FocusOwnerImpl.this = focusOwnerImpl0;
                    this.$onFound = l0;
                    super(1);
                }

                public final Boolean invoke(FocusTargetNode focusTargetNode0) {
                    if(A.areEqual(focusTargetNode0, this.$source)) {
                        return false;
                    }
                    if(A.areEqual(focusTargetNode0, FocusOwnerImpl.this.getRootFocusNode$ui_release())) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    return Boolean.valueOf(((Boolean)this.$onFound.invoke(focusTargetNode0)).booleanValue());
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((FocusTargetNode)object0));
                }
            }) : Boolean.valueOf(focusRequester0.findFocusTargetNode$ui_release(l1));
        }
        return M.focusSearch-0X8WOeE(this.f, v, ((LayoutDirection)a0.invoke()), l0, new l(this, l1) {
            final l $onFound;
            final FocusTargetNode $source;

            {
                this.$source = focusTargetNode0;
                FocusOwnerImpl.this = focusOwnerImpl0;
                this.$onFound = l0;
                super(1);
            }

            public final Boolean invoke(FocusTargetNode focusTargetNode0) {
                if(A.areEqual(focusTargetNode0, this.$source)) {
                    return false;
                }
                if(A.areEqual(focusTargetNode0, FocusOwnerImpl.this.getRootFocusNode$ui_release())) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                return Boolean.valueOf(((Boolean)this.$onFound.invoke(focusTargetNode0)).booleanValue());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((FocusTargetNode)object0));
            }
        });
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public O.l getFocusRect() {
        FocusTargetNode focusTargetNode0 = M.findActiveFocusNode(this.f);
        return focusTargetNode0 == null ? null : M.focusRect(focusTargetNode0);
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public J getFocusTransactionManager() {
        return this.h;
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public w getModifier() {
        return this.i;
    }

    public final FocusTargetNode getRootFocusNode$ui_release() {
        return this.f;
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public D getRootState() {
        return this.f.getFocusState();
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public boolean moveFocus-3ESFkO8(int v) {
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        ref$ObjectRef0.element = Boolean.FALSE;
        Boolean boolean0 = this.focusSearch-ULY8qGw(v, ((O.l)this.d.invoke()), new l(v) {
            final int $focusDirection;
            final Ref.ObjectRef $requestFocusSuccess;

            {
                this.$requestFocusSuccess = ref$ObjectRef0;
                this.$focusDirection = v;
                super(1);
            }

            public final Boolean invoke(FocusTargetNode focusTargetNode0) {
                this.$requestFocusSuccess.element = FocusTransactionsKt.requestFocus-Mxy_nc0(focusTargetNode0, this.$focusDirection);
                Boolean boolean0 = (Boolean)this.$requestFocusSuccess.element;
                return boolean0 == null ? false : Boolean.valueOf(boolean0.booleanValue());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((FocusTargetNode)object0));
            }
        });
        if(boolean0 != null && ref$ObjectRef0.element != null) {
            if(A.areEqual(boolean0, Boolean.TRUE) && A.areEqual(ref$ObjectRef0.element, Boolean.TRUE)) {
                return true;
            }
            if(r.is1dFocusSearch-3ESFkO8(v)) {
                return this.clearFocus-I7lrPNg(false, true, false, v) && this.takeFocus-aToIllA(v, null);
            }
            e e0 = e.box-impl(v);
            return ((Boolean)this.b.invoke(e0)).booleanValue();
        }
        return false;
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public void releaseFocus() {
        J j0 = this.getFocusTransactionManager();
        if(J.access$getOngoingTransaction$p(j0)) {
            FocusTransactionsKt.clearFocus(this.f, true, true);
            return;
        }
        try {
            J.access$beginTransaction(j0);
            FocusTransactionsKt.clearFocus(this.f, true, true);
        }
        catch(Throwable throwable0) {
            J.access$commitTransaction(j0);
            throw throwable0;
        }
        J.access$commitTransaction(j0);
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public boolean requestFocusForOwner-7o62pno(e e0, O.l l0) {
        return ((Boolean)this.a.invoke(e0, l0)).booleanValue();
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public void scheduleInvalidation(FocusTargetNode focusTargetNode0) {
        this.g.scheduleInvalidation(focusTargetNode0);
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public void scheduleInvalidation(androidx.compose.ui.focus.f f0) {
        this.g.scheduleInvalidation(f0);
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public void scheduleInvalidation(u u0) {
        this.g.scheduleInvalidation(u0);
    }

    public final void setRootFocusNode$ui_release(FocusTargetNode focusTargetNode0) {
        this.f = focusTargetNode0;
    }

    @Override  // androidx.compose.ui.focus.FocusOwner
    public boolean takeFocus-aToIllA(int v, O.l l0) {
        Boolean boolean0 = this.focusSearch-ULY8qGw(v, l0, new l() {
            final int $focusDirection;

            {
                this.$focusDirection = v;
                super(1);
            }

            public final Boolean invoke(FocusTargetNode focusTargetNode0) {
                Boolean boolean0 = FocusTransactionsKt.requestFocus-Mxy_nc0(focusTargetNode0, this.$focusDirection);
                return boolean0 == null ? false : Boolean.valueOf(boolean0.booleanValue());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((FocusTargetNode)object0));
            }
        });
        return boolean0 == null ? false : boolean0.booleanValue();
    }
}

