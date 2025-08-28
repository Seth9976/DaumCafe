package androidx.compose.ui.text.input;

import O.l;
import Z7.B;
import android.graphics.Matrix;
import android.os.Build.VERSION;
import android.view.inputmethod.CursorAnchorInfo.Builder;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import g0.A;
import kotlin.f;

public abstract class e {
    public static final boolean a(l l0, float f, float f1) {
        return f <= l0.getRight() && l0.getLeft() <= f && (f1 <= l0.getBottom() && l0.getTop() <= f1);
    }

    @f
    public static final CursorAnchorInfo build(CursorAnchorInfo.Builder cursorAnchorInfo$Builder0, Y y0, M m0, a0 a00, Matrix matrix0, l l0, l l1, boolean z, boolean z1, boolean z2, boolean z3) {
        cursorAnchorInfo$Builder0.reset();
        cursorAnchorInfo$Builder0.setMatrix(matrix0);
        int v = h0.getMin-impl(y0.getSelection-d9O1mEE());
        cursorAnchorInfo$Builder0.setSelectionRange(v, h0.getMax-impl(y0.getSelection-d9O1mEE()));
        if(z && v >= 0) {
            int v1 = m0.originalToTransformed(v);
            l l2 = a00.getCursorRect(v1);
            float f = B.coerceIn(l2.getLeft(), 0.0f, A.getWidth-impl(a00.getSize-YbymL2g()));
            boolean z4 = e.a(l0, f, l2.getTop());
            boolean z5 = e.a(l0, f, l2.getBottom());
            int v2 = 1;
            boolean z6 = a00.getBidiRunDirection(v1) == ResolvedTextDirection.Rtl;
            if(!z4 && !z5) {
                v2 = 0;
            }
            if(!z4 || !z5) {
                v2 |= 2;
            }
            cursorAnchorInfo$Builder0.setInsertionMarkerLocation(f, l2.getTop(), l2.getBottom(), l2.getBottom(), (z6 ? v2 | 4 : v2));
        }
        if(z1) {
            h0 h00 = y0.getComposition-MzsxiRA();
            int v3 = -1;
            int v4 = h00 == null ? -1 : h0.getMin-impl(h00.unbox-impl());
            h0 h01 = y0.getComposition-MzsxiRA();
            if(h01 != null) {
                v3 = h0.getMax-impl(h01.unbox-impl());
            }
            if(v4 >= 0 && v4 < v3) {
                cursorAnchorInfo$Builder0.setComposingText(v4, y0.getText().subSequence(v4, v3));
                int v5 = m0.originalToTransformed(v4);
                int v6 = m0.originalToTransformed(v3);
                float[] arr_f = new float[(v6 - v5) * 4];
                a00.getMultiParagraph().fillBoundingBoxes-8ffj60Q(i0.TextRange(v5, v6), arr_f, 0);
                for(int v7 = v4; v7 < v3; ++v7) {
                    int v8 = m0.originalToTransformed(v7);
                    int v9 = (v8 - v5) * 4;
                    l l3 = new l(arr_f[v9], arr_f[v9 + 1], arr_f[v9 + 2], arr_f[v9 + 3]);
                    boolean z7 = l0.overlaps(l3);
                    if(!e.a(l0, l3.getLeft(), l3.getTop()) || !e.a(l0, l3.getRight(), l3.getBottom())) {
                        z7 |= 2;
                    }
                    int v10 = a00.getBidiRunDirection(v8) == ResolvedTextDirection.Rtl ? z7 | 4 : z7;
                    cursorAnchorInfo$Builder0.addCharacterBounds(v7, l3.getLeft(), l3.getTop(), l3.getRight(), l3.getBottom(), v10);
                }
            }
        }
        int v11 = Build.VERSION.SDK_INT;
        if(v11 >= 33 && z2) {
            c.setEditorBoundsInfo(cursorAnchorInfo$Builder0, l1);
        }
        if(v11 >= 34 && z3) {
            d.addVisibleLineBounds(cursorAnchorInfo$Builder0, a00, l0);
        }
        return cursorAnchorInfo$Builder0.build();
    }

    public static CursorAnchorInfo build$default(CursorAnchorInfo.Builder cursorAnchorInfo$Builder0, Y y0, M m0, a0 a00, Matrix matrix0, l l0, l l1, boolean z, boolean z1, boolean z2, boolean z3, int v, Object object0) {
        boolean z4 = (v & 0x40) == 0 ? z : true;
        boolean z5 = (v & 0x80) == 0 ? z1 : true;
        boolean z6 = (v & 0x100) == 0 ? z2 : true;
        return (v & 0x200) == 0 ? e.build(cursorAnchorInfo$Builder0, y0, m0, a00, matrix0, l0, l1, z4, z5, z6, z3) : e.build(cursorAnchorInfo$Builder0, y0, m0, a00, matrix0, l0, l1, z4, z5, z6, true);
    }
}

