package androidx.compose.material3;

import G.b0;
import U7.l;
import Z7.B;
import androidx.compose.animation.j0;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class SnackbarKt.OneRowSnackbar.2.1 implements n0 {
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
        Object object2;
        N0 n00;
        Object object0;
        int v1 = Math.min(c.getMaxWidth-impl(v), q00.roundToPx-0680j_4(SnackbarKt.access$getContainerMaxWidth$p()));
        int v2 = list0.size();
        for(int v3 = 0; true; ++v3) {
            object0 = null;
            n00 = null;
            if(v3 >= v2) {
                break;
            }
            Object object1 = list0.get(v3);
            if(A.areEqual(P.getLayoutId(((m0)object1)), "action")) {
                object0 = object1;
                break;
            }
        }
        N0 n01 = ((m0)object0) == null ? null : ((m0)object0).measure-BRTryo0(v);
        int v4 = list0.size();
        for(int v5 = 0; true; ++v5) {
            object2 = null;
            if(v5 >= v4) {
                break;
            }
            Object object3 = list0.get(v5);
            if(A.areEqual(P.getLayoutId(((m0)object3)), "dismissAction")) {
                object2 = object3;
                break;
            }
        }
        if(((m0)object2) != null) {
            n00 = ((m0)object2).measure-BRTryo0(v);
        }
        int v6 = n01 == null ? 0 : n01.getWidth();
        int v7 = n01 == null ? 0 : n01.getHeight();
        int v8 = n00 == null ? 0 : n00.getWidth();
        int v9 = n00 == null ? 0 : n00.getHeight();
        int v10 = B.coerceAtLeast(v1 - v6 - v8 - (v8 == 0 ? q00.roundToPx-0680j_4(SnackbarKt.access$getTextEndExtraSpacing$p()) : 0), c.getMinWidth-impl(v));
        int v11 = list0.size();
        for(int v12 = 0; v12 < v11; ++v12) {
            m0 m00 = (m0)list0.get(v12);
            if(A.areEqual(P.getLayoutId(m00), "text")) {
                N0 n02 = m00.measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, v10, 0, 0, 9, null));
                int v13 = n02.get(androidx.compose.ui.layout.c.getFirstBaseline());
                int v14 = n02.get(androidx.compose.ui.layout.c.getLastBaseline());
                if(v13 == v14 || (v13 == 0x80000000 || v14 == 0x80000000)) {
                    int v15 = Math.max(q00.roundToPx-0680j_4(b0.INSTANCE.getSingleLineContainerHeight-D9Ej5fM()), Math.max(v7, v9));
                    int v16 = j0.g(n02, v15, 2);
                    if(n01 != null) {
                        int v17 = n01.get(androidx.compose.ui.layout.c.getFirstBaseline());
                        if(v17 != 0x80000000) {
                            int v18 = v13 + v16 - v17;
                            return n00 == null ? q0.layout$default(q00, v1, v15, null, new l(v16, null, v1 - v8, 0, n01, v1 - v8 - v6, v18) {
                                final int $actionButtonPlaceX;
                                final int $actionButtonPlaceY;
                                final N0 $actionButtonPlaceable;
                                final int $dismissButtonPlaceX;
                                final int $dismissButtonPlaceY;
                                final N0 $dismissButtonPlaceable;
                                final int $textPlaceY;
                                final N0 $textPlaceable;

                                {
                                    this.$textPlaceable = n00;
                                    this.$textPlaceY = v;
                                    this.$dismissButtonPlaceable = n01;
                                    this.$dismissButtonPlaceX = v1;
                                    this.$dismissButtonPlaceY = v2;
                                    this.$actionButtonPlaceable = n02;
                                    this.$actionButtonPlaceX = v3;
                                    this.$actionButtonPlaceY = v4;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((M0)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(M0 m00) {
                                    M0.placeRelative$default(m00, this.$textPlaceable, 0, this.$textPlaceY, 0.0f, 4, null);
                                    N0 n00 = this.$dismissButtonPlaceable;
                                    if(n00 != null) {
                                        M0.placeRelative$default(m00, n00, this.$dismissButtonPlaceX, this.$dismissButtonPlaceY, 0.0f, 4, null);
                                    }
                                    N0 n01 = this.$actionButtonPlaceable;
                                    if(n01 != null) {
                                        M0.placeRelative$default(m00, n01, this.$actionButtonPlaceX, this.$actionButtonPlaceY, 0.0f, 4, null);
                                    }
                                }
                            }, 4, null) : q0.layout$default(q00, v1, v15, null, new l(v16, n00, v1 - v8, j0.g(n00, v15, 2), n01, v1 - v8 - v6, v18) {
                                final int $actionButtonPlaceX;
                                final int $actionButtonPlaceY;
                                final N0 $actionButtonPlaceable;
                                final int $dismissButtonPlaceX;
                                final int $dismissButtonPlaceY;
                                final N0 $dismissButtonPlaceable;
                                final int $textPlaceY;
                                final N0 $textPlaceable;

                                {
                                    this.$textPlaceable = n00;
                                    this.$textPlaceY = v;
                                    this.$dismissButtonPlaceable = n01;
                                    this.$dismissButtonPlaceX = v1;
                                    this.$dismissButtonPlaceY = v2;
                                    this.$actionButtonPlaceable = n02;
                                    this.$actionButtonPlaceX = v3;
                                    this.$actionButtonPlaceY = v4;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((M0)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(M0 m00) {
                                    M0.placeRelative$default(m00, this.$textPlaceable, 0, this.$textPlaceY, 0.0f, 4, null);
                                    N0 n00 = this.$dismissButtonPlaceable;
                                    if(n00 != null) {
                                        M0.placeRelative$default(m00, n00, this.$dismissButtonPlaceX, this.$dismissButtonPlaceY, 0.0f, 4, null);
                                    }
                                    N0 n01 = this.$actionButtonPlaceable;
                                    if(n01 != null) {
                                        M0.placeRelative$default(m00, n01, this.$actionButtonPlaceX, this.$actionButtonPlaceY, 0.0f, 4, null);
                                    }
                                }
                            }, 4, null);
                        }
                    }
                    return n00 == null ? q0.layout$default(q00, v1, v15, null, new l(v16, null, v1 - v8, 0, n01, v1 - v8 - v6, 0) {
                        final int $actionButtonPlaceX;
                        final int $actionButtonPlaceY;
                        final N0 $actionButtonPlaceable;
                        final int $dismissButtonPlaceX;
                        final int $dismissButtonPlaceY;
                        final N0 $dismissButtonPlaceable;
                        final int $textPlaceY;
                        final N0 $textPlaceable;

                        {
                            this.$textPlaceable = n00;
                            this.$textPlaceY = v;
                            this.$dismissButtonPlaceable = n01;
                            this.$dismissButtonPlaceX = v1;
                            this.$dismissButtonPlaceY = v2;
                            this.$actionButtonPlaceable = n02;
                            this.$actionButtonPlaceX = v3;
                            this.$actionButtonPlaceY = v4;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((M0)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(M0 m00) {
                            M0.placeRelative$default(m00, this.$textPlaceable, 0, this.$textPlaceY, 0.0f, 4, null);
                            N0 n00 = this.$dismissButtonPlaceable;
                            if(n00 != null) {
                                M0.placeRelative$default(m00, n00, this.$dismissButtonPlaceX, this.$dismissButtonPlaceY, 0.0f, 4, null);
                            }
                            N0 n01 = this.$actionButtonPlaceable;
                            if(n01 != null) {
                                M0.placeRelative$default(m00, n01, this.$actionButtonPlaceX, this.$actionButtonPlaceY, 0.0f, 4, null);
                            }
                        }
                    }, 4, null) : q0.layout$default(q00, v1, v15, null, new l(v16, n00, v1 - v8, j0.g(n00, v15, 2), n01, v1 - v8 - v6, 0) {
                        final int $actionButtonPlaceX;
                        final int $actionButtonPlaceY;
                        final N0 $actionButtonPlaceable;
                        final int $dismissButtonPlaceX;
                        final int $dismissButtonPlaceY;
                        final N0 $dismissButtonPlaceable;
                        final int $textPlaceY;
                        final N0 $textPlaceable;

                        {
                            this.$textPlaceable = n00;
                            this.$textPlaceY = v;
                            this.$dismissButtonPlaceable = n01;
                            this.$dismissButtonPlaceX = v1;
                            this.$dismissButtonPlaceY = v2;
                            this.$actionButtonPlaceable = n02;
                            this.$actionButtonPlaceX = v3;
                            this.$actionButtonPlaceY = v4;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((M0)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(M0 m00) {
                            M0.placeRelative$default(m00, this.$textPlaceable, 0, this.$textPlaceY, 0.0f, 4, null);
                            N0 n00 = this.$dismissButtonPlaceable;
                            if(n00 != null) {
                                M0.placeRelative$default(m00, n00, this.$dismissButtonPlaceX, this.$dismissButtonPlaceY, 0.0f, 4, null);
                            }
                            N0 n01 = this.$actionButtonPlaceable;
                            if(n01 != null) {
                                M0.placeRelative$default(m00, n01, this.$actionButtonPlaceX, this.$actionButtonPlaceY, 0.0f, 4, null);
                            }
                        }
                    }, 4, null);
                }
                int v19 = q00.roundToPx-0680j_4(SnackbarKt.access$getHeightToFirstLine$p()) - v13;
                int v20 = Math.max(q00.roundToPx-0680j_4(b0.INSTANCE.getTwoLinesContainerHeight-D9Ej5fM()), n02.getHeight() + v19);
                int v21 = n01 == null ? 0 : j0.g(n01, v20, 2);
                return n00 == null ? q0.layout$default(q00, v1, v20, null, new l(v19, null, v1 - v8, 0, n01, v1 - v8 - v6, v21) {
                    final int $actionButtonPlaceX;
                    final int $actionButtonPlaceY;
                    final N0 $actionButtonPlaceable;
                    final int $dismissButtonPlaceX;
                    final int $dismissButtonPlaceY;
                    final N0 $dismissButtonPlaceable;
                    final int $textPlaceY;
                    final N0 $textPlaceable;

                    {
                        this.$textPlaceable = n00;
                        this.$textPlaceY = v;
                        this.$dismissButtonPlaceable = n01;
                        this.$dismissButtonPlaceX = v1;
                        this.$dismissButtonPlaceY = v2;
                        this.$actionButtonPlaceable = n02;
                        this.$actionButtonPlaceX = v3;
                        this.$actionButtonPlaceY = v4;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((M0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(M0 m00) {
                        M0.placeRelative$default(m00, this.$textPlaceable, 0, this.$textPlaceY, 0.0f, 4, null);
                        N0 n00 = this.$dismissButtonPlaceable;
                        if(n00 != null) {
                            M0.placeRelative$default(m00, n00, this.$dismissButtonPlaceX, this.$dismissButtonPlaceY, 0.0f, 4, null);
                        }
                        N0 n01 = this.$actionButtonPlaceable;
                        if(n01 != null) {
                            M0.placeRelative$default(m00, n01, this.$actionButtonPlaceX, this.$actionButtonPlaceY, 0.0f, 4, null);
                        }
                    }
                }, 4, null) : q0.layout$default(q00, v1, v20, null, new l(v19, n00, v1 - v8, j0.g(n00, v20, 2), n01, v1 - v8 - v6, v21) {
                    final int $actionButtonPlaceX;
                    final int $actionButtonPlaceY;
                    final N0 $actionButtonPlaceable;
                    final int $dismissButtonPlaceX;
                    final int $dismissButtonPlaceY;
                    final N0 $dismissButtonPlaceable;
                    final int $textPlaceY;
                    final N0 $textPlaceable;

                    {
                        this.$textPlaceable = n00;
                        this.$textPlaceY = v;
                        this.$dismissButtonPlaceable = n01;
                        this.$dismissButtonPlaceX = v1;
                        this.$dismissButtonPlaceY = v2;
                        this.$actionButtonPlaceable = n02;
                        this.$actionButtonPlaceX = v3;
                        this.$actionButtonPlaceY = v4;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((M0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(M0 m00) {
                        M0.placeRelative$default(m00, this.$textPlaceable, 0, this.$textPlaceY, 0.0f, 4, null);
                        N0 n00 = this.$dismissButtonPlaceable;
                        if(n00 != null) {
                            M0.placeRelative$default(m00, n00, this.$dismissButtonPlaceX, this.$dismissButtonPlaceY, 0.0f, 4, null);
                        }
                        N0 n01 = this.$actionButtonPlaceable;
                        if(n01 != null) {
                            M0.placeRelative$default(m00, n01, this.$actionButtonPlaceX, this.$actionButtonPlaceY, 0.0f, 4, null);
                        }
                    }
                }, 4, null);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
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

