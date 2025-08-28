package androidx.compose.ui.window;

import B.e;
import U7.l;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;

public final class AndroidDialog_androidKt.DialogLayout.1 implements n0 {
    public static final AndroidDialog_androidKt.DialogLayout.1 INSTANCE;

    static {
        AndroidDialog_androidKt.DialogLayout.1.INSTANCE = new AndroidDialog_androidKt.DialogLayout.1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.maxIntrinsicWidth(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public final o0 measure-3p2s80s(q0 q00, List list0, long v) {
        Object object1;
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; v2 = e.d(((m0)list0.get(v2)), v, arrayList0, v2, 1)) {
        }
        Object object0 = null;
        if(arrayList0.isEmpty()) {
            object1 = null;
        }
        else {
            object1 = arrayList0.get(0);
            int v4 = ((N0)object1).getWidth();
            int v5 = h0.getLastIndex(arrayList0);
            if(1 <= v5) {
                for(int v6 = 1; true; ++v6) {
                    Object object2 = arrayList0.get(v6);
                    int v7 = ((N0)object2).getWidth();
                    if(v4 < v7) {
                        object1 = object2;
                        v4 = v7;
                    }
                    if(v6 == v5) {
                        break;
                    }
                }
            }
        }
        int v8 = ((N0)object1) == null ? c.getMinWidth-impl(v) : ((N0)object1).getWidth();
        if(!arrayList0.isEmpty()) {
            Object object3 = arrayList0.get(0);
            int v9 = ((N0)object3).getHeight();
            int v10 = h0.getLastIndex(arrayList0);
            if(1 <= v10) {
                for(int v3 = 1; true; ++v3) {
                    Object object4 = arrayList0.get(v3);
                    int v11 = ((N0)object4).getHeight();
                    if(v9 < v11) {
                        object3 = object4;
                        v9 = v11;
                    }
                    if(v3 == v10) {
                        break;
                    }
                }
            }
            object0 = object3;
        }
        return ((N0)object0) == null ? q0.layout$default(q00, v8, c.getMinHeight-impl(v), null, new l() {
            final List $placeables;

            {
                this.$placeables = list0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = this.$placeables;
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    M0.placeRelative$default(m00, ((N0)list0.get(v1)), 0, 0, 0.0f, 4, null);
                }
            }
        }, 4, null) : q0.layout$default(q00, v8, ((N0)object0).getHeight(), null, new l() {
            final List $placeables;

            {
                this.$placeables = list0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = this.$placeables;
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    M0.placeRelative$default(m00, ((N0)list0.get(v1)), 0, 0, 0.0f, 4, null);
                }
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.minIntrinsicWidth(k0, list0, v);
    }
}

