package androidx.compose.material3;

import D.b;
import F.a;
import G.H;
import G.r;
import U7.p;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.text.selection.W;
import androidx.compose.foundation.text.selection.X;
import androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.n;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.w;
import androidx.compose.ui.window.u;
import kotlin.L;
import kotlin.f;

public final class ExposedDropdownMenuDefaults {
    public static final int $stable;
    public static final ExposedDropdownMenuDefaults INSTANCE;
    public static final O0 a;

    static {
        ExposedDropdownMenuDefaults.INSTANCE = new ExposedDropdownMenuDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
        ExposedDropdownMenuDefaults.a = PaddingKt.PaddingValues-YgX7TsA(ExposedDropdownMenu_androidKt.access$getExposedDropdownMenuItemHorizontalPadding$p(), 0.0f);
    }

    @f
    public final void TrailingIcon(boolean z, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-473088613);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(this) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            this.TrailingIcon(z, w.Companion, o1, v1 & 14 | 0x30 | v1 << 3 & 0x380, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, v) {
                final int $$changed;
                final boolean $expanded;
                final ExposedDropdownMenuDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = exposedDropdownMenuDefaults0;
                    this.$expanded = z;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.TrailingIcon(this.$expanded, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public final void TrailingIcon(boolean z, w w0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x898F4F58);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                w0 = w.Companion;
            }
            IconKt.Icon-ww6aTOc(a.getArrowDropDown(b.INSTANCE), null, n.rotate(w0, (z ? 180.0f : 0.0f)), 0L, o1, 0x30, 8);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, w0, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $expanded;
                final w $modifier;
                final ExposedDropdownMenuDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = exposedDropdownMenuDefaults0;
                    this.$expanded = z;
                    this.$modifier = w0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.TrailingIcon(this.$expanded, this.$modifier, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final O0 getItemContentPadding() {
        return ExposedDropdownMenuDefaults.a;
    }

    public final TextFieldColors outlinedTextFieldColors-FD9MK7s(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, W w0, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, long v24, long v25, long v26, long v27, long v28, long v29, long v30, long v31, long v32, long v33, long v34, long v35, long v36, long v37, o o0, int v38, int v39, int v40, int v41, int v42, int v43) {
        long v44 = (v42 & 1) == 0 ? v : I.getValue(H.INSTANCE.getFieldFocusInputTextColor(), o0, 6);
        long v45 = (v42 & 2) == 0 ? v1 : I.getValue(H.INSTANCE.getFieldInputTextColor(), o0, 6);
        long v46 = (v42 & 4) == 0 ? v2 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledInputTextColor(), o0, 6), H.INSTANCE.getFieldDisabledInputTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v47 = (v42 & 8) == 0 ? v3 : I.getValue(H.INSTANCE.getFieldErrorInputTextColor(), o0, 6);
        long v48 = (v42 & 16) == 0 ? v4 : b0.Companion.getTransparent-0d7_KjU();
        long v49 = (v42 & 0x20) == 0 ? v5 : b0.Companion.getTransparent-0d7_KjU();
        long v50 = (v42 & 0x40) == 0 ? v6 : b0.Companion.getTransparent-0d7_KjU();
        long v51 = (v42 & 0x80) == 0 ? v7 : b0.Companion.getTransparent-0d7_KjU();
        long v52 = (v42 & 0x100) == 0 ? v8 : I.getValue(H.INSTANCE.getTextFieldCaretColor(), o0, 6);
        long v53 = (v42 & 0x200) == 0 ? v9 : I.getValue(H.INSTANCE.getTextFieldErrorFocusCaretColor(), o0, 6);
        W w1 = (v42 & 0x400) == 0 ? w0 : ((W)((s)o0).consume(X.getLocalTextSelectionColors()));
        long v54 = (v42 & 0x800) == 0 ? v10 : I.getValue(H.INSTANCE.getTextFieldFocusOutlineColor(), o0, 6);
        long v55 = (v42 & 0x1000) == 0 ? v11 : I.getValue(H.INSTANCE.getTextFieldOutlineColor(), o0, 6);
        long v56 = (v42 & 0x2000) == 0 ? v12 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getTextFieldDisabledOutlineColor(), o0, 6), H.INSTANCE.getTextFieldDisabledOutlineOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v57 = (v42 & 0x4000) == 0 ? v13 : I.getValue(H.INSTANCE.getTextFieldErrorOutlineColor(), o0, 6);
        long v58 = (0x8000 & v42) == 0 ? v14 : I.getValue(H.INSTANCE.getTextFieldFocusLeadingIconColor(), o0, 6);
        long v59 = (0x10000 & v42) == 0 ? v15 : I.getValue(H.INSTANCE.getTextFieldLeadingIconColor(), o0, 6);
        long v60 = (0x20000 & v42) == 0 ? v16 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getTextFieldDisabledLeadingIconColor(), o0, 6), H.INSTANCE.getTextFieldDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v61 = (0x40000 & v42) == 0 ? v17 : I.getValue(H.INSTANCE.getTextFieldErrorLeadingIconColor(), o0, 6);
        long v62 = (0x80000 & v42) == 0 ? v18 : I.getValue(H.INSTANCE.getTextFieldFocusTrailingIconColor(), o0, 6);
        long v63 = (0x100000 & v42) == 0 ? v19 : I.getValue(H.INSTANCE.getTextFieldTrailingIconColor(), o0, 6);
        long v64 = (0x200000 & v42) == 0 ? v20 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getTextFieldDisabledTrailingIconColor(), o0, 6), H.INSTANCE.getTextFieldDisabledTrailingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v65 = (0x400000 & v42) == 0 ? v21 : I.getValue(H.INSTANCE.getTextFieldErrorTrailingIconColor(), o0, 6);
        long v66 = (0x800000 & v42) == 0 ? v22 : I.getValue(H.INSTANCE.getFieldFocusLabelTextColor(), o0, 6);
        long v67 = (0x1000000 & v42) == 0 ? v23 : I.getValue(H.INSTANCE.getFieldLabelTextColor(), o0, 6);
        long v68 = (0x2000000 & v42) == 0 ? v24 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledLabelTextColor(), o0, 6), H.INSTANCE.getFieldDisabledLabelTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v69 = (0x4000000 & v42) == 0 ? v25 : I.getValue(H.INSTANCE.getFieldErrorLabelTextColor(), o0, 6);
        long v70 = (0x8000000 & v42) == 0 ? v26 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v71 = (0x10000000 & v42) == 0 ? v27 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v72 = (0x20000000 & v42) == 0 ? v28 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v73 = (v42 & 0x40000000) == 0 ? v29 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v74 = (v43 & 1) == 0 ? v30 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v75 = (v43 & 2) == 0 ? v31 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v76 = (v43 & 4) == 0 ? v32 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v77 = (v43 & 8) == 0 ? v33 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v78 = (v43 & 16) == 0 ? v34 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v79 = (v43 & 0x20) == 0 ? v35 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v80 = (v43 & 0x40) == 0 ? v36 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        if((v43 & 0x80) != 0) {
            long v81 = I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
            return OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, w1, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, 0L, 0L, 0L, 0L, v74, v75, v76, v77, v78, v79, v80, v81, o0, v38 & 0x7FFFFFFE, v39 & 0x7FFFFFFE, v40 & 0x7FFFFFFE, v41 & 14 | 0x70000 & v41 << 12 | 0x380000 & v41 << 12 | 0x1C00000 & v41 << 12 | 0xE000000 & v41 << 12 | v41 << 12 & 0x70000000, v41 >> 18 & 14 | 0xC00 | v41 >> 18 & 0x70 | v41 >> 18 & 0x380, 0, 15);
        }
        return OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, w1, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, 0L, 0L, 0L, 0L, v74, v75, v76, v77, v78, v79, v80, v37, o0, v38 & 0x7FFFFFFE, v39 & 0x7FFFFFFE, v40 & 0x7FFFFFFE, v41 & 14 | 0x70000 & v41 << 12 | 0x380000 & v41 << 12 | 0x1C00000 & v41 << 12 | 0xE000000 & v41 << 12 | v41 << 12 & 0x70000000, v41 >> 18 & 14 | 0xC00 | v41 >> 18 & 0x70 | v41 >> 18 & 0x380, 0, 15);
    }

    @f
    public final TextFieldColors outlinedTextFieldColors-St-qZLY(long v, long v1, long v2, long v3, long v4, W w0, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, o o0, int v23, int v24, int v25, int v26) {
        long v27 = (v26 & 1) == 0 ? v : I.getValue(H.INSTANCE.getFieldInputTextColor(), o0, 6);
        long v28 = (v26 & 2) == 0 ? v1 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledInputTextColor(), o0, 6), H.INSTANCE.getFieldDisabledInputTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v29 = (v26 & 4) == 0 ? v2 : b0.Companion.getTransparent-0d7_KjU();
        long v30 = (v26 & 8) == 0 ? v3 : I.getValue(H.INSTANCE.getTextFieldCaretColor(), o0, 6);
        long v31 = (v26 & 16) == 0 ? v4 : I.getValue(H.INSTANCE.getTextFieldErrorFocusCaretColor(), o0, 6);
        W w1 = (v26 & 0x20) == 0 ? w0 : ((W)((s)o0).consume(X.getLocalTextSelectionColors()));
        long v32 = (v26 & 0x40) == 0 ? v5 : I.getValue(H.INSTANCE.getTextFieldFocusOutlineColor(), o0, 6);
        long v33 = (v26 & 0x80) == 0 ? v6 : I.getValue(H.INSTANCE.getTextFieldOutlineColor(), o0, 6);
        long v34 = (v26 & 0x100) == 0 ? v7 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getTextFieldDisabledOutlineColor(), o0, 6), H.INSTANCE.getTextFieldDisabledOutlineOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v35 = (v26 & 0x200) == 0 ? v8 : I.getValue(H.INSTANCE.getTextFieldErrorOutlineColor(), o0, 6);
        long v36 = (v26 & 0x400) == 0 ? v9 : I.getValue(H.INSTANCE.getTextFieldFocusLeadingIconColor(), o0, 6);
        long v37 = (v26 & 0x800) == 0 ? v10 : I.getValue(H.INSTANCE.getTextFieldLeadingIconColor(), o0, 6);
        long v38 = (v26 & 0x1000) == 0 ? v11 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getTextFieldDisabledLeadingIconColor(), o0, 6), H.INSTANCE.getTextFieldDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v39 = (v26 & 0x2000) == 0 ? v12 : I.getValue(H.INSTANCE.getTextFieldErrorLeadingIconColor(), o0, 6);
        long v40 = (v26 & 0x4000) == 0 ? v13 : I.getValue(H.INSTANCE.getTextFieldFocusTrailingIconColor(), o0, 6);
        long v41 = (0x8000 & v26) == 0 ? v14 : I.getValue(H.INSTANCE.getTextFieldTrailingIconColor(), o0, 6);
        long v42 = (0x10000 & v26) == 0 ? v15 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getTextFieldDisabledTrailingIconColor(), o0, 6), H.INSTANCE.getTextFieldDisabledTrailingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v43 = (0x20000 & v26) == 0 ? v16 : I.getValue(H.INSTANCE.getTextFieldErrorTrailingIconColor(), o0, 6);
        long v44 = (0x40000 & v26) == 0 ? v17 : I.getValue(H.INSTANCE.getFieldFocusLabelTextColor(), o0, 6);
        long v45 = (0x80000 & v26) == 0 ? v18 : I.getValue(H.INSTANCE.getFieldLabelTextColor(), o0, 6);
        long v46 = (0x100000 & v26) == 0 ? v19 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledLabelTextColor(), o0, 6), H.INSTANCE.getFieldDisabledLabelTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v47 = (0x200000 & v26) == 0 ? v20 : I.getValue(H.INSTANCE.getFieldErrorLabelTextColor(), o0, 6);
        long v48 = (0x400000 & v26) == 0 ? v21 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        return (v26 & 0x800000) == 0 ? this.outlinedTextFieldColors-FD9MK7s(v27, v27, v28, v27, v29, v29, v29, v29, v30, v31, w1, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v48, v22, v48, I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), o0, v23 & 14 | v23 << 3 & 0x70 | v23 << 3 & 0x380 | v23 << 9 & 0x1C00 | v23 << 6 & 0xE000 | v23 << 9 & 0x70000 | v23 << 12 & 0x380000 | v23 << 15 & 0x1C00000 | v23 << 15 & 0xE000000 | v23 << 15 & 0x70000000, v23 >> 15 & 0xFFFE | v24 << 15 & 0x70000 | v24 << 15 & 0x380000 | v24 << 15 & 0x1C00000 | v24 << 15 & 0xE000000 | v24 << 15 & 0x70000000, v24 >> 15 & 0xFFFE | v25 << 15 & 0x70000 | v25 << 15 & 0x380000 | v25 << 15 & 0x1C00000 | v25 << 18 & 0xE000000 | v25 << 18 & 0x70000000, v25 >> 6 & 14 | v25 << 15 & 0x70000000, 0, 0) : this.outlinedTextFieldColors-FD9MK7s(v27, v27, v28, v27, v29, v29, v29, v29, v30, v31, w1, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v48, b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledInputTextColor(), o0, 6), H.INSTANCE.getFieldDisabledInputTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), v48, I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), o0, v23 & 14 | v23 << 3 & 0x70 | v23 << 3 & 0x380 | v23 << 9 & 0x1C00 | v23 << 6 & 0xE000 | v23 << 9 & 0x70000 | v23 << 12 & 0x380000 | v23 << 15 & 0x1C00000 | v23 << 15 & 0xE000000 | v23 << 15 & 0x70000000, v23 >> 15 & 0xFFFE | v24 << 15 & 0x70000 | v24 << 15 & 0x380000 | v24 << 15 & 0x1C00000 | v24 << 15 & 0xE000000 | v24 << 15 & 0x70000000, v24 >> 15 & 0xFFFE | v25 << 15 & 0x70000 | v25 << 15 & 0x380000 | v25 << 15 & 0x1C00000 | v25 << 18 & 0xE000000 | v25 << 18 & 0x70000000, v25 >> 6 & 14 | v25 << 15 & 0x70000000, 0, 0);
    }

    @f
    public final TextFieldColors outlinedTextFieldColors-tN0la-I(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, W w0, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, long v24, long v25, long v26, long v27, long v28, long v29, long v30, long v31, long v32, long v33, long v34, long v35, o o0, int v36, int v37, int v38, int v39, int v40, int v41) {
        long v42 = (v40 & 1) == 0 ? v : I.getValue(H.INSTANCE.getFieldFocusInputTextColor(), o0, 6);
        long v43 = (v40 & 2) == 0 ? v1 : I.getValue(H.INSTANCE.getFieldInputTextColor(), o0, 6);
        long v44 = (v40 & 4) == 0 ? v2 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledInputTextColor(), o0, 6), H.INSTANCE.getFieldDisabledInputTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v45 = (v40 & 8) == 0 ? v3 : I.getValue(H.INSTANCE.getFieldErrorInputTextColor(), o0, 6);
        long v46 = (v40 & 16) == 0 ? v4 : b0.Companion.getTransparent-0d7_KjU();
        long v47 = (v40 & 0x20) == 0 ? v5 : b0.Companion.getTransparent-0d7_KjU();
        long v48 = (v40 & 0x40) == 0 ? v6 : I.getValue(H.INSTANCE.getTextFieldCaretColor(), o0, 6);
        long v49 = (v40 & 0x80) == 0 ? v7 : I.getValue(H.INSTANCE.getTextFieldErrorFocusCaretColor(), o0, 6);
        W w1 = (v40 & 0x100) == 0 ? w0 : ((W)((s)o0).consume(X.getLocalTextSelectionColors()));
        long v50 = (v40 & 0x200) == 0 ? v8 : I.getValue(H.INSTANCE.getTextFieldFocusOutlineColor(), o0, 6);
        long v51 = (v40 & 0x400) == 0 ? v9 : I.getValue(H.INSTANCE.getTextFieldOutlineColor(), o0, 6);
        long v52 = (v40 & 0x800) == 0 ? v10 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getTextFieldDisabledOutlineColor(), o0, 6), H.INSTANCE.getTextFieldDisabledOutlineOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v53 = (v40 & 0x1000) == 0 ? v11 : I.getValue(H.INSTANCE.getTextFieldErrorOutlineColor(), o0, 6);
        long v54 = (v40 & 0x2000) == 0 ? v12 : I.getValue(H.INSTANCE.getTextFieldFocusLeadingIconColor(), o0, 6);
        long v55 = (v40 & 0x4000) == 0 ? v13 : I.getValue(H.INSTANCE.getTextFieldLeadingIconColor(), o0, 6);
        long v56 = (0x8000 & v40) == 0 ? v14 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getTextFieldDisabledLeadingIconColor(), o0, 6), H.INSTANCE.getTextFieldDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v57 = (0x10000 & v40) == 0 ? v15 : I.getValue(H.INSTANCE.getTextFieldErrorLeadingIconColor(), o0, 6);
        long v58 = (0x20000 & v40) == 0 ? v16 : I.getValue(H.INSTANCE.getTextFieldFocusTrailingIconColor(), o0, 6);
        long v59 = (0x40000 & v40) == 0 ? v17 : I.getValue(H.INSTANCE.getTextFieldTrailingIconColor(), o0, 6);
        long v60 = (0x80000 & v40) == 0 ? v18 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getTextFieldDisabledTrailingIconColor(), o0, 6), H.INSTANCE.getTextFieldDisabledTrailingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v61 = (0x100000 & v40) == 0 ? v19 : I.getValue(H.INSTANCE.getTextFieldErrorTrailingIconColor(), o0, 6);
        long v62 = (0x200000 & v40) == 0 ? v20 : I.getValue(H.INSTANCE.getFieldFocusLabelTextColor(), o0, 6);
        long v63 = (0x400000 & v40) == 0 ? v21 : I.getValue(H.INSTANCE.getFieldLabelTextColor(), o0, 6);
        long v64 = (0x800000 & v40) == 0 ? v22 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledLabelTextColor(), o0, 6), H.INSTANCE.getFieldDisabledLabelTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v65 = (0x1000000 & v40) == 0 ? v23 : I.getValue(H.INSTANCE.getFieldErrorLabelTextColor(), o0, 6);
        long v66 = (0x2000000 & v40) == 0 ? v24 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v67 = (0x4000000 & v40) == 0 ? v25 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v68 = (0x8000000 & v40) == 0 ? v26 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v69 = (0x10000000 & v40) == 0 ? v27 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v70 = (0x20000000 & v40) == 0 ? v28 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v71 = (v40 & 0x40000000) == 0 ? v29 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v72 = (v41 & 1) == 0 ? v30 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v73 = (v41 & 2) == 0 ? v31 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v74 = (v41 & 4) == 0 ? v32 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v75 = (v41 & 8) == 0 ? v33 : I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v76 = (v41 & 16) == 0 ? v34 : b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        return (v41 & 0x20) == 0 ? this.outlinedTextFieldColors-FD9MK7s(v42, v43, v44, v45, v46, v46, v46, v47, v48, v49, w1, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, v74, v75, v76, v35, o0, 0xFFFE & v36 | v36 << 3 & 0x70000 | v36 << 6 & 0x380000 | v36 << 6 & 0x1C00000 | v36 << 6 & 0xE000000 | v36 << 6 & 0x70000000, v36 >> 24 & 0x7E | v37 << 6 & 0x380 | v37 << 6 & 0x1C00 | v37 << 6 & 0xE000 | v37 << 6 & 0x70000 | v37 << 6 & 0x380000 | v37 << 6 & 0x1C00000 | v37 << 6 & 0xE000000 | v37 << 6 & 0x70000000, v37 >> 24 & 0x7E | v38 << 6 & 0x380 | v38 << 6 & 0x1C00 | v38 << 6 & 0xE000 | v38 << 6 & 0x70000 | v38 << 6 & 0x380000 | v38 << 6 & 0x1C00000 | v38 << 6 & 0xE000000 | v38 << 6 & 0x70000000, v38 >> 24 & 0x7E | v39 << 6 & 0x380 | v39 << 6 & 0x1C00 | v39 << 6 & 0xE000 | v39 << 6 & 0x70000 | v39 << 6 & 0x380000 | v39 << 6 & 0x1C00000 | v39 << 6 & 0xE000000 | v39 << 6 & 0x70000000, 0, 0) : this.outlinedTextFieldColors-FD9MK7s(v42, v43, v44, v45, v46, v46, v46, v47, v48, v49, w1, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, v74, v75, v76, I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), o0, 0xFFFE & v36 | v36 << 3 & 0x70000 | v36 << 6 & 0x380000 | v36 << 6 & 0x1C00000 | v36 << 6 & 0xE000000 | v36 << 6 & 0x70000000, v36 >> 24 & 0x7E | v37 << 6 & 0x380 | v37 << 6 & 0x1C00 | v37 << 6 & 0xE000 | v37 << 6 & 0x70000 | v37 << 6 & 0x380000 | v37 << 6 & 0x1C00000 | v37 << 6 & 0xE000000 | v37 << 6 & 0x70000000, v37 >> 24 & 0x7E | v38 << 6 & 0x380 | v38 << 6 & 0x1C00 | v38 << 6 & 0xE000 | v38 << 6 & 0x70000 | v38 << 6 & 0x380000 | v38 << 6 & 0x1C00000 | v38 << 6 & 0xE000000 | v38 << 6 & 0x70000000, v38 >> 24 & 0x7E | v39 << 6 & 0x380 | v39 << 6 & 0x1C00 | v39 << 6 & 0xE000 | v39 << 6 & 0x70000 | v39 << 6 & 0x380000 | v39 << 6 & 0x1C00000 | v39 << 6 & 0xE000000 | v39 << 6 & 0x70000000, 0, 0);
    }

    public final u popupProperties-pR6Bxps$material3_release(String s, o o0, int v) {
        a2 a20 = AccessibilityServiceStateProvider_androidKt.rememberAccessibilityServiceState(false, false, o0, 0, 3);
        int v1 = ((Boolean)a20.getValue()).booleanValue() ? 0x60000 : 0x60020;
        if(Y0.equals-impl0(s, Y0.Companion.getPrimaryEditable-Mg6Rgbw()) || Y0.equals-impl0(s, Y0.Companion.getSecondaryEditable-Mg6Rgbw()) && !((Boolean)a20.getValue()).booleanValue()) {
            v1 |= 8;
        }
        return new u(v1, false, false, false, false, false, 62, null);
    }

    public final TextFieldColors textFieldColors-FD9MK7s(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, W w0, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, long v24, long v25, long v26, long v27, long v28, long v29, long v30, long v31, long v32, long v33, long v34, long v35, long v36, long v37, o o0, int v38, int v39, int v40, int v41, int v42, int v43) {
        long v44 = (v42 & 1) == 0 ? v : I.getValue(r.INSTANCE.getFieldFocusInputTextColor(), o0, 6);
        long v45 = (v42 & 2) == 0 ? v1 : I.getValue(r.INSTANCE.getFieldInputTextColor(), o0, 6);
        long v46 = (v42 & 4) == 0 ? v2 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getFieldDisabledInputTextColor(), o0, 6), r.INSTANCE.getFieldDisabledInputTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v47 = (v42 & 8) == 0 ? v3 : I.getValue(r.INSTANCE.getFieldErrorInputTextColor(), o0, 6);
        long v48 = (v42 & 16) == 0 ? v4 : I.getValue(r.INSTANCE.getTextFieldContainerColor(), o0, 6);
        long v49 = (v42 & 0x20) == 0 ? v5 : I.getValue(r.INSTANCE.getTextFieldContainerColor(), o0, 6);
        long v50 = (v42 & 0x40) == 0 ? v6 : I.getValue(r.INSTANCE.getTextFieldContainerColor(), o0, 6);
        long v51 = (v42 & 0x80) == 0 ? v7 : I.getValue(r.INSTANCE.getTextFieldContainerColor(), o0, 6);
        long v52 = (v42 & 0x100) == 0 ? v8 : I.getValue(r.INSTANCE.getTextFieldCaretColor(), o0, 6);
        long v53 = (v42 & 0x200) == 0 ? v9 : I.getValue(r.INSTANCE.getTextFieldErrorFocusCaretColor(), o0, 6);
        W w1 = (v42 & 0x400) == 0 ? w0 : ((W)((s)o0).consume(X.getLocalTextSelectionColors()));
        long v54 = (v42 & 0x800) == 0 ? v10 : I.getValue(r.INSTANCE.getTextFieldFocusActiveIndicatorColor(), o0, 6);
        long v55 = (v42 & 0x1000) == 0 ? v11 : I.getValue(r.INSTANCE.getTextFieldActiveIndicatorColor(), o0, 6);
        long v56 = (v42 & 0x2000) == 0 ? v12 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getTextFieldDisabledActiveIndicatorColor(), o0, 6), r.INSTANCE.getTextFieldDisabledActiveIndicatorOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v57 = (v42 & 0x4000) == 0 ? v13 : I.getValue(r.INSTANCE.getTextFieldErrorActiveIndicatorColor(), o0, 6);
        long v58 = (0x8000 & v42) == 0 ? v14 : I.getValue(r.INSTANCE.getTextFieldFocusLeadingIconColor(), o0, 6);
        long v59 = (0x10000 & v42) == 0 ? v15 : I.getValue(r.INSTANCE.getTextFieldLeadingIconColor(), o0, 6);
        long v60 = (0x20000 & v42) == 0 ? v16 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getTextFieldDisabledLeadingIconColor(), o0, 6), r.INSTANCE.getTextFieldDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v61 = (0x40000 & v42) == 0 ? v17 : I.getValue(r.INSTANCE.getTextFieldErrorLeadingIconColor(), o0, 6);
        long v62 = (0x80000 & v42) == 0 ? v18 : I.getValue(r.INSTANCE.getTextFieldFocusTrailingIconColor(), o0, 6);
        long v63 = (0x100000 & v42) == 0 ? v19 : I.getValue(r.INSTANCE.getTextFieldTrailingIconColor(), o0, 6);
        long v64 = (0x200000 & v42) == 0 ? v20 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getTextFieldDisabledTrailingIconColor(), o0, 6), r.INSTANCE.getTextFieldDisabledTrailingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v65 = (0x400000 & v42) == 0 ? v21 : I.getValue(r.INSTANCE.getTextFieldErrorTrailingIconColor(), o0, 6);
        long v66 = (0x800000 & v42) == 0 ? v22 : I.getValue(r.INSTANCE.getFieldFocusLabelTextColor(), o0, 6);
        long v67 = (0x1000000 & v42) == 0 ? v23 : I.getValue(r.INSTANCE.getFieldLabelTextColor(), o0, 6);
        long v68 = (0x2000000 & v42) == 0 ? v24 : I.getValue(r.INSTANCE.getFieldDisabledLabelTextColor(), o0, 6);
        long v69 = (0x4000000 & v42) == 0 ? v25 : I.getValue(r.INSTANCE.getFieldErrorLabelTextColor(), o0, 6);
        long v70 = (0x8000000 & v42) == 0 ? v26 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v71 = (0x10000000 & v42) == 0 ? v27 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v72 = (0x20000000 & v42) == 0 ? v28 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), r.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v73 = (v42 & 0x40000000) == 0 ? v29 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v74 = (v43 & 1) == 0 ? v30 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v75 = (v43 & 2) == 0 ? v31 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v76 = (v43 & 4) == 0 ? v32 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), r.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v77 = (v43 & 8) == 0 ? v33 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v78 = (v43 & 16) == 0 ? v34 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v79 = (v43 & 0x20) == 0 ? v35 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v80 = (v43 & 0x40) == 0 ? v36 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), r.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        if((v43 & 0x80) != 0) {
            long v81 = I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
            return TextFieldDefaults.INSTANCE.colors-0hiis_0(v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, w1, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, 0L, 0L, 0L, 0L, v74, v75, v76, v77, v78, v79, v80, v81, o0, v38 & 0x7FFFFFFE, v39 & 0x7FFFFFFE, v40 & 0x7FFFFFFE, v41 & 14 | 0x70000 & v41 << 12 | 0x380000 & v41 << 12 | 0x1C00000 & v41 << 12 | 0xE000000 & v41 << 12 | v41 << 12 & 0x70000000, v41 >> 18 & 14 | 0xC00 | v41 >> 18 & 0x70 | v41 >> 18 & 0x380, 0, 15);
        }
        return TextFieldDefaults.INSTANCE.colors-0hiis_0(v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, w1, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, 0L, 0L, 0L, 0L, v74, v75, v76, v77, v78, v79, v80, v37, o0, v38 & 0x7FFFFFFE, v39 & 0x7FFFFFFE, v40 & 0x7FFFFFFE, v41 & 14 | 0x70000 & v41 << 12 | 0x380000 & v41 << 12 | 0x1C00000 & v41 << 12 | 0xE000000 & v41 << 12 | v41 << 12 & 0x70000000, v41 >> 18 & 14 | 0xC00 | v41 >> 18 & 0x70 | v41 >> 18 & 0x380, 0, 15);
    }

    @f
    public final TextFieldColors textFieldColors-St-qZLY(long v, long v1, long v2, long v3, long v4, W w0, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, o o0, int v23, int v24, int v25, int v26) {
        long v27 = (v26 & 1) == 0 ? v : I.getValue(r.INSTANCE.getFieldInputTextColor(), o0, 6);
        long v28 = (v26 & 2) == 0 ? v1 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getFieldDisabledInputTextColor(), o0, 6), r.INSTANCE.getFieldDisabledInputTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v29 = (v26 & 4) == 0 ? v2 : I.getValue(r.INSTANCE.getTextFieldContainerColor(), o0, 6);
        long v30 = (v26 & 8) == 0 ? v3 : I.getValue(r.INSTANCE.getTextFieldCaretColor(), o0, 6);
        long v31 = (v26 & 16) == 0 ? v4 : I.getValue(r.INSTANCE.getTextFieldErrorFocusCaretColor(), o0, 6);
        W w1 = (v26 & 0x20) == 0 ? w0 : ((W)((s)o0).consume(X.getLocalTextSelectionColors()));
        long v32 = (v26 & 0x40) == 0 ? v5 : I.getValue(r.INSTANCE.getTextFieldFocusActiveIndicatorColor(), o0, 6);
        long v33 = (v26 & 0x80) == 0 ? v6 : I.getValue(r.INSTANCE.getTextFieldActiveIndicatorColor(), o0, 6);
        long v34 = (v26 & 0x100) == 0 ? v7 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getTextFieldDisabledActiveIndicatorColor(), o0, 6), r.INSTANCE.getTextFieldDisabledActiveIndicatorOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v35 = (v26 & 0x200) == 0 ? v8 : I.getValue(r.INSTANCE.getTextFieldErrorActiveIndicatorColor(), o0, 6);
        long v36 = (v26 & 0x400) == 0 ? v9 : I.getValue(r.INSTANCE.getTextFieldFocusLeadingIconColor(), o0, 6);
        long v37 = (v26 & 0x800) == 0 ? v10 : I.getValue(r.INSTANCE.getTextFieldLeadingIconColor(), o0, 6);
        long v38 = (v26 & 0x1000) == 0 ? v11 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getTextFieldDisabledLeadingIconColor(), o0, 6), r.INSTANCE.getTextFieldDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v39 = (v26 & 0x2000) == 0 ? v12 : I.getValue(r.INSTANCE.getTextFieldErrorLeadingIconColor(), o0, 6);
        long v40 = (v26 & 0x4000) == 0 ? v13 : I.getValue(r.INSTANCE.getTextFieldFocusTrailingIconColor(), o0, 6);
        long v41 = (0x8000 & v26) == 0 ? v14 : I.getValue(r.INSTANCE.getTextFieldTrailingIconColor(), o0, 6);
        long v42 = (0x10000 & v26) == 0 ? v15 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getTextFieldDisabledTrailingIconColor(), o0, 6), r.INSTANCE.getTextFieldDisabledTrailingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v43 = (0x20000 & v26) == 0 ? v16 : I.getValue(r.INSTANCE.getTextFieldErrorTrailingIconColor(), o0, 6);
        long v44 = (0x40000 & v26) == 0 ? v17 : I.getValue(r.INSTANCE.getFieldFocusLabelTextColor(), o0, 6);
        long v45 = (0x80000 & v26) == 0 ? v18 : I.getValue(r.INSTANCE.getFieldLabelTextColor(), o0, 6);
        long v46 = (0x100000 & v26) == 0 ? v19 : I.getValue(r.INSTANCE.getFieldDisabledLabelTextColor(), o0, 6);
        long v47 = (0x200000 & v26) == 0 ? v20 : I.getValue(r.INSTANCE.getFieldErrorLabelTextColor(), o0, 6);
        long v48 = (0x400000 & v26) == 0 ? v21 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        return (v26 & 0x800000) == 0 ? this.textFieldColors-FD9MK7s(v27, v27, v28, v27, v29, v29, v29, v29, v30, v31, w1, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v48, v22, v48, I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), o0, v23 & 14 | v23 << 3 & 0x70 | v23 << 3 & 0x380 | v23 << 9 & 0x1C00 | v23 << 6 & 0xE000 | v23 << 9 & 0x70000 | v23 << 12 & 0x380000 | v23 << 15 & 0x1C00000 | v23 << 15 & 0xE000000 | v23 << 15 & 0x70000000, v23 >> 15 & 0xFFFE | v24 << 15 & 0x70000 | v24 << 15 & 0x380000 | v24 << 15 & 0x1C00000 | v24 << 15 & 0xE000000 | v24 << 15 & 0x70000000, v24 >> 15 & 0xFFFE | v25 << 15 & 0x70000 | v25 << 15 & 0x380000 | v25 << 15 & 0x1C00000 | v25 << 18 & 0xE000000 | v25 << 18 & 0x70000000, v25 >> 6 & 14 | v25 << 15 & 0x70000000, 0, 0) : this.textFieldColors-FD9MK7s(v27, v27, v28, v27, v29, v29, v29, v29, v30, v31, w1, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v48, b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getFieldDisabledInputTextColor(), o0, 6), r.INSTANCE.getFieldDisabledInputTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), v48, I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), b0.copy-wmQWz5c$default(I.getValue(H.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), H.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.getValue(H.INSTANCE.getFieldSupportingTextColor(), o0, 6), o0, v23 & 14 | v23 << 3 & 0x70 | v23 << 3 & 0x380 | v23 << 9 & 0x1C00 | v23 << 6 & 0xE000 | v23 << 9 & 0x70000 | v23 << 12 & 0x380000 | v23 << 15 & 0x1C00000 | v23 << 15 & 0xE000000 | v23 << 15 & 0x70000000, v23 >> 15 & 0xFFFE | v24 << 15 & 0x70000 | v24 << 15 & 0x380000 | v24 << 15 & 0x1C00000 | v24 << 15 & 0xE000000 | v24 << 15 & 0x70000000, v24 >> 15 & 0xFFFE | v25 << 15 & 0x70000 | v25 << 15 & 0x380000 | v25 << 15 & 0x1C00000 | v25 << 18 & 0xE000000 | v25 << 18 & 0x70000000, v25 >> 6 & 14 | v25 << 15 & 0x70000000, 0, 0);
    }

    @f
    public final TextFieldColors textFieldColors-tN0la-I(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, W w0, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, long v24, long v25, long v26, long v27, long v28, long v29, long v30, long v31, long v32, long v33, long v34, long v35, o o0, int v36, int v37, int v38, int v39, int v40, int v41) {
        long v42 = (v40 & 1) == 0 ? v : I.getValue(r.INSTANCE.getFieldFocusInputTextColor(), o0, 6);
        long v43 = (v40 & 2) == 0 ? v1 : I.getValue(r.INSTANCE.getFieldInputTextColor(), o0, 6);
        long v44 = (v40 & 4) == 0 ? v2 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getFieldDisabledInputTextColor(), o0, 6), r.INSTANCE.getFieldDisabledInputTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v45 = (v40 & 8) == 0 ? v3 : I.getValue(r.INSTANCE.getFieldErrorInputTextColor(), o0, 6);
        long v46 = (v40 & 16) == 0 ? v4 : I.getValue(r.INSTANCE.getTextFieldContainerColor(), o0, 6);
        long v47 = (v40 & 0x20) == 0 ? v5 : I.getValue(r.INSTANCE.getTextFieldContainerColor(), o0, 6);
        long v48 = (v40 & 0x40) == 0 ? v6 : I.getValue(r.INSTANCE.getTextFieldCaretColor(), o0, 6);
        long v49 = (v40 & 0x80) == 0 ? v7 : I.getValue(r.INSTANCE.getTextFieldErrorFocusCaretColor(), o0, 6);
        W w1 = (v40 & 0x100) == 0 ? w0 : ((W)((s)o0).consume(X.getLocalTextSelectionColors()));
        long v50 = (v40 & 0x200) == 0 ? v8 : I.getValue(r.INSTANCE.getTextFieldFocusActiveIndicatorColor(), o0, 6);
        long v51 = (v40 & 0x400) == 0 ? v9 : I.getValue(r.INSTANCE.getTextFieldActiveIndicatorColor(), o0, 6);
        long v52 = (v40 & 0x800) == 0 ? v10 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getTextFieldDisabledActiveIndicatorColor(), o0, 6), r.INSTANCE.getTextFieldDisabledActiveIndicatorOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v53 = (v40 & 0x1000) == 0 ? v11 : I.getValue(r.INSTANCE.getTextFieldErrorActiveIndicatorColor(), o0, 6);
        long v54 = (v40 & 0x2000) == 0 ? v12 : I.getValue(r.INSTANCE.getTextFieldFocusLeadingIconColor(), o0, 6);
        long v55 = (v40 & 0x4000) == 0 ? v13 : I.getValue(r.INSTANCE.getTextFieldLeadingIconColor(), o0, 6);
        long v56 = (0x8000 & v40) == 0 ? v14 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getTextFieldDisabledLeadingIconColor(), o0, 6), r.INSTANCE.getTextFieldDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v57 = (0x10000 & v40) == 0 ? v15 : I.getValue(r.INSTANCE.getTextFieldErrorLeadingIconColor(), o0, 6);
        long v58 = (0x20000 & v40) == 0 ? v16 : I.getValue(r.INSTANCE.getTextFieldFocusTrailingIconColor(), o0, 6);
        long v59 = (0x40000 & v40) == 0 ? v17 : I.getValue(r.INSTANCE.getTextFieldTrailingIconColor(), o0, 6);
        long v60 = (0x80000 & v40) == 0 ? v18 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getTextFieldDisabledTrailingIconColor(), o0, 6), r.INSTANCE.getTextFieldDisabledTrailingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v61 = (0x100000 & v40) == 0 ? v19 : I.getValue(r.INSTANCE.getTextFieldErrorTrailingIconColor(), o0, 6);
        long v62 = (0x200000 & v40) == 0 ? v20 : I.getValue(r.INSTANCE.getFieldFocusLabelTextColor(), o0, 6);
        long v63 = (0x400000 & v40) == 0 ? v21 : I.getValue(r.INSTANCE.getFieldLabelTextColor(), o0, 6);
        long v64 = (0x800000 & v40) == 0 ? v22 : I.getValue(r.INSTANCE.getFieldDisabledLabelTextColor(), o0, 6);
        long v65 = (0x1000000 & v40) == 0 ? v23 : I.getValue(r.INSTANCE.getFieldErrorLabelTextColor(), o0, 6);
        long v66 = (0x2000000 & v40) == 0 ? v24 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v67 = (0x4000000 & v40) == 0 ? v25 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v68 = (0x8000000 & v40) == 0 ? v26 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), r.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v69 = (0x10000000 & v40) == 0 ? v27 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v70 = (0x20000000 & v40) == 0 ? v28 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v71 = (v40 & 0x40000000) == 0 ? v29 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v72 = (v41 & 1) == 0 ? v30 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), r.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        long v73 = (v41 & 2) == 0 ? v31 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v74 = (v41 & 4) == 0 ? v32 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v75 = (v41 & 8) == 0 ? v33 : I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6);
        long v76 = (v41 & 16) == 0 ? v34 : b0.copy-wmQWz5c$default(I.getValue(r.INSTANCE.getFieldDisabledSupportingTextColor(), o0, 6), r.INSTANCE.getFieldDisabledSupportingTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        return (v41 & 0x20) == 0 ? this.textFieldColors-FD9MK7s(v42, v43, v44, v45, v46, v46, v46, v47, v48, v49, w1, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, v74, v75, v76, v35, o0, 0xFFFE & v36 | v36 << 3 & 0x70000 | v36 << 6 & 0x380000 | v36 << 6 & 0x1C00000 | v36 << 6 & 0xE000000 | v36 << 6 & 0x70000000, v36 >> 24 & 0x7E | v37 << 6 & 0x380 | v37 << 6 & 0x1C00 | v37 << 6 & 0xE000 | v37 << 6 & 0x70000 | v37 << 6 & 0x380000 | v37 << 6 & 0x1C00000 | v37 << 6 & 0xE000000 | v37 << 6 & 0x70000000, v37 >> 24 & 0x7E | v38 << 6 & 0x380 | v38 << 6 & 0x1C00 | v38 << 6 & 0xE000 | v38 << 6 & 0x70000 | v38 << 6 & 0x380000 | v38 << 6 & 0x1C00000 | v38 << 6 & 0xE000000 | v38 << 6 & 0x70000000, v38 >> 24 & 0x7E | v39 << 6 & 0x380 | v39 << 6 & 0x1C00 | v39 << 6 & 0xE000 | v39 << 6 & 0x70000 | v39 << 6 & 0x380000 | v39 << 6 & 0x1C00000 | v39 << 6 & 0xE000000 | v39 << 6 & 0x70000000, 0, 0) : this.textFieldColors-FD9MK7s(v42, v43, v44, v45, v46, v46, v46, v47, v48, v49, w1, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, v74, v75, v76, I.getValue(r.INSTANCE.getFieldSupportingTextColor(), o0, 6), o0, 0xFFFE & v36 | v36 << 3 & 0x70000 | v36 << 6 & 0x380000 | v36 << 6 & 0x1C00000 | v36 << 6 & 0xE000000 | v36 << 6 & 0x70000000, v36 >> 24 & 0x7E | v37 << 6 & 0x380 | v37 << 6 & 0x1C00 | v37 << 6 & 0xE000 | v37 << 6 & 0x70000 | v37 << 6 & 0x380000 | v37 << 6 & 0x1C00000 | v37 << 6 & 0xE000000 | v37 << 6 & 0x70000000, v37 >> 24 & 0x7E | v38 << 6 & 0x380 | v38 << 6 & 0x1C00 | v38 << 6 & 0xE000 | v38 << 6 & 0x70000 | v38 << 6 & 0x380000 | v38 << 6 & 0x1C00000 | v38 << 6 & 0xE000000 | v38 << 6 & 0x70000000, v38 >> 24 & 0x7E | v39 << 6 & 0x380 | v39 << 6 & 0x1C00 | v39 << 6 & 0xE000 | v39 << 6 & 0x70000 | v39 << 6 & 0x380000 | v39 << 6 & 0x1C00000 | v39 << 6 & 0xE000000 | v39 << 6 & 0x70000000, 0, 0);
    }
}

