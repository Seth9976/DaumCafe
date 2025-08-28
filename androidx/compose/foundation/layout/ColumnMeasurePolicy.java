package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import java.util.List;
import kotlin.L;

public final class ColumnMeasurePolicy implements T0, n0 {
    public static final int $stable;
    public final A a;
    public final e b;

    public ColumnMeasurePolicy(A a0, e e0) {
        super();
        this.a = a0;
        this.b = e0;
    }

    public static final int access$getCrossAxisPosition(ColumnMeasurePolicy columnMeasurePolicy0, N0 n00, V0 v00, int v, int v1, LayoutDirection layoutDirection0) {
        columnMeasurePolicy0.getClass();
        c0 c00 = v00 == null ? null : v00.getCrossAxisAlignment();
        return c00 == null ? columnMeasurePolicy0.b.align(0, v - n00.getWidth(), layoutDirection0) : c00.align$foundation_layout_release(v - n00.getWidth(), layoutDirection0, n00, v1);
    }

    public final ColumnMeasurePolicy copy(A a0, e e0) {
        return new ColumnMeasurePolicy(a0, e0);
    }

    public static ColumnMeasurePolicy copy$default(ColumnMeasurePolicy columnMeasurePolicy0, A a0, e e0, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = columnMeasurePolicy0.a;
        }
        if((v & 2) != 0) {
            e0 = columnMeasurePolicy0.b;
        }
        return columnMeasurePolicy0.copy(a0, e0);
    }

    @Override  // androidx.compose.foundation.layout.T0
    public long createConstraints-xF2OJ5Q(int v, int v1, int v2, int v3, boolean z) {
        return F.createColumnConstraints(z, v, v1, v2, v3);
    }

    @Override  // androidx.compose.foundation.layout.T0
    public int crossAxisSize(N0 n00) {
        return n00.getWidth();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ColumnMeasurePolicy)) {
            return false;
        }
        return kotlin.jvm.internal.A.areEqual(this.a, ((ColumnMeasurePolicy)object0).a) ? kotlin.jvm.internal.A.areEqual(this.b, ((ColumnMeasurePolicy)object0).b) : false;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override  // androidx.compose.foundation.layout.T0
    public int mainAxisSize(N0 n00) {
        return n00.getHeight();
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        int v1 = k0.roundToPx-0680j_4(this.a.getSpacing-D9Ej5fM());
        return J0.INSTANCE.VerticalMaxHeight(list0, v, v1);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        int v1 = k0.roundToPx-0680j_4(this.a.getSpacing-D9Ej5fM());
        return J0.INSTANCE.VerticalMaxWidth(list0, v, v1);
    }

    @Override  // androidx.compose.ui.layout.n0
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        return U0.measure$default(this, c.getMinHeight-impl(v), c.getMinWidth-impl(v), c.getMaxHeight-impl(v), c.getMaxWidth-impl(v), q00.roundToPx-0680j_4(this.a.getSpacing-D9Ej5fM()), q00, list0, new N0[list0.size()], 0, list0.size(), null, 0, 0xC00, null);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        int v1 = k0.roundToPx-0680j_4(this.a.getSpacing-D9Ej5fM());
        return J0.INSTANCE.VerticalMinHeight(list0, v, v1);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        int v1 = k0.roundToPx-0680j_4(this.a.getSpacing-D9Ej5fM());
        return J0.INSTANCE.VerticalMinWidth(list0, v, v1);
    }

    @Override  // androidx.compose.foundation.layout.T0
    public o0 placeHelper(N0[] arr_n0, q0 q00, int v, int[] arr_v, int v1, int v2, int[] arr_v1, int v3, int v4, int v5) {
        return q0.layout$default(q00, v2, v1, null, new l(this, v2, v, q00, arr_v) {
            final int $beforeCrossAxisAlignmentLine;
            final int $crossAxisLayoutSize;
            final int[] $mainAxisPositions;
            final q0 $measureScope;
            final N0[] $placeables;

            {
                this.$placeables = arr_n0;
                ColumnMeasurePolicy.this = columnMeasurePolicy0;
                this.$crossAxisLayoutSize = v;
                this.$beforeCrossAxisAlignmentLine = v1;
                this.$measureScope = q00;
                this.$mainAxisPositions = arr_v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                N0[] arr_n0 = this.$placeables;
                ColumnMeasurePolicy columnMeasurePolicy0 = ColumnMeasurePolicy.this;
                int v = this.$crossAxisLayoutSize;
                int v1 = this.$beforeCrossAxisAlignmentLine;
                q0 q00 = this.$measureScope;
                int[] arr_v = this.$mainAxisPositions;
                int v2 = 0;
                for(int v3 = 0; v2 < arr_n0.length; ++v3) {
                    N0 n00 = arr_n0[v2];
                    kotlin.jvm.internal.A.checkNotNull(n00);
                    M0.place$default(m00, n00, ColumnMeasurePolicy.access$getCrossAxisPosition(columnMeasurePolicy0, n00, S0.getRowColumnParentData(n00), v, v1, q00.getLayoutDirection()), arr_v[v3], 0.0f, 4, null);
                    ++v2;
                }
            }
        }, 4, null);
    }

    @Override  // androidx.compose.foundation.layout.T0
    public void populateMainAxisPositions(int v, int[] arr_v, int[] arr_v1, q0 q00) {
        this.a.arrange(q00, v, arr_v, arr_v1);
    }

    @Override
    public String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.b + ')';
    }
}

