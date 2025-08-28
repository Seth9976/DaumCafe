package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.L;

public interface FlowLineMeasurePolicy extends T0 {
    // 去混淆评级： 低(20)
    @Override  // androidx.compose.foundation.layout.T0
    default long createConstraints-xF2OJ5Q(int v, int v1, int v2, int v3, boolean z) {
        return this.isHorizontal() ? W0.createRowConstraints(z, v, v1, v2, v3) : F.createColumnConstraints(z, v, v1, v2, v3);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.foundation.layout.T0
    default int crossAxisSize(N0 n00) {
        return this.isHorizontal() ? n00.getMeasuredHeight() : n00.getMeasuredWidth();
    }

    c0 getCrossAxisAlignment();

    default int getCrossAxisPosition(N0 n00, V0 v00, int v, LayoutDirection layoutDirection0, int v1) {
        c0 c00;
        if(v00 == null) {
            c00 = this.getCrossAxisAlignment();
        }
        else {
            c00 = v00.getCrossAxisAlignment();
            if(c00 == null) {
                c00 = this.getCrossAxisAlignment();
            }
        }
        int v2 = this.crossAxisSize(n00);
        if(this.isHorizontal()) {
            layoutDirection0 = LayoutDirection.Ltr;
        }
        return c00.align$foundation_layout_release(v - v2, layoutDirection0, n00, v1);
    }

    s getHorizontalArrangement();

    A getVerticalArrangement();

    boolean isHorizontal();

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.foundation.layout.T0
    default int mainAxisSize(N0 n00) {
        return this.isHorizontal() ? n00.getMeasuredWidth() : n00.getMeasuredHeight();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.foundation.layout.T0
    default o0 placeHelper(N0[] arr_n0, q0 q00, int v, int[] arr_v, int v1, int v2, int[] arr_v1, int v3, int v4, int v5) {
        return this.isHorizontal() ? q0.layout$default(q00, v1, v2, null, new l(v3, v4, v5, arr_n0, this, v2, q00, v, arr_v) {
            final int $beforeCrossAxisAlignmentLine;
            final int $crossAxisLayoutSize;
            final int[] $crossAxisOffset;
            final int $currentLineIndex;
            final int $endIndex;
            final int[] $mainAxisPositions;
            final N0[] $placeables;
            final int $startIndex;
            final q0 $this_with;

            {
                this.$crossAxisOffset = arr_v;
                this.$currentLineIndex = v;
                this.$startIndex = v1;
                this.$endIndex = v2;
                this.$placeables = arr_n0;
                FlowLineMeasurePolicy.this = flowLineMeasurePolicy0;
                this.$crossAxisLayoutSize = v3;
                this.$this_with = q00;
                this.$beforeCrossAxisAlignmentLine = v4;
                this.$mainAxisPositions = arr_v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                int v = this.$crossAxisOffset == null ? 0 : this.$crossAxisOffset[this.$currentLineIndex];
                for(int v1 = this.$startIndex; v1 < this.$endIndex; ++v1) {
                    N0 n00 = this.$placeables[v1];
                    kotlin.jvm.internal.A.checkNotNull(n00);
                    V0 v00 = S0.getRowColumnParentData(n00);
                    LayoutDirection layoutDirection0 = this.$this_with.getLayoutDirection();
                    int v2 = FlowLineMeasurePolicy.this.getCrossAxisPosition(n00, v00, this.$crossAxisLayoutSize, layoutDirection0, this.$beforeCrossAxisAlignmentLine) + v;
                    if(FlowLineMeasurePolicy.this.isHorizontal()) {
                        M0.place$default(m00, n00, this.$mainAxisPositions[v1 - this.$startIndex], v2, 0.0f, 4, null);
                    }
                    else {
                        M0.place$default(m00, n00, v2, this.$mainAxisPositions[v1 - this.$startIndex], 0.0f, 4, null);
                    }
                }
            }
        }, 4, null) : q0.layout$default(q00, v2, v1, null, new l(v3, v4, v5, arr_n0, this, v2, q00, v, arr_v) {
            final int $beforeCrossAxisAlignmentLine;
            final int $crossAxisLayoutSize;
            final int[] $crossAxisOffset;
            final int $currentLineIndex;
            final int $endIndex;
            final int[] $mainAxisPositions;
            final N0[] $placeables;
            final int $startIndex;
            final q0 $this_with;

            {
                this.$crossAxisOffset = arr_v;
                this.$currentLineIndex = v;
                this.$startIndex = v1;
                this.$endIndex = v2;
                this.$placeables = arr_n0;
                FlowLineMeasurePolicy.this = flowLineMeasurePolicy0;
                this.$crossAxisLayoutSize = v3;
                this.$this_with = q00;
                this.$beforeCrossAxisAlignmentLine = v4;
                this.$mainAxisPositions = arr_v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                int v = this.$crossAxisOffset == null ? 0 : this.$crossAxisOffset[this.$currentLineIndex];
                for(int v1 = this.$startIndex; v1 < this.$endIndex; ++v1) {
                    N0 n00 = this.$placeables[v1];
                    kotlin.jvm.internal.A.checkNotNull(n00);
                    V0 v00 = S0.getRowColumnParentData(n00);
                    LayoutDirection layoutDirection0 = this.$this_with.getLayoutDirection();
                    int v2 = FlowLineMeasurePolicy.this.getCrossAxisPosition(n00, v00, this.$crossAxisLayoutSize, layoutDirection0, this.$beforeCrossAxisAlignmentLine) + v;
                    if(FlowLineMeasurePolicy.this.isHorizontal()) {
                        M0.place$default(m00, n00, this.$mainAxisPositions[v1 - this.$startIndex], v2, 0.0f, 4, null);
                    }
                    else {
                        M0.place$default(m00, n00, v2, this.$mainAxisPositions[v1 - this.$startIndex], 0.0f, 4, null);
                    }
                }
            }
        }, 4, null);
    }

    @Override  // androidx.compose.foundation.layout.T0
    default void populateMainAxisPositions(int v, int[] arr_v, int[] arr_v1, q0 q00) {
        if(this.isHorizontal()) {
            this.getHorizontalArrangement().arrange(q00, v, arr_v, q00.getLayoutDirection(), arr_v1);
            return;
        }
        this.getVerticalArrangement().arrange(q00, v, arr_v, arr_v1);
    }
}

