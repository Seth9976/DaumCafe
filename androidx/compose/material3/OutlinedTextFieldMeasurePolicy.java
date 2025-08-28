package androidx.compose.material3;

import O.r;
import O.s;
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
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.d;
import i0.b;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class OutlinedTextFieldMeasurePolicy implements n0 {
    public final l a;
    public final boolean b;
    public final float c;
    public final O0 d;

    public OutlinedTextFieldMeasurePolicy(l l0, boolean z, float f, O0 o00) {
        super();
        this.a = l0;
        this.b = z;
        this.c = f;
        this.d = o00;
    }

    public final int a(K k0, List list0, int v, p p0) {
        Object object13;
        Object object11;
        int v17;
        Object object8;
        int v13;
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
            v3 = OutlinedTextFieldKt.access$substractConstraintSafely(v, ((J)object0).maxIntrinsicWidth(0x7FFFFFFF));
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
            v3 = OutlinedTextFieldKt.access$substractConstraintSafely(v3, ((J)object2).maxIntrinsicWidth(0x7FFFFFFF));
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
        int v10 = ((J)object4) == null ? 0 : ((Number)p0.invoke(((J)object4), b.lerp(v3, v, this.c))).intValue();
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
            v13 = 0;
        }
        else {
            v13 = ((Number)p0.invoke(((J)object6), v3)).intValue();
            v3 = OutlinedTextFieldKt.access$substractConstraintSafely(v3, ((J)object6).maxIntrinsicWidth(0x7FFFFFFF));
        }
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
        if(((J)object8) == null) {
            v17 = 0;
        }
        else {
            int v16 = ((Number)p0.invoke(((J)object8), v3)).intValue();
            v3 = OutlinedTextFieldKt.access$substractConstraintSafely(v3, ((J)object8).maxIntrinsicWidth(0x7FFFFFFF));
            v17 = v16;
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
                return OutlinedTextFieldKt.access$calculateHeight-mKXJcVc(v4, v7, v13, v17, v20, v10, v23, v26, this.c, TextFieldImplKt.getZeroConstraints(), f, this.d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int b(K k0, List list0, int v, p p0) {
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
                    if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object7)), "Leading")) {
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
                    if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object9)), "Prefix")) {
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
                    if(A.areEqual(TextFieldImplKt.getLayoutId(((J)object11)), "Suffix")) {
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
                float f = k0.getDensity();
                return OutlinedTextFieldKt.access$calculateWidth-DHJA7U0(v13, v10, v16, v19, v4, v7, v2, this.c, TextFieldImplKt.getZeroConstraints(), f, this.d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return this.a(k0, list0, v, androidx.compose.material3.OutlinedTextFieldMeasurePolicy.maxIntrinsicHeight.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/J;", "intrinsicMeasurable", "", "w", "invoke", "(Landroidx/compose/ui/layout/J;I)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.OutlinedTextFieldMeasurePolicy.maxIntrinsicHeight.1 extends Lambda implements p {
            public static final androidx.compose.material3.OutlinedTextFieldMeasurePolicy.maxIntrinsicHeight.1 INSTANCE;

            static {
                androidx.compose.material3.OutlinedTextFieldMeasurePolicy.maxIntrinsicHeight.1.INSTANCE = new androidx.compose.material3.OutlinedTextFieldMeasurePolicy.maxIntrinsicHeight.1();
            }

            public androidx.compose.material3.OutlinedTextFieldMeasurePolicy.maxIntrinsicHeight.1() {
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
        return this.b(k0, list0, v, androidx.compose.material3.OutlinedTextFieldMeasurePolicy.maxIntrinsicWidth.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/J;", "intrinsicMeasurable", "", "h", "invoke", "(Landroidx/compose/ui/layout/J;I)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.OutlinedTextFieldMeasurePolicy.maxIntrinsicWidth.1 extends Lambda implements p {
            public static final androidx.compose.material3.OutlinedTextFieldMeasurePolicy.maxIntrinsicWidth.1 INSTANCE;

            static {
                androidx.compose.material3.OutlinedTextFieldMeasurePolicy.maxIntrinsicWidth.1.INSTANCE = new androidx.compose.material3.OutlinedTextFieldMeasurePolicy.maxIntrinsicWidth.1();
            }

            public androidx.compose.material3.OutlinedTextFieldMeasurePolicy.maxIntrinsicWidth.1() {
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
        Object object11;
        Object object9;
        N0 n05;
        Object object8;
        Object object6;
        Object object4;
        Object object2;
        Object object0;
        O0 o00 = this.d;
        int v1 = q00.roundToPx-0680j_4(o00.calculateBottomPadding-D9Ej5fM());
        long v2 = c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 10, null);
        int v3 = list0.size();
        for(int v4 = 0; true; ++v4) {
            object0 = null;
            if(v4 >= v3) {
                break;
            }
            Object object1 = list0.get(v4);
            if(A.areEqual(P.getLayoutId(((m0)object1)), "Leading")) {
                object0 = object1;
                break;
            }
        }
        N0 n00 = ((m0)object0) == null ? null : ((m0)object0).measure-BRTryo0(v2);
        int v5 = TextFieldImplKt.widthOrZero(n00);
        int v6 = Math.max(0, TextFieldImplKt.heightOrZero(n00));
        int v7 = list0.size();
        for(int v8 = 0; true; ++v8) {
            object2 = null;
            if(v8 >= v7) {
                break;
            }
            Object object3 = list0.get(v8);
            if(A.areEqual(P.getLayoutId(((m0)object3)), "Trailing")) {
                object2 = object3;
                break;
            }
        }
        N0 n01 = ((m0)object2) == null ? null : ((m0)object2).measure-BRTryo0(d.offset-NN6Ew-U$default(v2, -v5, 0, 2, null));
        int v9 = TextFieldImplKt.widthOrZero(n01) + v5;
        int v10 = Math.max(v6, TextFieldImplKt.heightOrZero(n01));
        int v11 = list0.size();
        for(int v12 = 0; true; ++v12) {
            object4 = null;
            if(v12 >= v11) {
                break;
            }
            Object object5 = list0.get(v12);
            if(A.areEqual(P.getLayoutId(((m0)object5)), "Prefix")) {
                object4 = object5;
                break;
            }
        }
        N0 n02 = ((m0)object4) == null ? null : ((m0)object4).measure-BRTryo0(d.offset-NN6Ew-U$default(v2, -v9, 0, 2, null));
        int v13 = TextFieldImplKt.widthOrZero(n02) + v9;
        int v14 = Math.max(v10, TextFieldImplKt.heightOrZero(n02));
        int v15 = list0.size();
        for(int v16 = 0; true; ++v16) {
            object6 = null;
            if(v16 >= v15) {
                break;
            }
            Object object7 = list0.get(v16);
            if(A.areEqual(P.getLayoutId(((m0)object7)), "Suffix")) {
                object6 = object7;
                break;
            }
        }
        N0 n03 = ((m0)object6) == null ? null : ((m0)object6).measure-BRTryo0(d.offset-NN6Ew-U$default(v2, -v13, 0, 2, null));
        int v17 = TextFieldImplKt.widthOrZero(n03);
        int v18 = Math.max(v14, TextFieldImplKt.heightOrZero(n03));
        int v19 = q00.roundToPx-0680j_4(o00.calculateLeftPadding-u2uoSUM(q00.getLayoutDirection()));
        int v20 = q00.roundToPx-0680j_4(o00.calculateRightPadding-u2uoSUM(q00.getLayoutDirection()));
        int v21 = -(v17 + v13);
        N0 n04 = n03;
        long v22 = d.offset-NN6Ew-U(v2, b.lerp(v21 - (v20 + v19), -(v20 + v19), this.c), -v1);
        int v23 = list0.size();
        int v24 = 0;
        while(true) {
            if(v24 >= v23) {
                n05 = n04;
                object8 = null;
                break;
            }
            object8 = list0.get(v24);
            n05 = n04;
            if(A.areEqual(P.getLayoutId(((m0)object8)), "Label")) {
                break;
            }
            ++v24;
            n04 = n05;
        }
        N0 n06 = ((m0)object8) == null ? null : ((m0)object8).measure-BRTryo0(v22);
        r r0 = r.box-impl((n06 == null ? r.Companion.getZero-NH-jbRc() : s.Size(n06.getWidth(), n06.getHeight())));
        this.a.invoke(r0);
        int v25 = list0.size();
        for(int v26 = 0; true; ++v26) {
            object9 = null;
            if(v26 >= v25) {
                break;
            }
            Object object10 = list0.get(v26);
            if(A.areEqual(P.getLayoutId(((m0)object10)), "Supporting")) {
                object9 = object10;
                break;
            }
        }
        int v27 = ((m0)object9) == null ? 0 : ((m0)object9).minIntrinsicHeight(c.getMinWidth-impl(v));
        int v28 = Math.max(TextFieldImplKt.heightOrZero(n06) / 2, q00.roundToPx-0680j_4(o00.calculateTopPadding-D9Ej5fM()));
        long v29 = c.copy-Zbe2FdA$default(d.offset-NN6Ew-U(v, v21, -v1 - v28 - v27), 0, 0, 0, 0, 11, null);
        int v30 = list0.size();
        for(int v31 = 0; v31 < v30; ++v31) {
            m0 m00 = (m0)list0.get(v31);
            if(A.areEqual(P.getLayoutId(m00), "TextField")) {
                N0 n07 = m00.measure-BRTryo0(v29);
                long v32 = c.copy-Zbe2FdA$default(v29, 0, 0, 0, 0, 14, null);
                int v33 = list0.size();
                for(int v34 = 0; true; ++v34) {
                    object11 = null;
                    if(v34 >= v33) {
                        break;
                    }
                    Object object12 = list0.get(v34);
                    if(A.areEqual(P.getLayoutId(((m0)object12)), "Hint")) {
                        object11 = object12;
                        break;
                    }
                }
                N0 n08 = ((m0)object11) == null ? null : ((m0)object11).measure-BRTryo0(v32);
                int v35 = Math.max(v18, Math.max(TextFieldImplKt.heightOrZero(n07), TextFieldImplKt.heightOrZero(n08)) + v28 + v1);
                int v36 = TextFieldImplKt.widthOrZero(n00);
                int v37 = TextFieldImplKt.widthOrZero(n01);
                int v38 = TextFieldImplKt.widthOrZero(n02);
                int v39 = TextFieldImplKt.widthOrZero(n05);
                int v40 = TextFieldImplKt.widthOrZero(n06);
                int v41 = TextFieldImplKt.widthOrZero(n08);
                float f = q00.getDensity();
                int v42 = OutlinedTextFieldKt.access$calculateWidth-DHJA7U0(v36, v37, v38, v39, n07.getWidth(), v40, v41, this.c, v, f, this.d);
                N0 n09 = ((m0)object9) == null ? null : ((m0)object9).measure-BRTryo0(c.copy-Zbe2FdA$default(d.offset-NN6Ew-U$default(v2, 0, -v35, 1, null), 0, v42, 0, 0, 9, null));
                int v43 = TextFieldImplKt.heightOrZero(n09);
                int v44 = TextFieldImplKt.heightOrZero(n00);
                int v45 = TextFieldImplKt.heightOrZero(n01);
                int v46 = TextFieldImplKt.heightOrZero(n02);
                int v47 = TextFieldImplKt.heightOrZero(n05);
                int v48 = TextFieldImplKt.heightOrZero(n06);
                int v49 = TextFieldImplKt.heightOrZero(n08);
                int v50 = TextFieldImplKt.heightOrZero(n09);
                float f1 = q00.getDensity();
                int v51 = OutlinedTextFieldKt.access$calculateHeight-mKXJcVc(v44, v45, v46, v47, n07.getHeight(), v48, v49, v50, this.c, v, f1, this.d);
                int v52 = v51 - v43;
                int v53 = list0.size();
                for(int v54 = 0; v54 < v53; ++v54) {
                    m0 m01 = (m0)list0.get(v54);
                    if(A.areEqual(P.getLayoutId(m01), "Container")) {
                        int v55 = v42 == 0x7FFFFFFF ? 0 : v42;
                        return v52 == 0x7FFFFFFF ? q0.layout$default(q00, v42, v51, null, new l(v42, n00, n01, n02, n05, n07, n06, n08, m01.measure-BRTryo0(d.Constraints(v55, v42, 0, 0x7FFFFFFF)), n09, this, q00) {
                            final N0 $containerPlaceable;
                            final N0 $labelPlaceable;
                            final N0 $leadingPlaceable;
                            final N0 $placeholderPlaceable;
                            final N0 $prefixPlaceable;
                            final N0 $suffixPlaceable;
                            final N0 $supportingPlaceable;
                            final N0 $textFieldPlaceable;
                            final q0 $this_measure;
                            final int $totalHeight;
                            final N0 $trailingPlaceable;
                            final int $width;

                            {
                                this.$totalHeight = v;
                                this.$width = v1;
                                this.$leadingPlaceable = n00;
                                this.$trailingPlaceable = n01;
                                this.$prefixPlaceable = n02;
                                this.$suffixPlaceable = n03;
                                this.$textFieldPlaceable = n04;
                                this.$labelPlaceable = n05;
                                this.$placeholderPlaceable = n06;
                                this.$containerPlaceable = n07;
                                this.$supportingPlaceable = n08;
                                OutlinedTextFieldMeasurePolicy.this = outlinedTextFieldMeasurePolicy0;
                                this.$this_measure = q00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((M0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(M0 m00) {
                                float f = OutlinedTextFieldMeasurePolicy.this.c;
                                boolean z = OutlinedTextFieldMeasurePolicy.this.b;
                                float f1 = this.$this_measure.getDensity();
                                LayoutDirection layoutDirection0 = this.$this_measure.getLayoutDirection();
                                O0 o00 = OutlinedTextFieldMeasurePolicy.this.d;
                                OutlinedTextFieldKt.access$place(m00, this.$totalHeight, this.$width, this.$leadingPlaceable, this.$trailingPlaceable, this.$prefixPlaceable, this.$suffixPlaceable, this.$textFieldPlaceable, this.$labelPlaceable, this.$placeholderPlaceable, this.$containerPlaceable, this.$supportingPlaceable, f, z, f1, layoutDirection0, o00);
                            }
                        }, 4, null) : q0.layout$default(q00, v42, v51, null, new l(v42, n00, n01, n02, n05, n07, n06, n08, m01.measure-BRTryo0(d.Constraints(v55, v42, v52, v52)), n09, this, q00) {
                            final N0 $containerPlaceable;
                            final N0 $labelPlaceable;
                            final N0 $leadingPlaceable;
                            final N0 $placeholderPlaceable;
                            final N0 $prefixPlaceable;
                            final N0 $suffixPlaceable;
                            final N0 $supportingPlaceable;
                            final N0 $textFieldPlaceable;
                            final q0 $this_measure;
                            final int $totalHeight;
                            final N0 $trailingPlaceable;
                            final int $width;

                            {
                                this.$totalHeight = v;
                                this.$width = v1;
                                this.$leadingPlaceable = n00;
                                this.$trailingPlaceable = n01;
                                this.$prefixPlaceable = n02;
                                this.$suffixPlaceable = n03;
                                this.$textFieldPlaceable = n04;
                                this.$labelPlaceable = n05;
                                this.$placeholderPlaceable = n06;
                                this.$containerPlaceable = n07;
                                this.$supportingPlaceable = n08;
                                OutlinedTextFieldMeasurePolicy.this = outlinedTextFieldMeasurePolicy0;
                                this.$this_measure = q00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((M0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(M0 m00) {
                                float f = OutlinedTextFieldMeasurePolicy.this.c;
                                boolean z = OutlinedTextFieldMeasurePolicy.this.b;
                                float f1 = this.$this_measure.getDensity();
                                LayoutDirection layoutDirection0 = this.$this_measure.getLayoutDirection();
                                O0 o00 = OutlinedTextFieldMeasurePolicy.this.d;
                                OutlinedTextFieldKt.access$place(m00, this.$totalHeight, this.$width, this.$leadingPlaceable, this.$trailingPlaceable, this.$prefixPlaceable, this.$suffixPlaceable, this.$textFieldPlaceable, this.$labelPlaceable, this.$placeholderPlaceable, this.$containerPlaceable, this.$supportingPlaceable, f, z, f1, layoutDirection0, o00);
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
        return this.a(k0, list0, v, androidx.compose.material3.OutlinedTextFieldMeasurePolicy.minIntrinsicHeight.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/J;", "intrinsicMeasurable", "", "w", "invoke", "(Landroidx/compose/ui/layout/J;I)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.OutlinedTextFieldMeasurePolicy.minIntrinsicHeight.1 extends Lambda implements p {
            public static final androidx.compose.material3.OutlinedTextFieldMeasurePolicy.minIntrinsicHeight.1 INSTANCE;

            static {
                androidx.compose.material3.OutlinedTextFieldMeasurePolicy.minIntrinsicHeight.1.INSTANCE = new androidx.compose.material3.OutlinedTextFieldMeasurePolicy.minIntrinsicHeight.1();
            }

            public androidx.compose.material3.OutlinedTextFieldMeasurePolicy.minIntrinsicHeight.1() {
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
        return this.b(k0, list0, v, androidx.compose.material3.OutlinedTextFieldMeasurePolicy.minIntrinsicWidth.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/J;", "intrinsicMeasurable", "", "h", "invoke", "(Landroidx/compose/ui/layout/J;I)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.OutlinedTextFieldMeasurePolicy.minIntrinsicWidth.1 extends Lambda implements p {
            public static final androidx.compose.material3.OutlinedTextFieldMeasurePolicy.minIntrinsicWidth.1 INSTANCE;

            static {
                androidx.compose.material3.OutlinedTextFieldMeasurePolicy.minIntrinsicWidth.1.INSTANCE = new androidx.compose.material3.OutlinedTextFieldMeasurePolicy.minIntrinsicWidth.1();
            }

            public androidx.compose.material3.OutlinedTextFieldMeasurePolicy.minIntrinsicWidth.1() {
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

