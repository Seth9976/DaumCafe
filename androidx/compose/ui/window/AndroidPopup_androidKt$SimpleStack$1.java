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
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

public final class AndroidPopup_androidKt.SimpleStack.1 implements n0 {
    public static final AndroidPopup_androidKt.SimpleStack.1 INSTANCE;

    static {
        AndroidPopup_androidKt.SimpleStack.1.INSTANCE = new AndroidPopup_androidKt.SimpleStack.1();
    }

    public AndroidPopup_androidKt.SimpleStack.1() {
        super();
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
        switch(list0.size()) {
            case 0: {
                return q0.layout$default(q00, 0, 0, null, androidx.compose.ui.window.AndroidPopup_androidKt.SimpleStack.1.1.INSTANCE, 4, null);
            }
            case 1: {
                N0 n01 = ((m0)list0.get(0)).measure-BRTryo0(v);
                return q0.layout$default(q00, n01.getWidth(), n01.getHeight(), null, new l() {
                    final N0 $p;

                    {
                        this.$p = n00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((M0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(M0 m00) {
                        M0.placeRelative$default(m00, this.$p, 0, 0, 0.0f, 4, null);
                    }
                }, 4, null);
            }
            default: {
                ArrayList arrayList0 = new ArrayList(list0.size());
                int v2 = list0.size();
                for(int v3 = 0; v3 < v2; v3 = e.d(((m0)list0.get(v3)), v, arrayList0, v3, 1)) {
                }
                int v4 = h0.getLastIndex(arrayList0);
                if(v4 >= 0) {
                    int v5 = 0;
                    int v6 = 0;
                    for(int v1 = 0; true; ++v1) {
                        N0 n00 = (N0)arrayList0.get(v1);
                        v5 = Math.max(v5, n00.getWidth());
                        v6 = Math.max(v6, n00.getHeight());
                        if(v1 == v4) {
                            break;
                        }
                    }
                    return q0.layout$default(q00, v5, v6, null, new l() {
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
                            int v = h0.getLastIndex(this.$placeables);
                            if(v >= 0) {
                                for(int v1 = 0; true; ++v1) {
                                    M0.placeRelative$default(m00, ((N0)this.$placeables.get(v1)), 0, 0, 0.0f, 4, null);
                                    if(v1 == v) {
                                        break;
                                    }
                                }
                            }
                        }
                    }, 4, null);
                }
                return q0.layout$default(q00, 0, 0, null, new l() {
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
                        int v = h0.getLastIndex(this.$placeables);
                        if(v >= 0) {
                            for(int v1 = 0; true; ++v1) {
                                M0.placeRelative$default(m00, ((N0)this.$placeables.get(v1)), 0, 0, 0.0f, 4, null);
                                if(v1 == v) {
                                    break;
                                }
                            }
                        }
                    }
                }, 4, null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.compose.ui.window.AndroidPopup_androidKt.SimpleStack.1.1 extends Lambda implements l {
            public static final androidx.compose.ui.window.AndroidPopup_androidKt.SimpleStack.1.1 INSTANCE;

            static {
                androidx.compose.ui.window.AndroidPopup_androidKt.SimpleStack.1.1.INSTANCE = new androidx.compose.ui.window.AndroidPopup_androidKt.SimpleStack.1.1();
            }

            public androidx.compose.ui.window.AndroidPopup_androidKt.SimpleStack.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
            }
        }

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

