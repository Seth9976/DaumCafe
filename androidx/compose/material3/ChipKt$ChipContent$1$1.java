package androidx.compose.material3;

import U7.l;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.ui.g;
import androidx.compose.ui.k;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import g0.d;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class ChipKt.ChipContent.1.1 implements n0 {
    public static final ChipKt.ChipContent.1.1 INSTANCE;

    static {
        ChipKt.ChipContent.1.1.INSTANCE = new ChipKt.ChipContent.1.1();  // 初始化器: Ljava/lang/Object;-><init>()V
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
        Object object2;
        N0 n00;
        Object object0;
        int v1 = list0.size();
        for(int v3 = 0; true; ++v3) {
            object0 = null;
            n00 = null;
            if(v3 >= v1) {
                break;
            }
            Object object1 = list0.get(v3);
            if(A.areEqual(P.getLayoutId(((m0)object1)), "leadingIcon")) {
                object0 = object1;
                break;
            }
        }
        N0 n01 = ((m0)object0) == null ? null : ((m0)object0).measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 10, null));
        int v4 = TextFieldImplKt.widthOrZero(n01);
        int v5 = TextFieldImplKt.heightOrZero(n01);
        int v6 = list0.size();
        for(int v7 = 0; true; ++v7) {
            object2 = null;
            if(v7 >= v6) {
                break;
            }
            Object object3 = list0.get(v7);
            if(A.areEqual(P.getLayoutId(((m0)object3)), "trailingIcon")) {
                object2 = object3;
                break;
            }
        }
        if(((m0)object2) != null) {
            n00 = ((m0)object2).measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 10, null));
        }
        int v8 = TextFieldImplKt.widthOrZero(n00);
        int v9 = TextFieldImplKt.heightOrZero(n00);
        int v10 = list0.size();
        for(int v2 = 0; v2 < v10; ++v2) {
            m0 m00 = (m0)list0.get(v2);
            if(A.areEqual(P.getLayoutId(m00), "label")) {
                N0 n02 = m00.measure-BRTryo0(d.offset-NN6Ew-U$default(v, -(v4 + v8), 0, 2, null));
                int v11 = Math.max(v5, Math.max(n02.getHeight(), v9));
                return q0.layout$default(q00, n02.getWidth() + v4 + v8, v11, null, new l(v5, v11, n02, v4, n00, v9) {
                    final int $height;
                    final N0 $labelPlaceable;
                    final int $leadingIconHeight;
                    final N0 $leadingIconPlaceable;
                    final int $leadingIconWidth;
                    final int $trailingIconHeight;
                    final N0 $trailingIconPlaceable;

                    {
                        this.$leadingIconPlaceable = n00;
                        this.$leadingIconHeight = v;
                        this.$height = v1;
                        this.$labelPlaceable = n01;
                        this.$leadingIconWidth = v2;
                        this.$trailingIconPlaceable = n02;
                        this.$trailingIconHeight = v3;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((M0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(M0 m00) {
                        N0 n00 = this.$leadingIconPlaceable;
                        if(n00 != null) {
                            M0.placeRelative$default(m00, n00, 0, ((k)g.Companion.getCenterVertically()).align(this.$leadingIconHeight, this.$height), 0.0f, 4, null);
                        }
                        M0.placeRelative$default(m00, this.$labelPlaceable, this.$leadingIconWidth, 0, 0.0f, 4, null);
                        N0 n01 = this.$trailingIconPlaceable;
                        if(n01 != null) {
                            int v = ((k)g.Companion.getCenterVertically()).align(this.$trailingIconHeight, this.$height);
                            M0.placeRelative$default(m00, n01, this.$labelPlaceable.getWidth() + this.$leadingIconWidth, v, 0.0f, 4, null);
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

