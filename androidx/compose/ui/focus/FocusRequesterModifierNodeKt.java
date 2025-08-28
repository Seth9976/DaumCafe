package androidx.compose.ui.focus;

import U7.l;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.layout.J0;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class FocusRequesterModifierNodeKt {
    public static final boolean captureFocus(B b0) {
        v v0 = ((v)b0).getNode();
        e e0 = null;
        while(v0 != null) {
            if(v0 instanceof FocusTargetNode) {
                if(FocusTransactionsKt.captureFocus(((FocusTargetNode)v0))) {
                    return true;
                }
            }
            else if((v0.getKindSet$ui_release() & 0x400) != 0 && v0 instanceof m) {
                v v1 = ((m)v0).getDelegate$ui_release();
                int v2 = 0;
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x400) != 0) {
                        ++v2;
                        if(v2 == 1) {
                            v0 = v1;
                        }
                        else {
                            if(e0 == null) {
                                e0 = new e(new v[16], 0);
                            }
                            if(v0 != null) {
                                e0.add(v0);
                                v0 = null;
                            }
                            e0.add(v1);
                        }
                    }
                    v1 = v1.getChild$ui_release();
                }
                if(v2 != 1) {
                    goto label_24;
                }
                continue;
            }
        label_24:
            v0 = k.access$pop(e0);
        }
        if(!((v)b0).getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        e e1 = new e(new v[16], 0);
        v v3 = ((v)b0).getNode().getChild$ui_release();
        if(v3 == null) {
            k.access$addLayoutNodeChildren(e1, ((v)b0).getNode());
        }
        else {
            e1.add(v3);
        }
        while(e1.isNotEmpty()) {
            v v4 = (v)a.g(e1, 1);
            if((v4.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                k.access$addLayoutNodeChildren(e1, v4);
            }
            else {
                while(v4 != null) {
                    if((v4.getKindSet$ui_release() & 0x400) != 0) {
                        e e2 = null;
                        while(v4 != null) {
                            if(v4 instanceof FocusTargetNode) {
                                if(FocusTransactionsKt.captureFocus(((FocusTargetNode)v4))) {
                                    return true;
                                }
                            }
                            else if((v4.getKindSet$ui_release() & 0x400) != 0 && v4 instanceof m) {
                                v v5 = ((m)v4).getDelegate$ui_release();
                                int v6 = 0;
                                while(v5 != null) {
                                    if((v5.getKindSet$ui_release() & 0x400) != 0) {
                                        ++v6;
                                        if(v6 == 1) {
                                            v4 = v5;
                                        }
                                        else {
                                            if(e2 == null) {
                                                e2 = new e(new v[16], 0);
                                            }
                                            if(v4 != null) {
                                                e2.add(v4);
                                                v4 = null;
                                            }
                                            e2.add(v5);
                                        }
                                    }
                                    v5 = v5.getChild$ui_release();
                                }
                                if(v6 != 1) {
                                    goto label_65;
                                }
                                continue;
                            }
                        label_65:
                            v4 = k.access$pop(e2);
                        }
                        break;
                    }
                    v4 = v4.getChild$ui_release();
                }
            }
        }
        return false;
    }

    public static final boolean freeFocus(B b0) {
        v v0 = ((v)b0).getNode();
        e e0 = null;
        while(v0 != null) {
            if(v0 instanceof FocusTargetNode) {
                if(FocusTransactionsKt.freeFocus(((FocusTargetNode)v0))) {
                    return true;
                }
            }
            else if((v0.getKindSet$ui_release() & 0x400) != 0 && v0 instanceof m) {
                v v1 = ((m)v0).getDelegate$ui_release();
                int v2 = 0;
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x400) != 0) {
                        ++v2;
                        if(v2 == 1) {
                            v0 = v1;
                        }
                        else {
                            if(e0 == null) {
                                e0 = new e(new v[16], 0);
                            }
                            if(v0 != null) {
                                e0.add(v0);
                                v0 = null;
                            }
                            e0.add(v1);
                        }
                    }
                    v1 = v1.getChild$ui_release();
                }
                if(v2 != 1) {
                    goto label_24;
                }
                continue;
            }
        label_24:
            v0 = k.access$pop(e0);
        }
        if(!((v)b0).getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        e e1 = new e(new v[16], 0);
        v v3 = ((v)b0).getNode().getChild$ui_release();
        if(v3 == null) {
            k.access$addLayoutNodeChildren(e1, ((v)b0).getNode());
        }
        else {
            e1.add(v3);
        }
        while(e1.isNotEmpty()) {
            v v4 = (v)a.g(e1, 1);
            if((v4.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                k.access$addLayoutNodeChildren(e1, v4);
            }
            else {
                while(v4 != null) {
                    if((v4.getKindSet$ui_release() & 0x400) != 0) {
                        e e2 = null;
                        while(v4 != null) {
                            if(v4 instanceof FocusTargetNode) {
                                if(FocusTransactionsKt.freeFocus(((FocusTargetNode)v4))) {
                                    return true;
                                }
                            }
                            else if((v4.getKindSet$ui_release() & 0x400) != 0 && v4 instanceof m) {
                                v v5 = ((m)v4).getDelegate$ui_release();
                                int v6 = 0;
                                while(v5 != null) {
                                    if((v5.getKindSet$ui_release() & 0x400) != 0) {
                                        ++v6;
                                        if(v6 == 1) {
                                            v4 = v5;
                                        }
                                        else {
                                            if(e2 == null) {
                                                e2 = new e(new v[16], 0);
                                            }
                                            if(v4 != null) {
                                                e2.add(v4);
                                                v4 = null;
                                            }
                                            e2.add(v5);
                                        }
                                    }
                                    v5 = v5.getChild$ui_release();
                                }
                                if(v6 != 1) {
                                    goto label_65;
                                }
                                continue;
                            }
                        label_65:
                            v4 = k.access$pop(e2);
                        }
                        break;
                    }
                    v4 = v4.getChild$ui_release();
                }
            }
        }
        return false;
    }

    public static final J0 pinFocusedChild(B b0) {
        v v0 = ((v)b0).getNode();
        e e0 = null;
        while(v0 != null) {
            if(v0 instanceof FocusTargetNode) {
                J0 j00 = FocusRestorerKt.pinFocusedChild(((FocusTargetNode)v0));
                if(j00 != null) {
                    return j00;
                }
            }
            else if((v0.getKindSet$ui_release() & 0x400) != 0 && v0 instanceof m) {
                v v1 = ((m)v0).getDelegate$ui_release();
                int v2 = 0;
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x400) != 0) {
                        ++v2;
                        if(v2 == 1) {
                            v0 = v1;
                        }
                        else {
                            if(e0 == null) {
                                e0 = new e(new v[16], 0);
                            }
                            if(v0 != null) {
                                e0.add(v0);
                                v0 = null;
                            }
                            e0.add(v1);
                        }
                    }
                    v1 = v1.getChild$ui_release();
                }
                if(v2 != 1) {
                    goto label_25;
                }
                continue;
            }
        label_25:
            v0 = k.access$pop(e0);
        }
        if(!((v)b0).getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        e e1 = new e(new v[16], 0);
        v v3 = ((v)b0).getNode().getChild$ui_release();
        if(v3 == null) {
            k.access$addLayoutNodeChildren(e1, ((v)b0).getNode());
        }
        else {
            e1.add(v3);
        }
        while(e1.isNotEmpty()) {
            v v4 = (v)a.g(e1, 1);
            if((v4.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                k.access$addLayoutNodeChildren(e1, v4);
            }
            else {
                while(v4 != null) {
                    if((v4.getKindSet$ui_release() & 0x400) != 0) {
                        e e2 = null;
                        while(v4 != null) {
                            if(v4 instanceof FocusTargetNode) {
                                J0 j01 = FocusRestorerKt.pinFocusedChild(((FocusTargetNode)v4));
                                if(j01 != null) {
                                    return j01;
                                }
                            }
                            else if((v4.getKindSet$ui_release() & 0x400) != 0 && v4 instanceof m) {
                                v v5 = ((m)v4).getDelegate$ui_release();
                                int v6 = 0;
                                while(v5 != null) {
                                    if((v5.getKindSet$ui_release() & 0x400) != 0) {
                                        ++v6;
                                        if(v6 == 1) {
                                            v4 = v5;
                                        }
                                        else {
                                            if(e2 == null) {
                                                e2 = new e(new v[16], 0);
                                            }
                                            if(v4 != null) {
                                                e2.add(v4);
                                                v4 = null;
                                            }
                                            e2.add(v5);
                                        }
                                    }
                                    v5 = v5.getChild$ui_release();
                                }
                                if(v6 != 1) {
                                    goto label_67;
                                }
                                continue;
                            }
                        label_67:
                            v4 = k.access$pop(e2);
                        }
                        break;
                    }
                    v4 = v4.getChild$ui_release();
                }
            }
        }
        return null;
    }

    public static final boolean requestFocus(B b0) {
        v v0 = ((v)b0).getNode();
        e e0 = null;
        while(v0 != null) {
            if(v0 instanceof FocusTargetNode) {
                return ((FocusTargetNode)v0).fetchFocusProperties$ui_release().getCanFocus() ? FocusTransactionsKt.requestFocus(((FocusTargetNode)v0)) : S.findChildCorrespondingToFocusEnter--OM-vw8(((FocusTargetNode)v0), androidx.compose.ui.focus.e.Companion.getEnter-dhqQ-8s(), androidx.compose.ui.focus.FocusRequesterModifierNodeKt.requestFocus.1.1.INSTANCE);
            }
            if((v0.getKindSet$ui_release() & 0x400) != 0 && v0 instanceof m) {
                v v1 = ((m)v0).getDelegate$ui_release();
                int v2 = 0;
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x400) != 0) {
                        ++v2;
                        if(v2 == 1) {
                            v0 = v1;
                        }
                        else {
                            if(e0 == null) {
                                e0 = new e(new v[16], 0);
                            }
                            if(v0 != null) {
                                e0.add(v0);
                                v0 = null;
                            }
                            e0.add(v1);
                        }
                    }
                    v1 = v1.getChild$ui_release();
                }
                if(v2 != 1) {
                    v0 = k.access$pop(e0);
                }
            }
            else {
                v0 = k.access$pop(e0);
            }
        }
        if(!((v)b0).getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        e e1 = new e(new v[16], 0);
        v v3 = ((v)b0).getNode().getChild$ui_release();
        if(v3 == null) {
            k.access$addLayoutNodeChildren(e1, ((v)b0).getNode());
        }
        else {
            e1.add(v3);
        }
        while(e1.isNotEmpty()) {
            v v4 = (v)a.g(e1, 1);
            if((v4.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                k.access$addLayoutNodeChildren(e1, v4);
            }
            else {
                while(v4 != null) {
                    if((v4.getKindSet$ui_release() & 0x400) != 0) {
                        e e2 = null;
                        while(v4 != null) {
                            if(v4 instanceof FocusTargetNode) {
                                return ((FocusTargetNode)v4).fetchFocusProperties$ui_release().getCanFocus() ? FocusTransactionsKt.requestFocus(((FocusTargetNode)v4)) : S.findChildCorrespondingToFocusEnter--OM-vw8(((FocusTargetNode)v4), androidx.compose.ui.focus.e.Companion.getEnter-dhqQ-8s(), androidx.compose.ui.focus.FocusRequesterModifierNodeKt.requestFocus.1.1.INSTANCE);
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
                                            if(e2 == null) {
                                                e2 = new e(new v[16], 0);
                                            }
                                            if(v4 != null) {
                                                e2.add(v4);
                                                v4 = null;
                                            }
                                            e2.add(v5);
                                        }
                                    }
                                    v5 = v5.getChild$ui_release();
                                }
                                if(v6 != 1) {
                                    v4 = k.access$pop(e2);
                                }
                            }
                            else {
                                v4 = k.access$pop(e2);
                            }
                        }
                        break;
                    }
                    v4 = v4.getChild$ui_release();
                }
            }
        }
        return false;

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/focus/FocusTargetNode;", "invoke", "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.focus.FocusRequesterModifierNodeKt.requestFocus.1.1 extends Lambda implements l {
            public static final androidx.compose.ui.focus.FocusRequesterModifierNodeKt.requestFocus.1.1 INSTANCE;

            static {
                androidx.compose.ui.focus.FocusRequesterModifierNodeKt.requestFocus.1.1.INSTANCE = new androidx.compose.ui.focus.FocusRequesterModifierNodeKt.requestFocus.1.1();
            }

            public androidx.compose.ui.focus.FocusRequesterModifierNodeKt.requestFocus.1.1() {
                super(1);
            }

            public final Boolean invoke(FocusTargetNode focusTargetNode0) {
                return Boolean.valueOf(FocusTransactionsKt.requestFocus(focusTargetNode0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((FocusTargetNode)object0));
            }
        }

    }

    public static final boolean restoreFocusedChild(B b0) {
        v v0 = ((v)b0).getNode();
        e e0 = null;
        while(v0 != null) {
            if(v0 instanceof FocusTargetNode) {
                if(FocusRestorerKt.restoreFocusedChild(((FocusTargetNode)v0))) {
                    return true;
                }
            }
            else if((v0.getKindSet$ui_release() & 0x400) != 0 && v0 instanceof m) {
                v v1 = ((m)v0).getDelegate$ui_release();
                int v2 = 0;
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x400) != 0) {
                        ++v2;
                        if(v2 == 1) {
                            v0 = v1;
                        }
                        else {
                            if(e0 == null) {
                                e0 = new e(new v[16], 0);
                            }
                            if(v0 != null) {
                                e0.add(v0);
                                v0 = null;
                            }
                            e0.add(v1);
                        }
                    }
                    v1 = v1.getChild$ui_release();
                }
                if(v2 != 1) {
                    goto label_24;
                }
                continue;
            }
        label_24:
            v0 = k.access$pop(e0);
        }
        if(!((v)b0).getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        e e1 = new e(new v[16], 0);
        v v3 = ((v)b0).getNode().getChild$ui_release();
        if(v3 == null) {
            k.access$addLayoutNodeChildren(e1, ((v)b0).getNode());
        }
        else {
            e1.add(v3);
        }
        while(e1.isNotEmpty()) {
            v v4 = (v)a.g(e1, 1);
            if((v4.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                k.access$addLayoutNodeChildren(e1, v4);
            }
            else {
                while(v4 != null) {
                    if((v4.getKindSet$ui_release() & 0x400) != 0) {
                        e e2 = null;
                        while(v4 != null) {
                            if(v4 instanceof FocusTargetNode) {
                                if(FocusRestorerKt.restoreFocusedChild(((FocusTargetNode)v4))) {
                                    return true;
                                }
                            }
                            else if((v4.getKindSet$ui_release() & 0x400) != 0 && v4 instanceof m) {
                                v v5 = ((m)v4).getDelegate$ui_release();
                                int v6 = 0;
                                while(v5 != null) {
                                    if((v5.getKindSet$ui_release() & 0x400) != 0) {
                                        ++v6;
                                        if(v6 == 1) {
                                            v4 = v5;
                                        }
                                        else {
                                            if(e2 == null) {
                                                e2 = new e(new v[16], 0);
                                            }
                                            if(v4 != null) {
                                                e2.add(v4);
                                                v4 = null;
                                            }
                                            e2.add(v5);
                                        }
                                    }
                                    v5 = v5.getChild$ui_release();
                                }
                                if(v6 != 1) {
                                    goto label_65;
                                }
                                continue;
                            }
                        label_65:
                            v4 = k.access$pop(e2);
                        }
                        break;
                    }
                    v4 = v4.getChild$ui_release();
                }
            }
        }
        return false;
    }

    public static final boolean saveFocusedChild(B b0) {
        v v0 = ((v)b0).getNode();
        e e0 = null;
        while(v0 != null) {
            if(v0 instanceof FocusTargetNode) {
                if(FocusRestorerKt.saveFocusedChild(((FocusTargetNode)v0))) {
                    return true;
                }
            }
            else if((v0.getKindSet$ui_release() & 0x400) != 0 && v0 instanceof m) {
                v v1 = ((m)v0).getDelegate$ui_release();
                int v2 = 0;
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x400) != 0) {
                        ++v2;
                        if(v2 == 1) {
                            v0 = v1;
                        }
                        else {
                            if(e0 == null) {
                                e0 = new e(new v[16], 0);
                            }
                            if(v0 != null) {
                                e0.add(v0);
                                v0 = null;
                            }
                            e0.add(v1);
                        }
                    }
                    v1 = v1.getChild$ui_release();
                }
                if(v2 != 1) {
                    goto label_24;
                }
                continue;
            }
        label_24:
            v0 = k.access$pop(e0);
        }
        if(!((v)b0).getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        e e1 = new e(new v[16], 0);
        v v3 = ((v)b0).getNode().getChild$ui_release();
        if(v3 == null) {
            k.access$addLayoutNodeChildren(e1, ((v)b0).getNode());
        }
        else {
            e1.add(v3);
        }
        while(e1.isNotEmpty()) {
            v v4 = (v)a.g(e1, 1);
            if((v4.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                k.access$addLayoutNodeChildren(e1, v4);
            }
            else {
                while(v4 != null) {
                    if((v4.getKindSet$ui_release() & 0x400) != 0) {
                        e e2 = null;
                        while(v4 != null) {
                            if(v4 instanceof FocusTargetNode) {
                                if(FocusRestorerKt.saveFocusedChild(((FocusTargetNode)v4))) {
                                    return true;
                                }
                            }
                            else if((v4.getKindSet$ui_release() & 0x400) != 0 && v4 instanceof m) {
                                v v5 = ((m)v4).getDelegate$ui_release();
                                int v6 = 0;
                                while(v5 != null) {
                                    if((v5.getKindSet$ui_release() & 0x400) != 0) {
                                        ++v6;
                                        if(v6 == 1) {
                                            v4 = v5;
                                        }
                                        else {
                                            if(e2 == null) {
                                                e2 = new e(new v[16], 0);
                                            }
                                            if(v4 != null) {
                                                e2.add(v4);
                                                v4 = null;
                                            }
                                            e2.add(v5);
                                        }
                                    }
                                    v5 = v5.getChild$ui_release();
                                }
                                if(v6 != 1) {
                                    goto label_65;
                                }
                                continue;
                            }
                        label_65:
                            v4 = k.access$pop(e2);
                        }
                        break;
                    }
                    v4 = v4.getChild$ui_release();
                }
            }
        }
        return false;
    }
}

