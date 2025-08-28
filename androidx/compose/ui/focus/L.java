package androidx.compose.ui.focus;

import U7.a;
import androidx.collection.o0;
import androidx.collection.y0;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.v;

public final class l {
    public static final int $stable = 8;
    public final U7.l a;
    public final a b;
    public final o0 c;
    public final o0 d;
    public final o0 e;
    public final o0 f;

    public l(U7.l l0, a a0) {
        super();
        this.a = l0;
        this.b = a0;
        this.c = y0.mutableScatterSetOf();
        this.d = y0.mutableScatterSetOf();
        this.e = y0.mutableScatterSetOf();
        this.f = y0.mutableScatterSetOf();
    }

    public final void a(o0 o00, j j0) {
        if(o00.add(j0) && this.e.getSize() + (this.d.getSize() + this.c.getSize()) == 1) {
            FocusInvalidationManager.scheduleInvalidation.1 focusInvalidationManager$scheduleInvalidation$10 = new FocusInvalidationManager.scheduleInvalidation.1(this);
            this.a.invoke(focusInvalidationManager$scheduleInvalidation$10);
        }
    }

    public static final void access$invalidateNodes(l l0) {
        o0 o010;
        o0 o09;
        D d0;
        e e10;
        e e9;
        long[] arr_v6;
        o0 o08;
        o0 o07;
        e e6;
        int v23;
        o0 o06;
        o0 o05;
        o0 o04;
        Object[] arr_object6;
        o0 o03;
        e e4;
        e e3;
        long[] arr_v3;
        Object[] arr_object3;
        long[] arr_v2;
        Object[] arr_object2;
        long[] arr_v1;
        Object[] arr_object1;
        o0 o00 = l0.e;
        Object[] arr_object = o00.elements;
        long[] arr_v = o00.metadata;
        int v = arr_v.length - 2;
        o0 o01 = l0.c;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                    goto label_131;
                }
                int v3 = 8 - (~(v1 - v) >>> 0x1F);
                int v4 = 0;
                while(v4 < v3) {
                    if((v2 & 0xFFL) < 0x80L) {
                        v v5 = (v)(((u)arr_object[(v1 << 3) + v4]));
                        if(v5.getNode().isAttached()) {
                            e e0 = null;
                            v v6 = v5.getNode();
                            while(v6 != null) {
                                if(v6 instanceof FocusTargetNode) {
                                    o01.add(((FocusTargetNode)v6));
                                    v6 = k.access$pop(e0);
                                }
                                else {
                                    if((v6.getKindSet$ui_release() & 0x400) == 0 || !(v6 instanceof m)) {
                                        arr_object2 = arr_object;
                                        arr_v2 = arr_v;
                                    }
                                    else {
                                        v v7 = ((m)v6).getDelegate$ui_release();
                                        int v8 = 0;
                                        while(v7 != null) {
                                            if((v7.getKindSet$ui_release() & 0x400) == 0) {
                                                arr_object1 = arr_object;
                                                arr_v1 = arr_v;
                                            }
                                            else {
                                                ++v8;
                                                arr_object1 = arr_object;
                                                if(v8 == 1) {
                                                    arr_v1 = arr_v;
                                                    v6 = v7;
                                                }
                                                else {
                                                    if(e0 == null) {
                                                        arr_v1 = arr_v;
                                                        e0 = new e(new v[16], 0);
                                                    }
                                                    else {
                                                        arr_v1 = arr_v;
                                                    }
                                                    if(v6 != null) {
                                                        e0.add(v6);
                                                        v6 = null;
                                                    }
                                                    e0.add(v7);
                                                }
                                            }
                                            v7 = v7.getChild$ui_release();
                                            arr_object = arr_object1;
                                            arr_v = arr_v1;
                                        }
                                        arr_object2 = arr_object;
                                        arr_v2 = arr_v;
                                        if(v8 == 1) {
                                            goto label_56;
                                        }
                                    }
                                    v6 = k.access$pop(e0);
                                label_56:
                                    arr_object = arr_object2;
                                    arr_v = arr_v2;
                                }
                            }
                            arr_object3 = arr_object;
                            arr_v3 = arr_v;
                            if(v5.getNode().isAttached()) {
                                e e1 = new e(new v[16], 0);
                                v v9 = v5.getNode().getChild$ui_release();
                                if(v9 == null) {
                                    k.access$addLayoutNodeChildren(e1, v5.getNode());
                                }
                                else {
                                    e1.add(v9);
                                }
                                while(true) {
                                    if(!e1.isNotEmpty()) {
                                        goto label_122;
                                    }
                                    v v10 = (v)androidx.compose.ui.contentcapture.a.g(e1, 1);
                                    if((v10.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                                        k.access$addLayoutNodeChildren(e1, v10);
                                    }
                                    else {
                                        while(v10 != null) {
                                            if((v10.getKindSet$ui_release() & 0x400) != 0) {
                                                e e2 = null;
                                                while(v10 != null) {
                                                    if(v10 instanceof FocusTargetNode) {
                                                        o01.add(((FocusTargetNode)v10));
                                                        e3 = e1;
                                                    }
                                                    else if((v10.getKindSet$ui_release() & 0x400) == 0 || !(v10 instanceof m)) {
                                                        e3 = e1;
                                                    }
                                                    else {
                                                        v v11 = ((m)v10).getDelegate$ui_release();
                                                        int v12 = 0;
                                                        while(v11 != null) {
                                                            if((v11.getKindSet$ui_release() & 0x400) == 0) {
                                                                e4 = e1;
                                                            }
                                                            else {
                                                                ++v12;
                                                                if(v12 == 1) {
                                                                    e4 = e1;
                                                                    v10 = v11;
                                                                }
                                                                else {
                                                                    if(e2 == null) {
                                                                        e4 = e1;
                                                                        e2 = new e(new v[16], 0);
                                                                    }
                                                                    else {
                                                                        e4 = e1;
                                                                    }
                                                                    if(v10 != null) {
                                                                        e2.add(v10);
                                                                        v10 = null;
                                                                    }
                                                                    e2.add(v11);
                                                                }
                                                            }
                                                            v11 = v11.getChild$ui_release();
                                                            e1 = e4;
                                                        }
                                                        e3 = e1;
                                                        if(v12 == 1) {
                                                            goto label_112;
                                                        }
                                                    }
                                                    v10 = k.access$pop(e2);
                                                label_112:
                                                    e1 = e3;
                                                }
                                                break;
                                            }
                                            v10 = v10.getChild$ui_release();
                                        }
                                    }
                                }
                            }
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        else {
                            arr_object3 = arr_object;
                            arr_v3 = arr_v;
                            goto label_122;
                        }
                        goto label_120;
                    }
                    else {
                    label_120:
                        arr_object3 = arr_object;
                        arr_v3 = arr_v;
                    }
                label_122:
                    v2 >>= 8;
                    ++v4;
                    arr_object = arr_object3;
                    arr_v = arr_v3;
                }
                Object[] arr_object4 = arr_object;
                long[] arr_v4 = arr_v;
                if(v3 == 8) {
                    goto label_133;
                label_131:
                    arr_object4 = arr_object;
                    arr_v4 = arr_v;
                label_133:
                    if(v1 != v) {
                        ++v1;
                        arr_object = arr_object4;
                        arr_v = arr_v4;
                        continue;
                    }
                }
                goto label_138;
            }
        }
        else {
        label_138:
            o00.clear();
            o0 o02 = l0.d;
            Object[] arr_object5 = o02.elements;
            long[] arr_v5 = o02.metadata;
            int v13 = arr_v5.length - 2;
            o03 = l0.f;
            if(v13 >= 0) {
                int v14 = 0;
                while(true) {
                    long v15 = arr_v5[v14];
                    if((~v15 << 7 & v15 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_309;
                    }
                    int v16 = 8 - (~(v14 - v13) >>> 0x1F);
                    long v17 = v15;
                    int v18 = 0;
                    while(v18 < v16) {
                        if((v17 & 0xFFL) < 0x80L) {
                            f f0 = (f)arr_object5[(v14 << 3) + v18];
                            v v19 = (v)f0;
                            if(v19.getNode().isAttached()) {
                                arr_object6 = arr_object5;
                                FocusTargetNode focusTargetNode0 = null;
                                e e5 = null;
                                v v20 = v19.getNode();
                                boolean z = false;
                                boolean z1 = true;
                                while(v20 != null) {
                                    if(v20 instanceof FocusTargetNode) {
                                        if(focusTargetNode0 != null) {
                                            z = true;
                                        }
                                        if(o01.contains(((FocusTargetNode)v20))) {
                                            o03.add(((FocusTargetNode)v20));
                                            z1 = false;
                                        }
                                        o04 = o00;
                                        o05 = o02;
                                        focusTargetNode0 = (FocusTargetNode)v20;
                                    }
                                    else if((v20.getKindSet$ui_release() & 0x400) == 0 || !(v20 instanceof m)) {
                                        o04 = o00;
                                        o05 = o02;
                                    }
                                    else {
                                        v v21 = ((m)v20).getDelegate$ui_release();
                                        o04 = o00;
                                        int v22 = 0;
                                        while(v21 != null) {
                                            if((v21.getKindSet$ui_release() & 0x400) == 0) {
                                                o06 = o02;
                                            }
                                            else {
                                                ++v22;
                                                if(v22 == 1) {
                                                    o06 = o02;
                                                    v20 = v21;
                                                }
                                                else {
                                                    if(e5 == null) {
                                                        v23 = v22;
                                                        o06 = o02;
                                                        e6 = new e(new v[16], 0);
                                                    }
                                                    else {
                                                        v23 = v22;
                                                        o06 = o02;
                                                        e6 = e5;
                                                    }
                                                    if(v20 != null) {
                                                        e6.add(v20);
                                                        v20 = null;
                                                    }
                                                    e6.add(v21);
                                                    e5 = e6;
                                                    v22 = v23;
                                                }
                                            }
                                            v21 = v21.getChild$ui_release();
                                            o02 = o06;
                                        }
                                        o05 = o02;
                                        if(v22 == 1) {
                                            goto label_211;
                                        }
                                    }
                                    v20 = k.access$pop(e5);
                                label_211:
                                    o00 = o04;
                                    o02 = o05;
                                }
                                o07 = o00;
                                o08 = o02;
                                arr_v6 = arr_v5;
                                if(!v19.getNode().isAttached()) {
                                    throw new IllegalStateException("visitChildren called on an unattached node");
                                }
                                e e7 = new e(new v[16], 0);
                                v v24 = v19.getNode().getChild$ui_release();
                                if(v24 == null) {
                                    k.access$addLayoutNodeChildren(e7, v19.getNode());
                                }
                                else {
                                    e7.add(v24);
                                }
                                while(e7.isNotEmpty()) {
                                    v v25 = (v)androidx.compose.ui.contentcapture.a.g(e7, 1);
                                    if((v25.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                                        k.access$addLayoutNodeChildren(e7, v25);
                                    }
                                    else {
                                        while(v25 != null) {
                                            if((v25.getKindSet$ui_release() & 0x400) != 0) {
                                                e e8 = null;
                                                while(v25 != null) {
                                                    if(v25 instanceof FocusTargetNode) {
                                                        if(focusTargetNode0 != null) {
                                                            z = true;
                                                        }
                                                        if(o01.contains(((FocusTargetNode)v25))) {
                                                            o03.add(((FocusTargetNode)v25));
                                                            z1 = false;
                                                        }
                                                        e9 = e7;
                                                        focusTargetNode0 = (FocusTargetNode)v25;
                                                    }
                                                    else if((v25.getKindSet$ui_release() & 0x400) == 0 || !(v25 instanceof m)) {
                                                        e9 = e7;
                                                    }
                                                    else {
                                                        v v26 = ((m)v25).getDelegate$ui_release();
                                                        v v27 = v25;
                                                        int v28 = 0;
                                                        while(v26 != null) {
                                                            if((v26.getKindSet$ui_release() & 0x400) == 0) {
                                                                e10 = e7;
                                                            }
                                                            else {
                                                                ++v28;
                                                                if(v28 == 1) {
                                                                    e10 = e7;
                                                                    v27 = v26;
                                                                }
                                                                else {
                                                                    if(e8 == null) {
                                                                        e10 = e7;
                                                                        e8 = new e(new v[16], 0);
                                                                    }
                                                                    else {
                                                                        e10 = e7;
                                                                    }
                                                                    if(v27 != null) {
                                                                        e8.add(v27);
                                                                        v27 = null;
                                                                    }
                                                                    e8.add(v26);
                                                                }
                                                            }
                                                            v26 = v26.getChild$ui_release();
                                                            e7 = e10;
                                                        }
                                                        e9 = e7;
                                                        if(v28 == 1) {
                                                            v25 = v27;
                                                            goto label_275;
                                                        }
                                                    }
                                                    v25 = k.access$pop(e8);
                                                label_275:
                                                    e7 = e9;
                                                }
                                                break;
                                            }
                                            v25 = v25.getChild$ui_release();
                                        }
                                    }
                                }
                                if(z1) {
                                    if(z) {
                                        d0 = h.getFocusState(f0);
                                    }
                                    else {
                                        if(focusTargetNode0 != null) {
                                            D d1 = focusTargetNode0.getFocusState();
                                            if(d1 != null) {
                                                d0 = d1;
                                                goto label_289;
                                            }
                                        }
                                        d0 = FocusStateImpl.Inactive;
                                    }
                                label_289:
                                    f0.onFocusEvent(d0);
                                }
                            }
                            else {
                                f0.onFocusEvent(FocusStateImpl.Inactive);
                                goto label_292;
                            }
                        }
                        else {
                        label_292:
                            o07 = o00;
                            o08 = o02;
                            arr_object6 = arr_object5;
                            arr_v6 = arr_v5;
                        }
                        v17 >>= 8;
                        ++v18;
                        arr_object5 = arr_object6;
                        arr_v5 = arr_v6;
                        o00 = o07;
                        o02 = o08;
                    }
                    o09 = o00;
                    o010 = o02;
                    Object[] arr_object7 = arr_object5;
                    long[] arr_v7 = arr_v5;
                    if(v16 == 8) {
                        goto label_313;
                    label_309:
                        o09 = o00;
                        o010 = o02;
                        arr_object7 = arr_object5;
                        arr_v7 = arr_v5;
                    label_313:
                        if(v14 != v13) {
                            ++v14;
                            arr_object5 = arr_object7;
                            arr_v5 = arr_v7;
                            o00 = o09;
                            o02 = o010;
                            continue;
                        }
                    }
                    break;
                }
            }
            else {
                o09 = o00;
                o010 = o02;
            }
        }
        o010.clear();
        Object[] arr_object8 = o01.elements;
        long[] arr_v8 = o01.metadata;
        int v29 = arr_v8.length - 2;
        if(v29 >= 0) {
            int v30 = 0;
            while(true) {
                long v31 = arr_v8[v30];
                if((~v31 << 7 & v31 & 0x8080808080808080L) == 0x8080808080808080L) {
                    goto label_345;
                }
                int v32 = 8 - (~(v30 - v29) >>> 0x1F);
                long v33 = v31;
                for(int v34 = 0; v34 < v32; ++v34) {
                    if((v33 & 0xFFL) < 0x80L) {
                        FocusTargetNode focusTargetNode1 = (FocusTargetNode)arr_object8[(v30 << 3) + v34];
                        if(focusTargetNode1.isAttached()) {
                            FocusStateImpl focusStateImpl0 = focusTargetNode1.getFocusState();
                            focusTargetNode1.invalidateFocus$ui_release();
                            if(focusStateImpl0 != focusTargetNode1.getFocusState() || o03.contains(focusTargetNode1)) {
                                h.refreshFocusEventNodes(focusTargetNode1);
                            }
                        }
                    }
                    v33 >>= 8;
                }
                if(v32 == 8) {
                label_345:
                    if(v30 != v29) {
                        ++v30;
                        continue;
                    }
                }
                goto label_348;
            }
        }
        else {
        label_348:
            o01.clear();
            o03.clear();
            l0.b.invoke();
            if(!o09.isEmpty()) {
                W.a.throwIllegalStateException("Unprocessed FocusProperties nodes");
            }
        }
        if(!o010.isEmpty()) {
            W.a.throwIllegalStateException("Unprocessed FocusEvent nodes");
        }
        if(!o01.isEmpty()) {
            W.a.throwIllegalStateException("Unprocessed FocusTarget nodes");
        }
    }

    // 去混淆评级： 低(30)
    public final boolean hasPendingInvalidation() {
        return this.c.isNotEmpty() || this.e.isNotEmpty() || this.d.isNotEmpty();
    }

    public final void scheduleInvalidation(FocusTargetNode focusTargetNode0) {
        this.a(this.c, focusTargetNode0);
    }

    public final void scheduleInvalidation(f f0) {
        this.a(this.d, f0);
    }

    public final void scheduleInvalidation(u u0) {
        this.a(this.e, u0);
    }
}

