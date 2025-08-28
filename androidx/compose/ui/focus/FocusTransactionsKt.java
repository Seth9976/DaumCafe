package androidx.compose.ui.focus;

import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.O0;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.v;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public abstract class FocusTransactionsKt {
    public static final void a(FocusTargetNode focusTargetNode0) {
        O0.observeReads(focusTargetNode0, new FocusTransactionsKt.grantFocus.1(focusTargetNode0));
        switch(K.$EnumSwitchMapping$1[focusTargetNode0.getFocusState().ordinal()]) {
            case 3: 
            case 4: {
                focusTargetNode0.setFocusState(FocusStateImpl.Active);
            }
        }
    }

    public static final CustomDestinationResult b(FocusTargetNode focusTargetNode0, int v) {
        CustomDestinationResult customDestinationResult0;
        if(!focusTargetNode0.p) {
            focusTargetNode0.p = true;
            try {
                FocusRequester focusRequester0 = (FocusRequester)focusTargetNode0.fetchFocusProperties$ui_release().getEnter().invoke(e.box-impl(v));
                z z0 = FocusRequester.Companion;
                if(focusRequester0 != z0.getDefault()) {
                    if(focusRequester0 != z0.getCancel()) {
                        customDestinationResult0 = focusRequester0.focus$ui_release() ? CustomDestinationResult.Redirected : CustomDestinationResult.RedirectCancelled;
                        focusTargetNode0.p = false;
                        return customDestinationResult0;
                    }
                    focusTargetNode0.p = false;
                    return CustomDestinationResult.Cancelled;
                }
                focusTargetNode0.p = false;
                return CustomDestinationResult.None;
            }
            catch(Throwable throwable0) {
                focusTargetNode0.p = false;
                throw throwable0;
            }
            focusTargetNode0.p = false;
            return customDestinationResult0;
        }
        return CustomDestinationResult.None;
    }

    public static final boolean c(FocusTargetNode focusTargetNode0, FocusTargetNode focusTargetNode1) {
        v v4;
        if(!focusTargetNode1.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v0 = focusTargetNode1.getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(focusTargetNode1);
    alab1:
        while(true) {
            Object object0 = null;
            if(layoutNode0 == null) {
                break;
            }
            if((a.e(layoutNode0) & 0x400) != 0) {
                while(v0 != null) {
                    if((v0.getKindSet$ui_release() & 0x400) != 0) {
                        object0 = v0;
                        androidx.compose.runtime.collection.e e0 = null;
                        while(object0 != null) {
                            if(object0 instanceof FocusTargetNode) {
                                break alab1;
                            }
                            if((((v)object0).getKindSet$ui_release() & 0x400) != 0 && object0 instanceof m) {
                                v v1 = ((m)object0).getDelegate$ui_release();
                                int v2 = 0;
                                while(v1 != null) {
                                    if((v1.getKindSet$ui_release() & 0x400) != 0) {
                                        ++v2;
                                        if(v2 == 1) {
                                            object0 = v1;
                                        }
                                        else {
                                            if(e0 == null) {
                                                e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                            }
                                            if(object0 != null) {
                                                e0.add(object0);
                                                object0 = null;
                                            }
                                            e0.add(v1);
                                        }
                                    }
                                    v1 = v1.getChild$ui_release();
                                }
                                if(v2 != 1) {
                                    object0 = k.access$pop(e0);
                                }
                            }
                            else {
                                object0 = k.access$pop(e0);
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
        if(A.areEqual(object0, focusTargetNode0)) {
            switch(K.$EnumSwitchMapping$1[focusTargetNode0.getFocusState().ordinal()]) {
                case 1: {
                    FocusTransactionsKt.a(focusTargetNode1);
                    focusTargetNode0.setFocusState(FocusStateImpl.ActiveParent);
                    return true;
                }
                case 2: {
                    return false;
                }
                case 3: {
                    if(M.getActiveChild(focusTargetNode0) == null) {
                        throw new IllegalArgumentException("ActiveParent with no focused child");
                    }
                    FocusTargetNode focusTargetNode2 = M.getActiveChild(focusTargetNode0);
                    if(!(focusTargetNode2 == null ? true : FocusTransactionsKt.clearFocus(focusTargetNode2, false, true))) {
                        return false;
                    }
                    FocusTransactionsKt.a(focusTargetNode1);
                    return true;
                }
                case 4: {
                    if(!focusTargetNode0.getNode().isAttached()) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    v v3 = focusTargetNode0.getNode().getParent$ui_release();
                    LayoutNode layoutNode1 = k.requireLayoutNode(focusTargetNode0);
                alab2:
                    while(true) {
                        v4 = null;
                        if(layoutNode1 == null) {
                            break;
                        }
                        if((a.e(layoutNode1) & 0x400) != 0) {
                            while(v3 != null) {
                                if((v3.getKindSet$ui_release() & 0x400) != 0) {
                                    v4 = v3;
                                    androidx.compose.runtime.collection.e e1 = null;
                                    while(v4 != null) {
                                        if(v4 instanceof FocusTargetNode) {
                                            break alab2;
                                        }
                                        if((v4.getKindSet$ui_release() & 0x400) != 0 && v4 instanceof m) {
                                            v v5 = ((m)v4).getDelegate$ui_release();
                                            int v6 = 0;
                                            while(v5 != null) {
                                                if((v5.getKindSet$ui_release() & 0x400) != 0) {
                                                    ++v6;
                                                    if(v6 == 1) {
                                                        v4 = v5;
                                                    }
                                                    else {
                                                        if(e1 == null) {
                                                            e1 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                                        }
                                                        if(v4 != null) {
                                                            e1.add(v4);
                                                            v4 = null;
                                                        }
                                                        e1.add(v5);
                                                    }
                                                }
                                                v5 = v5.getChild$ui_release();
                                            }
                                            if(v6 != 1) {
                                                v4 = k.access$pop(e1);
                                            }
                                        }
                                        else {
                                            v4 = k.access$pop(e1);
                                        }
                                    }
                                }
                                v3 = v3.getParent$ui_release();
                            }
                        }
                        layoutNode1 = layoutNode1.getParent$ui_release();
                        if(layoutNode1 != null) {
                            y0 y01 = layoutNode1.getNodes$ui_release();
                            if(y01 != null) {
                                v3 = y01.getTail$ui_release();
                                continue;
                            }
                        }
                        v3 = null;
                    }
                    if(((FocusTargetNode)v4) == null && ((FocusOwnerImpl)((AndroidComposeView)k.requireOwner(focusTargetNode0)).getFocusOwner()).requestFocusForOwner-7o62pno(null, null)) {
                        FocusTransactionsKt.a(focusTargetNode1);
                        focusTargetNode0.setFocusState(FocusStateImpl.ActiveParent);
                        return true;
                    }
                    if(((FocusTargetNode)v4) != null && FocusTransactionsKt.c(((FocusTargetNode)v4), focusTargetNode0)) {
                        boolean z = FocusTransactionsKt.c(focusTargetNode0, focusTargetNode1);
                        if(focusTargetNode0.getFocusState() != FocusStateImpl.ActiveParent) {
                            throw new IllegalStateException("Deactivated node is focused");
                        }
                        if(z) {
                            h.refreshFocusEventNodes(((FocusTargetNode)v4));
                            return true;
                        }
                    }
                    return false;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        throw new IllegalStateException("Non child node cannot request focus.");
    }

    public static final boolean captureFocus(FocusTargetNode focusTargetNode0) {
        boolean z;
        J j0 = I.requireTransactionManager(focusTargetNode0);
        try {
            if(J.access$getOngoingTransaction$p(j0)) {
                J.access$cancelTransaction(j0);
            }
            J.access$beginTransaction(j0);
            z = true;
            switch(K.$EnumSwitchMapping$1[focusTargetNode0.getFocusState().ordinal()]) {
                case 1: {
                    focusTargetNode0.setFocusState(FocusStateImpl.Captured);
                    h.refreshFocusEventNodes(focusTargetNode0);
                    goto label_15;
                }
                case 2: {
                    goto label_15;
                }
                case 3: 
                case 4: {
                    z = false;
                    goto label_15;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        catch(Throwable throwable0) {
        }
        J.access$commitTransaction(j0);
        throw throwable0;
    label_15:
        J.access$commitTransaction(j0);
        return z;
    }

    public static final boolean clearFocus(FocusTargetNode focusTargetNode0, boolean z, boolean z1) {
        switch(K.$EnumSwitchMapping$1[focusTargetNode0.getFocusState().ordinal()]) {
            case 1: {
                focusTargetNode0.setFocusState(FocusStateImpl.Inactive);
                if(!z1) {
                    return true;
                }
                h.refreshFocusEventNodes(focusTargetNode0);
                return true;
            }
            case 2: {
                if(z) {
                    focusTargetNode0.setFocusState(FocusStateImpl.Inactive);
                    if(z1) {
                        h.refreshFocusEventNodes(focusTargetNode0);
                        return true;
                    }
                }
                return z;
            }
            case 3: {
                FocusTargetNode focusTargetNode1 = M.getActiveChild(focusTargetNode0);
                if((focusTargetNode1 == null ? true : FocusTransactionsKt.clearFocus(focusTargetNode1, z, z1))) {
                    focusTargetNode0.setFocusState(FocusStateImpl.Inactive);
                    if(z1) {
                        h.refreshFocusEventNodes(focusTargetNode0);
                        return true;
                    }
                    return true;
                }
                return false;
            }
            case 4: {
                return true;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static boolean clearFocus$default(FocusTargetNode focusTargetNode0, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        return FocusTransactionsKt.clearFocus(focusTargetNode0, z, z1);
    }

    public static final boolean freeFocus(FocusTargetNode focusTargetNode0) {
        boolean z;
        J j0 = I.requireTransactionManager(focusTargetNode0);
        try {
            if(J.access$getOngoingTransaction$p(j0)) {
                J.access$cancelTransaction(j0);
            }
            J.access$beginTransaction(j0);
            z = true;
            switch(K.$EnumSwitchMapping$1[focusTargetNode0.getFocusState().ordinal()]) {
                case 1: {
                    goto label_15;
                }
                case 2: {
                    focusTargetNode0.setFocusState(FocusStateImpl.Active);
                    h.refreshFocusEventNodes(focusTargetNode0);
                    goto label_15;
                }
                case 3: 
                case 4: {
                    z = false;
                    goto label_15;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        catch(Throwable throwable0) {
        }
        J.access$commitTransaction(j0);
        throw throwable0;
    label_15:
        J.access$commitTransaction(j0);
        return z;
    }

    public static final CustomDestinationResult performCustomClearFocus-Mxy_nc0(FocusTargetNode focusTargetNode0, int v) {
        switch(K.$EnumSwitchMapping$1[focusTargetNode0.getFocusState().ordinal()]) {
            case 2: {
                return CustomDestinationResult.Cancelled;
            }
            case 3: {
                FocusTargetNode focusTargetNode1 = M.getActiveChild(focusTargetNode0);
                if(focusTargetNode1 == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                CustomDestinationResult customDestinationResult0 = FocusTransactionsKt.performCustomClearFocus-Mxy_nc0(focusTargetNode1, v);
                CustomDestinationResult customDestinationResult1 = CustomDestinationResult.None;
                if(customDestinationResult0 == customDestinationResult1) {
                    customDestinationResult0 = null;
                }
                if(customDestinationResult0 == null) {
                    if(!focusTargetNode0.o) {
                        focusTargetNode0.o = true;
                        try {
                            FocusRequester focusRequester0 = (FocusRequester)focusTargetNode0.fetchFocusProperties$ui_release().getExit().invoke(e.box-impl(v));
                            z z0 = FocusRequester.Companion;
                            if(focusRequester0 != z0.getDefault()) {
                                if(focusRequester0 == z0.getCancel()) {
                                    customDestinationResult1 = CustomDestinationResult.Cancelled;
                                }
                                else {
                                    customDestinationResult1 = focusRequester0.focus$ui_release() ? CustomDestinationResult.Redirected : CustomDestinationResult.RedirectCancelled;
                                }
                            }
                        }
                        catch(Throwable throwable0) {
                            focusTargetNode0.o = false;
                            throw throwable0;
                        }
                        focusTargetNode0.o = false;
                        return customDestinationResult1;
                    }
                    return customDestinationResult1;
                }
                return customDestinationResult0;
            }
            case 1: 
            case 4: {
                return CustomDestinationResult.None;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final CustomDestinationResult performCustomRequestFocus-Mxy_nc0(FocusTargetNode focusTargetNode0, int v) {
        CustomDestinationResult customDestinationResult0;
        v v2;
        switch(K.$EnumSwitchMapping$1[focusTargetNode0.getFocusState().ordinal()]) {
            case 1: 
            case 2: {
                return CustomDestinationResult.None;
            }
            case 3: {
                FocusTargetNode focusTargetNode1 = M.getActiveChild(focusTargetNode0);
                if(focusTargetNode1 == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                return FocusTransactionsKt.performCustomClearFocus-Mxy_nc0(focusTargetNode1, v);
            }
            case 4: {
                if(focusTargetNode0.getNode().isAttached()) {
                    v v1 = focusTargetNode0.getNode().getParent$ui_release();
                    LayoutNode layoutNode0 = k.requireLayoutNode(focusTargetNode0);
                alab1:
                    while(true) {
                        v2 = null;
                        customDestinationResult0 = null;
                        if(layoutNode0 == null) {
                            break;
                        }
                        if((a.e(layoutNode0) & 0x400) != 0) {
                            while(v1 != null) {
                                if((v1.getKindSet$ui_release() & 0x400) != 0) {
                                    v2 = v1;
                                    androidx.compose.runtime.collection.e e0 = null;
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
                                                            e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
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
                    if(((FocusTargetNode)v2) == null) {
                        return CustomDestinationResult.None;
                    }
                    switch(K.$EnumSwitchMapping$1[((FocusTargetNode)v2).getFocusState().ordinal()]) {
                        case 1: {
                            return FocusTransactionsKt.b(((FocusTargetNode)v2), v);
                        }
                        case 2: {
                            return CustomDestinationResult.Cancelled;
                        }
                        case 3: {
                            return FocusTransactionsKt.performCustomRequestFocus-Mxy_nc0(((FocusTargetNode)v2), v);
                        }
                        case 4: {
                            CustomDestinationResult customDestinationResult1 = FocusTransactionsKt.performCustomRequestFocus-Mxy_nc0(((FocusTargetNode)v2), v);
                            if(customDestinationResult1 != CustomDestinationResult.None) {
                                customDestinationResult0 = customDestinationResult1;
                            }
                            return customDestinationResult0 == null ? FocusTransactionsKt.b(((FocusTargetNode)v2), v) : customDestinationResult0;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final boolean performRequestFocus(FocusTargetNode focusTargetNode0) {
        v v1;
        boolean z = true;
        switch(K.$EnumSwitchMapping$1[focusTargetNode0.getFocusState().ordinal()]) {
            case 1: 
            case 2: {
            label_62:
                if(z) {
                    h.refreshFocusEventNodes(focusTargetNode0);
                }
                return z;
            }
            case 3: {
                FocusTargetNode focusTargetNode1 = M.getActiveChild(focusTargetNode0);
                if((focusTargetNode1 == null ? true : FocusTransactionsKt.clearFocus(focusTargetNode1, false, true))) {
                    FocusTransactionsKt.a(focusTargetNode0);
                    goto label_62;
                }
                z = false;
                goto label_62;
            }
            case 4: {
                if(!focusTargetNode0.getNode().isAttached()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                v v0 = focusTargetNode0.getNode().getParent$ui_release();
                LayoutNode layoutNode0 = k.requireLayoutNode(focusTargetNode0);
            alab1:
                while(true) {
                    v1 = null;
                    if(layoutNode0 == null) {
                        break;
                    }
                    if((a.e(layoutNode0) & 0x400) != 0) {
                        while(v0 != null) {
                            if((v0.getKindSet$ui_release() & 0x400) != 0) {
                                v1 = v0;
                                androidx.compose.runtime.collection.e e0 = null;
                                while(v1 != null) {
                                    if(v1 instanceof FocusTargetNode) {
                                        break alab1;
                                    }
                                    if((v1.getKindSet$ui_release() & 0x400) != 0 && v1 instanceof m) {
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
                if(((FocusTargetNode)v1) != null) {
                    FocusStateImpl focusStateImpl0 = ((FocusTargetNode)v1).getFocusState();
                    z = FocusTransactionsKt.c(((FocusTargetNode)v1), focusTargetNode0);
                    if(z && focusStateImpl0 != ((FocusTargetNode)v1).getFocusState()) {
                        h.refreshFocusEventNodes(((FocusTargetNode)v1));
                    }
                }
                else if(((FocusOwnerImpl)((AndroidComposeView)k.requireOwner(focusTargetNode0)).getFocusOwner()).requestFocusForOwner-7o62pno(null, null)) {
                    FocusTransactionsKt.a(focusTargetNode0);
                }
                else {
                    z = false;
                }
                goto label_62;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final boolean requestFocus(FocusTargetNode focusTargetNode0) {
        Boolean boolean0 = FocusTransactionsKt.requestFocus-Mxy_nc0(focusTargetNode0, e.Companion.getEnter-dhqQ-8s());
        return boolean0 == null ? false : boolean0.booleanValue();
    }

    public static final Boolean requestFocus-Mxy_nc0(FocusTargetNode focusTargetNode0, int v) {
        Boolean boolean0;
        J j0 = I.requireTransactionManager(focusTargetNode0);
        androidx.compose.ui.focus.FocusTransactionsKt.requestFocus.1 focusTransactionsKt$requestFocus$10 = new U7.a(focusTargetNode0) {
            final FocusTargetNode $this_requestFocus;

            {
                this.$this_requestFocus = focusTargetNode0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                if(this.$this_requestFocus.getNode().isAttached()) {
                    h.refreshFocusEventNodes(this.$this_requestFocus);
                }
            }
        };
        try {
            if(J.access$getOngoingTransaction$p(j0)) {
                J.access$cancelTransaction(j0);
            }
            J.access$beginTransaction(j0);
            J.access$getCancellationListener$p(j0).add(focusTransactionsKt$requestFocus$10);
            switch(K.$EnumSwitchMapping$0[FocusTransactionsKt.performCustomRequestFocus-Mxy_nc0(focusTargetNode0, v).ordinal()]) {
                case 1: {
                    boolean0 = Boolean.valueOf(FocusTransactionsKt.performRequestFocus(focusTargetNode0));
                    goto label_17;
                }
                case 2: {
                    boolean0 = Boolean.TRUE;
                    goto label_17;
                }
                case 3: 
                case 4: {
                    boolean0 = null;
                    goto label_17;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        catch(Throwable throwable0) {
        }
        J.access$commitTransaction(j0);
        throw throwable0;
    label_17:
        J.access$commitTransaction(j0);
        return boolean0;
    }
}

