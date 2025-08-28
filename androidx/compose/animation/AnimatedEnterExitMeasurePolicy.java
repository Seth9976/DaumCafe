package androidx.compose.animation;

import B.e;
import U7.l;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.A;
import g0.B;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;

public final class AnimatedEnterExitMeasurePolicy implements n0 {
    public final j a;
    public boolean b;

    public AnimatedEnterExitMeasurePolicy(j j0) {
        super();
        this.a = j0;
    }

    public final boolean getHasLookaheadOccurred() {
        return this.b;
    }

    public final j getScope() {
        return this.a;
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        if(list0.isEmpty()) {
            throw new NullPointerException();
        }
        Integer integer0 = ((J)list0.get(0)).maxIntrinsicHeight(v);
        int v1 = h0.getLastIndex(list0);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                Integer integer1 = ((J)list0.get(v2)).maxIntrinsicHeight(v);
                if(integer1.compareTo(integer0) > 0) {
                    integer0 = integer1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return integer0 == null ? 0 : ((int)integer0);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        if(list0.isEmpty()) {
            throw new NullPointerException();
        }
        Integer integer0 = ((J)list0.get(0)).maxIntrinsicWidth(v);
        int v1 = h0.getLastIndex(list0);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                Integer integer1 = ((J)list0.get(v2)).maxIntrinsicWidth(v);
                if(integer1.compareTo(integer0) > 0) {
                    integer0 = integer1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return integer0 == null ? 0 : ((int)integer0);
    }

    @Override  // androidx.compose.ui.layout.n0
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        Object object1;
        Object object0;
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v1 = list0.size();
        int v2 = 0;
        for(int v3 = 0; true; v3 = e.d(((m0)list0.get(v3)), v, arrayList0, v3, 1)) {
            object0 = null;
            if(v3 >= v1) {
                break;
            }
        }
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
        int v8 = ((N0)object1) == null ? 0 : ((N0)object1).getWidth();
        if(!arrayList0.isEmpty()) {
            Object object3 = arrayList0.get(0);
            int v9 = ((N0)object3).getHeight();
            int v10 = h0.getLastIndex(arrayList0);
            if(1 <= v10) {
                for(int v11 = 1; true; ++v11) {
                    Object object4 = arrayList0.get(v11);
                    int v12 = ((N0)object4).getHeight();
                    if(v9 < v12) {
                        object3 = object4;
                        v9 = v12;
                    }
                    if(v11 == v10) {
                        break;
                    }
                }
            }
            object0 = object3;
        }
        if(((N0)object0) != null) {
            v2 = ((N0)object0).getHeight();
        }
        j j0 = this.a;
        if(q00.isLookingAhead()) {
            this.b = true;
            j0.getTargetSize$animation_release().setValue(A.box-impl(B.IntSize(v8, v2)));
            return q0.layout$default(q00, v8, v2, null, new l() {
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
                        M0.place$default(m00, ((N0)list0.get(v1)), 0, 0, 0.0f, 4, null);
                    }
                }
            }, 4, null);
        }
        if(!this.b) {
            j0.getTargetSize$animation_release().setValue(A.box-impl(B.IntSize(v8, v2)));
        }
        return q0.layout$default(q00, v8, v2, null, new l() {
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
                    M0.place$default(m00, ((N0)list0.get(v1)), 0, 0, 0.0f, 4, null);
                }
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        if(list0.isEmpty()) {
            throw new NullPointerException();
        }
        Integer integer0 = ((J)list0.get(0)).minIntrinsicHeight(v);
        int v1 = h0.getLastIndex(list0);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                Integer integer1 = ((J)list0.get(v2)).minIntrinsicHeight(v);
                if(integer1.compareTo(integer0) > 0) {
                    integer0 = integer1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return integer0 == null ? 0 : ((int)integer0);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        if(list0.isEmpty()) {
            throw new NullPointerException();
        }
        Integer integer0 = ((J)list0.get(0)).minIntrinsicWidth(v);
        int v1 = h0.getLastIndex(list0);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                Integer integer1 = ((J)list0.get(v2)).minIntrinsicWidth(v);
                if(integer1.compareTo(integer0) > 0) {
                    integer0 = integer1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return integer0 == null ? 0 : ((int)integer0);
    }

    public final void setHasLookaheadOccurred(boolean z) {
        this.b = z;
    }
}

