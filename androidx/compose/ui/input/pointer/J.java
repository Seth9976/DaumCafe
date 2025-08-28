package androidx.compose.ui.input.pointer;

import O.i;
import U.b;
import androidx.collection.G;
import androidx.collection.c0;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.d1;
import androidx.compose.ui.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public final class j extends k {
    public static final int $stable = 8;
    public final v b;
    public final b c;
    public final G d;
    public N e;
    public m f;
    public boolean g;
    public boolean h;
    public boolean i;

    public j(v v0) {
        super();
        this.b = v0;
        this.c = new b();
        this.d = new G(2);
        this.h = true;
        this.i = true;
    }

    @Override  // androidx.compose.ui.input.pointer.k
    public boolean buildCache(G g0, N n0, g g1, boolean z) {
        boolean z2;
        Object object0;
        b b0;
        G g2;
        boolean z1 = super.buildCache(g0, n0, g1, z);
        v v0 = this.b;
        if(!v0.isAttached()) {
            return true;
        }
        e e0 = null;
        while(v0 != null) {
            if(v0 instanceof c1) {
                this.e = d1.getLayoutCoordinates(((c1)v0));
            }
            else if((v0.getKindSet$ui_release() & 16) != 0 && v0 instanceof androidx.compose.ui.node.m) {
                v v1 = ((androidx.compose.ui.node.m)v0).getDelegate$ui_release();
                int v2 = 0;
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 16) != 0) {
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
                    goto label_27;
                }
                continue;
            }
        label_27:
            v0 = androidx.compose.ui.node.k.access$pop(e0);
        }
        int v3 = g0.size();
        for(int v4 = 0; true; ++v4) {
            g2 = this.d;
            b0 = this.c;
            if(v4 >= v3) {
                break;
            }
            long v5 = g0.keyAt(v4);
            y y0 = (y)g0.valueAt(v4);
            if(b0.contains(v5)) {
                y0.getPreviousPosition-F1C5BW0();
            }
        }
        if(g2.isEmpty()) {
            b0.clear();
            this.getChildren().clear();
            return true;
        }
        for(int v6 = b0.getSize() - 1; -1 < v6; --v6) {
            if(!g0.containsKey(b0.get-_I2yYro(v6))) {
                b0.removeAt(v6);
            }
        }
        ArrayList arrayList0 = new ArrayList(g2.size());
        int v7 = g2.size();
        for(int v8 = 0; v8 < v7; ++v8) {
            arrayList0.add(g2.valueAt(v8));
        }
        m m0 = new m(arrayList0, g1);
        List list0 = m0.getChanges();
        int v9 = list0.size();
        for(int v10 = 0; true; ++v10) {
            object0 = null;
            if(v10 >= v9) {
                break;
            }
            Object object1 = list0.get(v10);
            if(g1.activeHoverEvent-0FcD4WY(((y)object1).getId-J3iCeTQ())) {
                object0 = object1;
                break;
            }
        }
        if(((y)object0) != null) {
            if(!z) {
                this.h = false;
            }
            else if(!this.h && (((y)object0).getPressed() || ((y)object0).getPreviousPressed())) {
                N n1 = this.e;
                A.checkNotNull(n1);
                this.h = !n.isOutOfBounds-O0kMr_c(((y)object0), n1.getSize-YbymL2g());
            }
            if(this.h == this.g) {
            label_83:
                o o1 = p.Companion;
                if(p.equals-impl0(m0.getType-7fucELk(), o1.getEnter-7fucELk()) && this.g && !this.i) {
                    m0.setType-EhbLWgg$ui_release(o1.getMove-7fucELk());
                }
                else if(p.equals-impl0(m0.getType-7fucELk(), o1.getExit-7fucELk()) && this.h && ((y)object0).getPressed()) {
                    m0.setType-EhbLWgg$ui_release(o1.getMove-7fucELk());
                }
            }
            else {
                o o0 = p.Companion;
                if(p.equals-impl0(m0.getType-7fucELk(), o0.getMove-7fucELk()) || p.equals-impl0(m0.getType-7fucELk(), o0.getEnter-7fucELk()) || p.equals-impl0(m0.getType-7fucELk(), o0.getExit-7fucELk())) {
                    m0.setType-EhbLWgg$ui_release((this.h ? o0.getEnter-7fucELk() : o0.getExit-7fucELk()));
                    goto label_89;
                }
                goto label_83;
            }
        }
    label_89:
        if(!z1 && p.equals-impl0(m0.getType-7fucELk(), p.Companion.getMove-7fucELk())) {
            m m1 = this.f;
            if(m1 != null && m1.getChanges().size() == m0.getChanges().size()) {
                z2 = false;
                int v11 = m0.getChanges().size();
                for(int v12 = 0; true; ++v12) {
                    if(v12 >= v11) {
                        this.f = m0;
                        return z2;
                    }
                    if(!i.equals-impl0(((y)m1.getChanges().get(v12)).getPosition-F1C5BW0(), ((y)m0.getChanges().get(v12)).getPosition-F1C5BW0())) {
                        break;
                    }
                }
            }
        }
        this.f = m0;
        return true;
    }

    @Override  // androidx.compose.ui.input.pointer.k
    public void cleanUpHits(g g0) {
        super.cleanUpHits(g0);
        m m0 = this.f;
        if(m0 == null) {
            return;
        }
        this.g = this.h;
        List list0 = m0.getChanges();
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            y y0 = (y)list0.get(v1);
            boolean z = y0.getPressed();
            if(!z && !g0.activeHoverEvent-0FcD4WY(y0.getId-J3iCeTQ()) || !z && !this.h) {
                this.c.remove-0FcD4WY(y0.getId-J3iCeTQ());
            }
        }
        this.h = false;
        this.i = p.equals-impl0(m0.getType-7fucELk(), p.Companion.getExit-7fucELk());
    }

    @Override  // androidx.compose.ui.input.pointer.k
    public void dispatchCancel() {
        e e0 = this.getChildren();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                ((j)arr_object[v1]).dispatchCancel();
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        v v2 = this.b;
        e e1 = null;
        while(v2 != null) {
            if(v2 instanceof c1) {
                ((c1)v2).onCancelPointerInput();
            }
            else if((v2.getKindSet$ui_release() & 16) != 0 && v2 instanceof androidx.compose.ui.node.m) {
                v v3 = ((androidx.compose.ui.node.m)v2).getDelegate$ui_release();
                int v4 = 0;
                while(v3 != null) {
                    if((v3.getKindSet$ui_release() & 16) != 0) {
                        ++v4;
                        if(v4 == 1) {
                            v2 = v3;
                        }
                        else {
                            if(e1 == null) {
                                e1 = new e(new v[16], 0);
                            }
                            if(v2 != null) {
                                e1.add(v2);
                                v2 = null;
                            }
                            e1.add(v3);
                        }
                    }
                    v3 = v3.getChild$ui_release();
                }
                if(v4 != 1) {
                    goto label_32;
                }
                continue;
            }
        label_32:
            v2 = androidx.compose.ui.node.k.access$pop(e1);
        }
    }

    @Override  // androidx.compose.ui.input.pointer.k
    public boolean dispatchFinalEventPass(g g0) {
        G g1 = this.d;
        int v = 0;
        if(!g1.isEmpty()) {
            v v1 = this.b;
            if(v1.isAttached()) {
                m m0 = this.f;
                A.checkNotNull(m0);
                N n0 = this.e;
                A.checkNotNull(n0);
                long v2 = n0.getSize-YbymL2g();
                v v3 = v1;
                e e0 = null;
                while(v3 != null) {
                    if(v3 instanceof c1) {
                        ((c1)v3).onPointerEvent-H0pRuoY(m0, PointerEventPass.Final, v2);
                    }
                    else if((v3.getKindSet$ui_release() & 16) != 0 && v3 instanceof androidx.compose.ui.node.m) {
                        v v4 = ((androidx.compose.ui.node.m)v3).getDelegate$ui_release();
                        int v5 = 0;
                        while(v4 != null) {
                            if((v4.getKindSet$ui_release() & 16) != 0) {
                                ++v5;
                                if(v5 == 1) {
                                    v3 = v4;
                                }
                                else {
                                    if(e0 == null) {
                                        e0 = new e(new v[16], 0);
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
                            goto label_34;
                        }
                        continue;
                    }
                label_34:
                    v3 = androidx.compose.ui.node.k.access$pop(e0);
                }
                if(v1.isAttached()) {
                    e e1 = this.getChildren();
                    int v6 = e1.getSize();
                    if(v6 > 0) {
                        Object[] arr_object = e1.getContent();
                        while(true) {
                            ((j)arr_object[v]).dispatchFinalEventPass(g0);
                            ++v;
                            if(v >= v6) {
                                break;
                            }
                        }
                    }
                }
                v = 1;
            }
        }
        this.cleanUpHits(g0);
        g1.clear();
        this.e = null;
        return v != 0;
    }

    @Override  // androidx.compose.ui.input.pointer.k
    public boolean dispatchMainEventPass(G g0, N n0, g g1, boolean z) {
        G g2 = this.d;
        if(!g2.isEmpty()) {
            v v0 = this.b;
            if(v0.isAttached()) {
                m m0 = this.f;
                A.checkNotNull(m0);
                N n1 = this.e;
                A.checkNotNull(n1);
                long v1 = n1.getSize-YbymL2g();
                v v2 = v0;
                e e0 = null;
                while(v2 != null) {
                    if(v2 instanceof c1) {
                        ((c1)v2).onPointerEvent-H0pRuoY(m0, PointerEventPass.Initial, v1);
                    }
                    else if((v2.getKindSet$ui_release() & 16) != 0 && v2 instanceof androidx.compose.ui.node.m) {
                        v v3 = ((androidx.compose.ui.node.m)v2).getDelegate$ui_release();
                        int v4 = 0;
                        while(v3 != null) {
                            if((v3.getKindSet$ui_release() & 16) != 0) {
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
                            goto label_33;
                        }
                        continue;
                    }
                label_33:
                    v2 = androidx.compose.ui.node.k.access$pop(e0);
                }
                if(v0.isAttached()) {
                    e e1 = this.getChildren();
                    int v5 = e1.getSize();
                    if(v5 > 0) {
                        Object[] arr_object = e1.getContent();
                        int v6 = 0;
                        while(true) {
                            j j0 = (j)arr_object[v6];
                            N n2 = this.e;
                            A.checkNotNull(n2);
                            j0.dispatchMainEventPass(g2, n2, g1, z);
                            ++v6;
                            if(v6 >= v5) {
                                break;
                            }
                        }
                    }
                }
                if(v0.isAttached()) {
                    e e2 = null;
                    while(v0 != null) {
                        if(v0 instanceof c1) {
                            ((c1)v0).onPointerEvent-H0pRuoY(m0, PointerEventPass.Main, v1);
                        }
                        else if((v0.getKindSet$ui_release() & 16) != 0 && v0 instanceof androidx.compose.ui.node.m) {
                            v v7 = ((androidx.compose.ui.node.m)v0).getDelegate$ui_release();
                            int v8 = 0;
                            while(v7 != null) {
                                if((v7.getKindSet$ui_release() & 16) != 0) {
                                    ++v8;
                                    if(v8 == 1) {
                                        v0 = v7;
                                    }
                                    else {
                                        if(e2 == null) {
                                            e2 = new e(new v[16], 0);
                                        }
                                        if(v0 != null) {
                                            e2.add(v0);
                                            v0 = null;
                                        }
                                        e2.add(v7);
                                    }
                                }
                                v7 = v7.getChild$ui_release();
                            }
                            if(v8 != 1) {
                                goto label_71;
                            }
                            continue;
                        }
                    label_71:
                        v0 = androidx.compose.ui.node.k.access$pop(e2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final v getModifierNode() {
        return this.b;
    }

    public final b getPointerIds() {
        return this.c;
    }

    public final void markIsIn() {
        this.h = true;
    }

    @Override  // androidx.compose.ui.input.pointer.k
    public void removeInvalidPointerIdsAndChanges(long v, c0 c00) {
        b b0 = this.c;
        if(b0.contains(v) && !c00.contains(this)) {
            b0.remove(v);
            this.d.remove(v);
        }
        e e0 = this.getChildren();
        int v1 = e0.getSize();
        if(v1 > 0) {
            Object[] arr_object = e0.getContent();
            int v2 = 0;
            while(true) {
                ((j)arr_object[v2]).removeInvalidPointerIdsAndChanges(v, c00);
                ++v2;
                if(v2 >= v1) {
                    break;
                }
            }
        }
    }

    @Override
    public String toString() {
        return "Node(pointerInputFilter=" + this.b + ", children=" + this.getChildren() + ", pointerIds=" + this.c + ')';
    }
}

