package androidx.compose.material3;

import U7.p;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.layout.w0;
import g0.c;
import g0.d;
import g0.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final class ListItemMeasurePolicy implements w0 {
    public ListItemMeasurePolicy() {
        super();
    }

    public static int a(K k0, List list0, int v, p p0) {
        int v4;
        int v3;
        int v1 = 0;
        List list1 = (List)list0.get(0);
        boolean z = true;
        List list2 = (List)list0.get(1);
        List list3 = (List)list0.get(2);
        List list4 = (List)list0.get(3);
        List list5 = (List)list0.get(4);
        int v2 = ListItemKt.access$subtractConstraintSafely(v, k0.roundToPx-0680j_4(ListItemKt.getListItemEndPadding() + ListItemKt.getListItemStartPadding()));
        J j0 = (J)s0.firstOrNull(list4);
        if(j0 == null) {
            v3 = 0;
        }
        else {
            v3 = ((Number)p0.invoke(j0, v2)).intValue();
            v2 = ListItemKt.access$subtractConstraintSafely(v2, j0.maxIntrinsicWidth(0x7FFFFFFF));
        }
        J j1 = (J)s0.firstOrNull(list5);
        if(j1 == null) {
            v4 = 0;
        }
        else {
            v4 = ((Number)p0.invoke(j1, v2)).intValue();
            v2 = ListItemKt.access$subtractConstraintSafely(v2, j1.maxIntrinsicWidth(0x7FFFFFFF));
        }
        J j2 = (J)s0.firstOrNull(list2);
        int v5 = j2 == null ? 0 : ((Number)p0.invoke(j2, v2)).intValue();
        J j3 = (J)s0.firstOrNull(list3);
        int v6 = j3 == null ? 0 : ((Number)p0.invoke(j3, v2)).intValue();
        boolean z1 = ListItemKt.access$isSupportingMultilineHeuristic(k0, v6);
        S0 s00 = T0.Companion;
        if(v6 <= 0) {
            z = false;
        }
        int v7 = s00.invoke-Z-LSjz4$material3_release(v5 > 0, z, z1);
        J j4 = (J)s0.firstOrNull(list1);
        if(j4 != null) {
            v1 = ((Number)p0.invoke(j4, v)).intValue();
        }
        return ListItemKt.access$calculateHeight-N4Jib3Y(k0, v3, v4, v1, v5, v6, v7, k0.roundToPx-0680j_4(j.constructor-impl(ListItemKt.access$verticalPadding-yh95HIg(v7) * 2.0f)), d.Constraints$default(0, 0, 0, 0, 15, null));
    }

    public static int b(K k0, List list0, int v, p p0) {
        int v1 = 0;
        List list1 = (List)list0.get(0);
        List list2 = (List)list0.get(1);
        List list3 = (List)list0.get(2);
        List list4 = (List)list0.get(3);
        List list5 = (List)list0.get(4);
        J j0 = (J)s0.firstOrNull(list4);
        int v2 = j0 == null ? 0 : ((Number)p0.invoke(j0, v)).intValue();
        J j1 = (J)s0.firstOrNull(list5);
        int v3 = j1 == null ? 0 : ((Number)p0.invoke(j1, v)).intValue();
        J j2 = (J)s0.firstOrNull(list1);
        int v4 = j2 == null ? 0 : ((Number)p0.invoke(j2, v)).intValue();
        J j3 = (J)s0.firstOrNull(list2);
        int v5 = j3 == null ? 0 : ((Number)p0.invoke(j3, v)).intValue();
        J j4 = (J)s0.firstOrNull(list3);
        if(j4 != null) {
            v1 = ((Number)p0.invoke(j4, v)).intValue();
        }
        return ListItemKt.access$calculateWidth-yeHjK3Y(k0, v2, v3, v4, v5, v1, k0.roundToPx-0680j_4(ListItemKt.getListItemEndPadding() + ListItemKt.getListItemStartPadding()), d.Constraints$default(0, 0, 0, 0, 15, null));
    }

    @Override  // androidx.compose.ui.layout.w0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return ListItemMeasurePolicy.a(k0, list0, v, androidx.compose.material3.ListItemMeasurePolicy.maxIntrinsicHeight.1.INSTANCE);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.ListItemMeasurePolicy.maxIntrinsicHeight.1 extends FunctionReferenceImpl implements p {
            public static final androidx.compose.material3.ListItemMeasurePolicy.maxIntrinsicHeight.1 INSTANCE;

            static {
                androidx.compose.material3.ListItemMeasurePolicy.maxIntrinsicHeight.1.INSTANCE = new androidx.compose.material3.ListItemMeasurePolicy.maxIntrinsicHeight.1();
            }

            public androidx.compose.material3.ListItemMeasurePolicy.maxIntrinsicHeight.1() {
                super(2, J.class, "maxIntrinsicHeight", "maxIntrinsicHeight(I)I", 0);
            }

            public final Integer invoke(J j0, int v) {
                return j0.maxIntrinsicHeight(v);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((J)object0), ((Number)object1).intValue());
            }
        }

    }

    @Override  // androidx.compose.ui.layout.w0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return ListItemMeasurePolicy.b(k0, list0, v, androidx.compose.material3.ListItemMeasurePolicy.maxIntrinsicWidth.1.INSTANCE);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.ListItemMeasurePolicy.maxIntrinsicWidth.1 extends FunctionReferenceImpl implements p {
            public static final androidx.compose.material3.ListItemMeasurePolicy.maxIntrinsicWidth.1 INSTANCE;

            static {
                androidx.compose.material3.ListItemMeasurePolicy.maxIntrinsicWidth.1.INSTANCE = new androidx.compose.material3.ListItemMeasurePolicy.maxIntrinsicWidth.1();
            }

            public androidx.compose.material3.ListItemMeasurePolicy.maxIntrinsicWidth.1() {
                super(2, J.class, "maxIntrinsicWidth", "maxIntrinsicWidth(I)I", 0);
            }

            public final Integer invoke(J j0, int v) {
                return j0.maxIntrinsicWidth(v);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((J)object0), ((Number)object1).intValue());
            }
        }

    }

    @Override  // androidx.compose.ui.layout.w0
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        List list1 = (List)list0.get(0);
        boolean z = true;
        List list2 = (List)list0.get(1);
        List list3 = (List)list0.get(2);
        List list4 = (List)list0.get(3);
        List list5 = (List)list0.get(4);
        long v1 = c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 10, null);
        float f = ListItemKt.getListItemStartPadding();
        float f1 = ListItemKt.getListItemEndPadding();
        int v2 = q00.roundToPx-0680j_4(f + f1);
        m0 m00 = (m0)s0.firstOrNull(list4);
        int v3 = m00 == null ? 0 : m00.minIntrinsicWidth(c.getMaxHeight-impl(v));
        m0 m01 = (m0)s0.firstOrNull(list5);
        int v4 = ListItemKt.access$subtractConstraintSafely(c.getMaxWidth-impl(v1), v3 + (m01 == null ? 0 : m01.minIntrinsicWidth(c.getMaxHeight-impl(v))) + v2);
        m0 m02 = (m0)s0.firstOrNull(list3);
        boolean z1 = ListItemKt.access$isSupportingMultilineHeuristic(q00, (m02 == null ? 0 : m02.minIntrinsicHeight(v4)));
        S0 s00 = T0.Companion;
        boolean z2 = s0.firstOrNull(list2) != null;
        if(s0.firstOrNull(list3) == null) {
            z = false;
        }
        long v5 = d.offset-NN6Ew-U(v1, -v2, -q00.roundToPx-0680j_4(j.constructor-impl(ListItemKt.access$verticalPadding-yh95HIg(s00.invoke-Z-LSjz4$material3_release(z2, z, z1)) * 2.0f)));
        m0 m03 = (m0)s0.firstOrNull(list4);
        N0 n00 = m03 == null ? null : m03.measure-BRTryo0(v5);
        int v6 = TextFieldImplKt.widthOrZero(n00);
        m0 m04 = (m0)s0.firstOrNull(list5);
        N0 n01 = m04 == null ? null : m04.measure-BRTryo0(d.offset-NN6Ew-U$default(v5, -v6, 0, 2, null));
        int v7 = TextFieldImplKt.widthOrZero(n01) + v6;
        m0 m05 = (m0)s0.firstOrNull(list1);
        N0 n02 = m05 == null ? null : m05.measure-BRTryo0(d.offset-NN6Ew-U$default(v5, -v7, 0, 2, null));
        int v8 = TextFieldImplKt.heightOrZero(n02);
        m0 m06 = (m0)s0.firstOrNull(list3);
        N0 n03 = m06 == null ? null : m06.measure-BRTryo0(d.offset-NN6Ew-U(v5, -v7, -v8));
        int v9 = TextFieldImplKt.heightOrZero(n03);
        boolean z3 = n03 != null && n03.get(androidx.compose.ui.layout.c.getFirstBaseline()) != n03.get(androidx.compose.ui.layout.c.getLastBaseline());
        m0 m07 = (m0)s0.firstOrNull(list2);
        N0 n04 = m07 == null ? null : m07.measure-BRTryo0(d.offset-NN6Ew-U(v5, -v7, -(v9 + v8)));
        int v10 = s00.invoke-Z-LSjz4$material3_release(n04 != null, n03 != null, z3);
        float f2 = ListItemKt.access$verticalPadding-yh95HIg(v10);
        return ListItemKt.access$place(q00, ListItemKt.access$calculateWidth-yeHjK3Y(q00, TextFieldImplKt.widthOrZero(n00), TextFieldImplKt.widthOrZero(n01), TextFieldImplKt.widthOrZero(n02), TextFieldImplKt.widthOrZero(n04), TextFieldImplKt.widthOrZero(n03), v2, v), ListItemKt.access$calculateHeight-N4Jib3Y(q00, TextFieldImplKt.heightOrZero(n00), TextFieldImplKt.heightOrZero(n01), TextFieldImplKt.heightOrZero(n02), TextFieldImplKt.heightOrZero(n04), TextFieldImplKt.heightOrZero(n03), v10, q00.roundToPx-0680j_4(2.0f * f2), v), n00, n01, n02, n04, n03, T0.equals-impl0(v10, s00.getThreeLine-AlXitO8()), q00.roundToPx-0680j_4(f), q00.roundToPx-0680j_4(f1), q00.roundToPx-0680j_4(f2));
    }

    @Override  // androidx.compose.ui.layout.w0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return ListItemMeasurePolicy.a(k0, list0, v, androidx.compose.material3.ListItemMeasurePolicy.minIntrinsicHeight.1.INSTANCE);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.ListItemMeasurePolicy.minIntrinsicHeight.1 extends FunctionReferenceImpl implements p {
            public static final androidx.compose.material3.ListItemMeasurePolicy.minIntrinsicHeight.1 INSTANCE;

            static {
                androidx.compose.material3.ListItemMeasurePolicy.minIntrinsicHeight.1.INSTANCE = new androidx.compose.material3.ListItemMeasurePolicy.minIntrinsicHeight.1();
            }

            public androidx.compose.material3.ListItemMeasurePolicy.minIntrinsicHeight.1() {
                super(2, J.class, "minIntrinsicHeight", "minIntrinsicHeight(I)I", 0);
            }

            public final Integer invoke(J j0, int v) {
                return j0.minIntrinsicHeight(v);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((J)object0), ((Number)object1).intValue());
            }
        }

    }

    @Override  // androidx.compose.ui.layout.w0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return ListItemMeasurePolicy.b(k0, list0, v, androidx.compose.material3.ListItemMeasurePolicy.minIntrinsicWidth.1.INSTANCE);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.ListItemMeasurePolicy.minIntrinsicWidth.1 extends FunctionReferenceImpl implements p {
            public static final androidx.compose.material3.ListItemMeasurePolicy.minIntrinsicWidth.1 INSTANCE;

            static {
                androidx.compose.material3.ListItemMeasurePolicy.minIntrinsicWidth.1.INSTANCE = new androidx.compose.material3.ListItemMeasurePolicy.minIntrinsicWidth.1();
            }

            public androidx.compose.material3.ListItemMeasurePolicy.minIntrinsicWidth.1() {
                super(2, J.class, "minIntrinsicWidth", "minIntrinsicWidth(I)I", 0);
            }

            public final Integer invoke(J j0, int v) {
                return j0.minIntrinsicWidth(v);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((J)object0), ((Number)object1).intValue());
            }
        }

    }
}

