package androidx.compose.material3;

import U7.l;
import U7.p;
import androidx.compose.foundation.layout.O0;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.ui.layout.J;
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
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class TextFieldMeasurePolicy implements n0 {
    public final boolean a;
    public final float b;
    public final O0 c;

    public TextFieldMeasurePolicy(boolean z, float f, O0 o00) {
        super();
        this.a = z;
        this.b = f;
        this.c = o00;
    }

    public final int a(K k0, List list0, int v, p p0) {
        Object object13;
        Object object11;
        int v17;
        Object object8;
        int v14;
        Object object6;
        Object object4;
        int v7;
        Object object2;
        int v4;
        int v3;
        Object object0;
        int v1 = list0.size();
        for(int v2 = 0; true; ++v2) {
            object0 = null;
            if(v2 >= v1) {
                break;
            }
            Object object1 = list0.get(v2);
            if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object1)), "Leading")) {
                object0 = object1;
                break;
            }
        }
        if(((J)object0) == null) {
            v3 = v;
            v4 = 0;
        }
        else {
            v3 = TextFieldKt.access$substractConstraintSafely(v, ((J)object0).maxIntrinsicWidth(0x7FFFFFFF));
            v4 = ((Number)p0.invoke(((J)object0), v)).intValue();
        }
        int v5 = list0.size();
        for(int v6 = 0; true; ++v6) {
            object2 = null;
            if(v6 >= v5) {
                break;
            }
            Object object3 = list0.get(v6);
            if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object3)), "Trailing")) {
                object2 = object3;
                break;
            }
        }
        if(((J)object2) == null) {
            v7 = 0;
        }
        else {
            v3 = TextFieldKt.access$substractConstraintSafely(v3, ((J)object2).maxIntrinsicWidth(0x7FFFFFFF));
            v7 = ((Number)p0.invoke(((J)object2), v)).intValue();
        }
        int v8 = list0.size();
        for(int v9 = 0; true; ++v9) {
            object4 = null;
            if(v9 >= v8) {
                break;
            }
            Object object5 = list0.get(v9);
            if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object5)), "Label")) {
                object4 = object5;
                break;
            }
        }
        int v10 = ((J)object4) == null ? 0 : ((Number)p0.invoke(((J)object4), v3)).intValue();
        int v11 = list0.size();
        for(int v12 = 0; true; ++v12) {
            object6 = null;
            if(v12 >= v11) {
                break;
            }
            Object object7 = list0.get(v12);
            if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object7)), "Prefix")) {
                object6 = object7;
                break;
            }
        }
        if(((J)object6) == null) {
            v14 = 0;
        }
        else {
            int v13 = ((Number)p0.invoke(((J)object6), v3)).intValue();
            v3 = TextFieldKt.access$substractConstraintSafely(v3, ((J)object6).maxIntrinsicWidth(0x7FFFFFFF));
            v14 = v13;
        }
        int v15 = list0.size();
        for(int v16 = 0; true; ++v16) {
            object8 = null;
            if(v16 >= v15) {
                break;
            }
            Object object9 = list0.get(v16);
            if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object9)), "Suffix")) {
                object8 = object9;
                break;
            }
        }
        if(((J)object8) == null) {
            v17 = 0;
        }
        else {
            v17 = ((Number)p0.invoke(((J)object8), v3)).intValue();
            v3 = TextFieldKt.access$substractConstraintSafely(v3, ((J)object8).maxIntrinsicWidth(0x7FFFFFFF));
        }
        int v18 = list0.size();
        for(int v19 = 0; v19 < v18; ++v19) {
            Object object10 = list0.get(v19);
            if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object10)), "TextField")) {
                int v20 = ((Number)p0.invoke(object10, v3)).intValue();
                int v21 = list0.size();
                for(int v22 = 0; true; ++v22) {
                    object11 = null;
                    if(v22 >= v21) {
                        break;
                    }
                    Object object12 = list0.get(v22);
                    if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object12)), "Hint")) {
                        object11 = object12;
                        break;
                    }
                }
                int v23 = ((J)object11) == null ? 0 : ((Number)p0.invoke(((J)object11), v3)).intValue();
                int v24 = list0.size();
                for(int v25 = 0; true; ++v25) {
                    object13 = null;
                    if(v25 >= v24) {
                        break;
                    }
                    Object object14 = list0.get(v25);
                    if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object14)), "Supporting")) {
                        object13 = object14;
                        break;
                    }
                }
                int v26 = ((J)object13) == null ? 0 : ((Number)p0.invoke(((J)object13), v)).intValue();
                float f = k0.getDensity();
                return TextFieldKt.access$calculateHeight-mKXJcVc(v20, v10, v4, v7, v14, v17, v23, v26, this.b, TextFieldImplKt.getZeroConstraints(), f, this.c);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static int b(List list0, int v, p p0) {
        Object object10;
        Object object8;
        Object object6;
        Object object4;
        Object object2;
        Object object1;
        int v1 = list0.size();
        int v2 = 0;
        for(int v3 = 0; v3 < v1; ++v3) {
            Object object0 = list0.get(v3);
            if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object0)), "TextField")) {
                int v4 = ((Number)p0.invoke(object0, v)).intValue();
                int v5 = list0.size();
                for(int v6 = 0; true; ++v6) {
                    object1 = null;
                    object2 = null;
                    if(v6 >= v5) {
                        break;
                    }
                    Object object3 = list0.get(v6);
                    if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object3)), "Label")) {
                        object1 = object3;
                        break;
                    }
                }
                int v7 = ((J)object1) == null ? 0 : ((Number)p0.invoke(((J)object1), v)).intValue();
                int v8 = list0.size();
                for(int v9 = 0; true; ++v9) {
                    object4 = null;
                    if(v9 >= v8) {
                        break;
                    }
                    Object object5 = list0.get(v9);
                    if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object5)), "Trailing")) {
                        object4 = object5;
                        break;
                    }
                }
                int v10 = ((J)object4) == null ? 0 : ((Number)p0.invoke(((J)object4), v)).intValue();
                int v11 = list0.size();
                for(int v12 = 0; true; ++v12) {
                    object6 = null;
                    if(v12 >= v11) {
                        break;
                    }
                    Object object7 = list0.get(v12);
                    if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object7)), "Prefix")) {
                        object6 = object7;
                        break;
                    }
                }
                int v13 = ((J)object6) == null ? 0 : ((Number)p0.invoke(((J)object6), v)).intValue();
                int v14 = list0.size();
                for(int v15 = 0; true; ++v15) {
                    object8 = null;
                    if(v15 >= v14) {
                        break;
                    }
                    Object object9 = list0.get(v15);
                    if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object9)), "Suffix")) {
                        object8 = object9;
                        break;
                    }
                }
                int v16 = ((J)object8) == null ? 0 : ((Number)p0.invoke(((J)object8), v)).intValue();
                int v17 = list0.size();
                for(int v18 = 0; true; ++v18) {
                    object10 = null;
                    if(v18 >= v17) {
                        break;
                    }
                    Object object11 = list0.get(v18);
                    if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object11)), "Leading")) {
                        object10 = object11;
                        break;
                    }
                }
                int v19 = ((J)object10) == null ? 0 : ((Number)p0.invoke(((J)object10), v)).intValue();
                int v20 = list0.size();
                for(int v21 = 0; v21 < v20; ++v21) {
                    Object object12 = list0.get(v21);
                    if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object12)), "Hint")) {
                        object2 = object12;
                        break;
                    }
                }
                if(((J)object2) != null) {
                    v2 = ((Number)p0.invoke(((J)object2), v)).intValue();
                }
                return TextFieldKt.access$calculateWidth-yeHjK3Y(v19, v10, v13, v16, v4, v7, v2, TextFieldImplKt.getZeroConstraints());
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return this.a(k0, list0, v, androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicHeight.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/J;", "intrinsicMeasurable", "", "w", "invoke", "(Landroidx/compose/ui/layout/J;I)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicHeight.1 extends Lambda implements p {
            public static final androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicHeight.1 INSTANCE;

            static {
                androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicHeight.1.INSTANCE = new androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicHeight.1();
            }

            public androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicHeight.1() {
                super(2);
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

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return TextFieldMeasurePolicy.b(list0, v, androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicWidth.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/J;", "intrinsicMeasurable", "", "h", "invoke", "(Landroidx/compose/ui/layout/J;I)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicWidth.1 extends Lambda implements p {
            public static final androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicWidth.1 INSTANCE;

            static {
                androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicWidth.1.INSTANCE = new androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicWidth.1();
            }

            public androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicWidth.1() {
                super(2);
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

    @Override  // androidx.compose.ui.layout.n0
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        Object object13;
        Object object11;
        Object object8;
        Object object6;
        Object object4;
        Object object2;
        Object object0;
        int v1 = q00.roundToPx-0680j_4(this.c.calculateTopPadding-D9Ej5fM());
        int v2 = q00.roundToPx-0680j_4(this.c.calculateBottomPadding-D9Ej5fM());
        long v3 = c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 10, null);
        int v4 = list0.size();
        for(int v5 = 0; true; ++v5) {
            object0 = null;
            if(v5 >= v4) {
                break;
            }
            Object object1 = list0.get(v5);
            if(A.areEqual(P.getLayoutId(((m0)object1)), "Leading")) {
                object0 = object1;
                break;
            }
        }
        N0 n00 = ((m0)object0) == null ? null : ((m0)object0).measure-BRTryo0(v3);
        int v6 = TextFieldImplKt.widthOrZero(n00);
        int v7 = Math.max(0, TextFieldImplKt.heightOrZero(n00));
        int v8 = list0.size();
        for(int v9 = 0; true; ++v9) {
            object2 = null;
            if(v9 >= v8) {
                break;
            }
            Object object3 = list0.get(v9);
            if(A.areEqual(P.getLayoutId(((m0)object3)), "Trailing")) {
                object2 = object3;
                break;
            }
        }
        N0 n01 = ((m0)object2) == null ? null : ((m0)object2).measure-BRTryo0(d.offset-NN6Ew-U$default(v3, -v6, 0, 2, null));
        int v10 = TextFieldImplKt.widthOrZero(n01) + v6;
        int v11 = Math.max(v7, TextFieldImplKt.heightOrZero(n01));
        int v12 = list0.size();
        for(int v13 = 0; true; ++v13) {
            object4 = null;
            if(v13 >= v12) {
                break;
            }
            Object object5 = list0.get(v13);
            if(A.areEqual(P.getLayoutId(((m0)object5)), "Prefix")) {
                object4 = object5;
                break;
            }
        }
        N0 n02 = ((m0)object4) == null ? null : ((m0)object4).measure-BRTryo0(d.offset-NN6Ew-U$default(v3, -v10, 0, 2, null));
        int v14 = TextFieldImplKt.widthOrZero(n02) + v10;
        int v15 = Math.max(v11, TextFieldImplKt.heightOrZero(n02));
        int v16 = list0.size();
        for(int v17 = 0; true; ++v17) {
            object6 = null;
            if(v17 >= v16) {
                break;
            }
            Object object7 = list0.get(v17);
            if(A.areEqual(P.getLayoutId(((m0)object7)), "Suffix")) {
                object6 = object7;
                break;
            }
        }
        N0 n03 = ((m0)object6) == null ? null : ((m0)object6).measure-BRTryo0(d.offset-NN6Ew-U$default(v3, -v14, 0, 2, null));
        int v18 = TextFieldImplKt.widthOrZero(n03);
        int v19 = Math.max(v15, TextFieldImplKt.heightOrZero(n03));
        int v20 = -(v18 + v14);
        long v21 = d.offset-NN6Ew-U(v3, v20, -v2);
        int v22 = list0.size();
        for(int v23 = 0; true; ++v23) {
            object8 = null;
            if(v23 >= v22) {
                break;
            }
            Object object9 = list0.get(v23);
            Object object10 = object9;
            if(A.areEqual(P.getLayoutId(((m0)object9)), "Label")) {
                object8 = object10;
                break;
            }
        }
        N0 n04 = ((m0)object8) == null ? null : ((m0)object8).measure-BRTryo0(v21);
        int v24 = list0.size();
        for(int v25 = 0; true; ++v25) {
            object11 = null;
            if(v25 >= v24) {
                break;
            }
            Object object12 = list0.get(v25);
            if(A.areEqual(P.getLayoutId(((m0)object12)), "Supporting")) {
                object11 = object12;
                break;
            }
        }
        int v26 = ((m0)object11) == null ? 0 : ((m0)object11).minIntrinsicHeight(c.getMinWidth-impl(v));
        int v27 = TextFieldImplKt.heightOrZero(n04) + v1;
        long v28 = d.offset-NN6Ew-U(c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 11, null), v20, -v27 - v2 - v26);
        int v29 = list0.size();
        for(int v30 = 0; v30 < v29; ++v30) {
            m0 m00 = (m0)list0.get(v30);
            if(A.areEqual(P.getLayoutId(m00), "TextField")) {
                N0 n05 = m00.measure-BRTryo0(v28);
                long v31 = c.copy-Zbe2FdA$default(v28, 0, 0, 0, 0, 14, null);
                int v32 = list0.size();
                for(int v33 = 0; true; ++v33) {
                    object13 = null;
                    if(v33 >= v32) {
                        break;
                    }
                    Object object14 = list0.get(v33);
                    if(A.areEqual(P.getLayoutId(((m0)object14)), "Hint")) {
                        object13 = object14;
                        break;
                    }
                }
                N0 n06 = ((m0)object13) == null ? null : ((m0)object13).measure-BRTryo0(v31);
                int v34 = Math.max(v19, Math.max(TextFieldImplKt.heightOrZero(n05), TextFieldImplKt.heightOrZero(n06)) + v27 + v2);
                int v35 = TextFieldKt.access$calculateWidth-yeHjK3Y(TextFieldImplKt.widthOrZero(n00), TextFieldImplKt.widthOrZero(n01), TextFieldImplKt.widthOrZero(n02), TextFieldImplKt.widthOrZero(n03), n05.getWidth(), TextFieldImplKt.widthOrZero(n04), TextFieldImplKt.widthOrZero(n06), v);
                N0 n07 = ((m0)object11) == null ? null : ((m0)object11).measure-BRTryo0(c.copy-Zbe2FdA$default(d.offset-NN6Ew-U$default(v3, 0, -v34, 1, null), 0, v35, 0, 0, 9, null));
                int v36 = TextFieldImplKt.heightOrZero(n07);
                int v37 = TextFieldImplKt.heightOrZero(n04);
                int v38 = TextFieldImplKt.heightOrZero(n00);
                int v39 = TextFieldImplKt.heightOrZero(n01);
                int v40 = TextFieldImplKt.heightOrZero(n02);
                int v41 = TextFieldImplKt.heightOrZero(n03);
                int v42 = TextFieldImplKt.heightOrZero(n06);
                int v43 = TextFieldImplKt.heightOrZero(n07);
                float f = q00.getDensity();
                int v44 = TextFieldKt.access$calculateHeight-mKXJcVc(n05.getHeight(), v37, v38, v39, v40, v41, v42, v43, this.b, v, f, this.c);
                int v45 = v44 - v36;
                int v46 = list0.size();
                for(int v47 = 0; v47 < v46; ++v47) {
                    m0 m01 = (m0)list0.get(v47);
                    if(A.areEqual(P.getLayoutId(m01), "Container")) {
                        int v48 = v35 == 0x7FFFFFFF ? 0 : v35;
                        return v45 == 0x7FFFFFFF ? q0.layout$default(q00, v35, v44, null, new l(v35, v44, n05, n06, n00, n01, n02, n03, m01.measure-BRTryo0(d.Constraints(v48, v35, 0, 0x7FFFFFFF)), n07, this, v1, q00) {
                            final N0 $containerPlaceable;
                            final N0 $labelPlaceable;
                            final N0 $leadingPlaceable;
                            final N0 $placeholderPlaceable;
                            final N0 $prefixPlaceable;
                            final N0 $suffixPlaceable;
                            final N0 $supportingPlaceable;
                            final N0 $textFieldPlaceable;
                            final q0 $this_measure;
                            final int $topPaddingValue;
                            final int $totalHeight;
                            final N0 $trailingPlaceable;
                            final int $width;

                            {
                                this.$labelPlaceable = n00;
                                this.$width = v;
                                this.$totalHeight = v1;
                                this.$textFieldPlaceable = n01;
                                this.$placeholderPlaceable = n02;
                                this.$leadingPlaceable = n03;
                                this.$trailingPlaceable = n04;
                                this.$prefixPlaceable = n05;
                                this.$suffixPlaceable = n06;
                                this.$containerPlaceable = n07;
                                this.$supportingPlaceable = n08;
                                TextFieldMeasurePolicy.this = textFieldMeasurePolicy0;
                                this.$topPaddingValue = v2;
                                this.$this_measure = q00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((M0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(M0 m00) {
                                N0 n00 = this.$labelPlaceable;
                                if(n00 != null) {
                                    float f = this.$this_measure.getDensity();
                                    TextFieldKt.access$placeWithLabel(m00, this.$width, this.$totalHeight, this.$textFieldPlaceable, n00, this.$placeholderPlaceable, this.$leadingPlaceable, this.$trailingPlaceable, this.$prefixPlaceable, this.$suffixPlaceable, this.$containerPlaceable, this.$supportingPlaceable, TextFieldMeasurePolicy.this.a, this.$topPaddingValue, this.$labelPlaceable.getHeight() + this.$topPaddingValue, TextFieldMeasurePolicy.this.b, f);
                                    return;
                                }
                                float f1 = this.$this_measure.getDensity();
                                TextFieldKt.access$placeWithoutLabel(m00, this.$width, this.$totalHeight, this.$textFieldPlaceable, this.$placeholderPlaceable, this.$leadingPlaceable, this.$trailingPlaceable, this.$prefixPlaceable, this.$suffixPlaceable, this.$containerPlaceable, this.$supportingPlaceable, TextFieldMeasurePolicy.this.a, f1, TextFieldMeasurePolicy.this.c);
                            }
                        }, 4, null) : q0.layout$default(q00, v35, v44, null, new l(v35, v44, n05, n06, n00, n01, n02, n03, m01.measure-BRTryo0(d.Constraints(v48, v35, v45, v45)), n07, this, v1, q00) {
                            final N0 $containerPlaceable;
                            final N0 $labelPlaceable;
                            final N0 $leadingPlaceable;
                            final N0 $placeholderPlaceable;
                            final N0 $prefixPlaceable;
                            final N0 $suffixPlaceable;
                            final N0 $supportingPlaceable;
                            final N0 $textFieldPlaceable;
                            final q0 $this_measure;
                            final int $topPaddingValue;
                            final int $totalHeight;
                            final N0 $trailingPlaceable;
                            final int $width;

                            {
                                this.$labelPlaceable = n00;
                                this.$width = v;
                                this.$totalHeight = v1;
                                this.$textFieldPlaceable = n01;
                                this.$placeholderPlaceable = n02;
                                this.$leadingPlaceable = n03;
                                this.$trailingPlaceable = n04;
                                this.$prefixPlaceable = n05;
                                this.$suffixPlaceable = n06;
                                this.$containerPlaceable = n07;
                                this.$supportingPlaceable = n08;
                                TextFieldMeasurePolicy.this = textFieldMeasurePolicy0;
                                this.$topPaddingValue = v2;
                                this.$this_measure = q00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((M0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(M0 m00) {
                                N0 n00 = this.$labelPlaceable;
                                if(n00 != null) {
                                    float f = this.$this_measure.getDensity();
                                    TextFieldKt.access$placeWithLabel(m00, this.$width, this.$totalHeight, this.$textFieldPlaceable, n00, this.$placeholderPlaceable, this.$leadingPlaceable, this.$trailingPlaceable, this.$prefixPlaceable, this.$suffixPlaceable, this.$containerPlaceable, this.$supportingPlaceable, TextFieldMeasurePolicy.this.a, this.$topPaddingValue, this.$labelPlaceable.getHeight() + this.$topPaddingValue, TextFieldMeasurePolicy.this.b, f);
                                    return;
                                }
                                float f1 = this.$this_measure.getDensity();
                                TextFieldKt.access$placeWithoutLabel(m00, this.$width, this.$totalHeight, this.$textFieldPlaceable, this.$placeholderPlaceable, this.$leadingPlaceable, this.$trailingPlaceable, this.$prefixPlaceable, this.$suffixPlaceable, this.$containerPlaceable, this.$supportingPlaceable, TextFieldMeasurePolicy.this.a, f1, TextFieldMeasurePolicy.this.c);
                            }
                        }, 4, null);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return this.a(k0, list0, v, androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicHeight.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/J;", "intrinsicMeasurable", "", "w", "invoke", "(Landroidx/compose/ui/layout/J;I)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicHeight.1 extends Lambda implements p {
            public static final androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicHeight.1 INSTANCE;

            static {
                androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicHeight.1.INSTANCE = new androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicHeight.1();
            }

            public androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicHeight.1() {
                super(2);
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

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return TextFieldMeasurePolicy.b(list0, v, androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicWidth.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/J;", "intrinsicMeasurable", "", "h", "invoke", "(Landroidx/compose/ui/layout/J;I)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicWidth.1 extends Lambda implements p {
            public static final androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicWidth.1 INSTANCE;

            static {
                androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicWidth.1.INSTANCE = new androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicWidth.1();
            }

            public androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicWidth.1() {
                super(2);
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

