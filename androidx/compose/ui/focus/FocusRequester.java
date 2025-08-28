package androidx.compose.ui.focus;

import U7.l;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class FocusRequester {
    public static final int $stable;
    public static final z Companion;
    public final e a;
    public static final FocusRequester b;
    public static final FocusRequester c;

    static {
        FocusRequester.Companion = new z(null);
        FocusRequester.b = new FocusRequester();
        FocusRequester.c = new FocusRequester();
    }

    public FocusRequester() {
        super();
        this.a = new e(new B[16], 0);
    }

    public final boolean captureFocus() {
        e e0 = this.a;
        if(!e0.isNotEmpty()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                if(FocusRequesterModifierNodeKt.captureFocus(((B)arr_object[v1]))) {
                    return true;
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        return false;
    }

    public final boolean findFocusTargetNode$ui_release(l l0) {
        if(this == FocusRequester.Companion.getDefault() || this == FocusRequester.Companion.getCancel()) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        e e0 = this.a;
        if(!e0.isNotEmpty()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            boolean z = false;
            while(true) {
                v v2 = (v)(((B)arr_object[v1]));
                if(!v2.getNode().isAttached()) {
                    break;
                }
                e e1 = new e(new v[16], 0);
                v v3 = v2.getNode().getChild$ui_release();
                if(v3 == null) {
                    k.access$addLayoutNodeChildren(e1, v2.getNode());
                }
                else {
                    e1.add(v3);
                }
            label_16:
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
                                    if(!(v4 instanceof FocusTargetNode)) {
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
                                                goto label_49;
                                            }
                                            continue;
                                        }
                                    }
                                    else if((((FocusTargetNode)v4).fetchFocusProperties$ui_release().getCanFocus() ? ((Boolean)l0.invoke(((FocusTargetNode)v4))).booleanValue() : S.findChildCorrespondingToFocusEnter--OM-vw8(((FocusTargetNode)v4), androidx.compose.ui.focus.e.Companion.getEnter-dhqQ-8s(), l0))) {
                                        z = true;
                                        break label_16;
                                    }
                                label_49:
                                    v4 = k.access$pop(e2);
                                }
                                break;
                            }
                            v4 = v4.getChild$ui_release();
                        }
                    }
                }
                ++v1;
                if(v1 >= v) {
                    return z;
                }
            }
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        return false;
    }

    public final boolean focus$ui_release() {
        return this.findFocusTargetNode$ui_release(androidx.compose.ui.focus.FocusRequester.focus.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/focus/FocusTargetNode;", "invoke", "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.focus.FocusRequester.focus.1 extends Lambda implements l {
            public static final androidx.compose.ui.focus.FocusRequester.focus.1 INSTANCE;

            static {
                androidx.compose.ui.focus.FocusRequester.focus.1.INSTANCE = new androidx.compose.ui.focus.FocusRequester.focus.1();
            }

            public androidx.compose.ui.focus.FocusRequester.focus.1() {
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

    public final boolean freeFocus() {
        e e0 = this.a;
        if(!e0.isNotEmpty()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                if(FocusRequesterModifierNodeKt.freeFocus(((B)arr_object[v1]))) {
                    return true;
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        return false;
    }

    public final e getFocusRequesterNodes$ui_release() {
        return this.a;
    }

    public final void requestFocus() {
        this.focus$ui_release();
    }

    public final boolean restoreFocusedChild() {
        e e0 = this.a;
        if(!e0.isNotEmpty()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            boolean z = false;
            do {
                z = FocusRequesterModifierNodeKt.restoreFocusedChild(((B)arr_object[v1])) || z;
                ++v1;
            }
            while(v1 < v);
            return z;
        }
        return false;
    }

    public final boolean saveFocusedChild() {
        e e0 = this.a;
        if(!e0.isNotEmpty()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                if(FocusRequesterModifierNodeKt.saveFocusedChild(((B)arr_object[v1]))) {
                    return true;
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        return false;
    }
}

