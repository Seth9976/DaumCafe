package androidx.compose.foundation.text.input.internal.selection;

import O.i;
import O.j;
import Z7.B;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.input.internal.C0;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.selection.G;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import g0.A;
import kotlin.NoWhenBranchMatchedException;

public abstract class g {
    public static final long calculateSelectionMagnifierCenterAndroid-hUlJWOE(TransformedTextFieldState transformedTextFieldState0, TextFieldSelectionState textFieldSelectionState0, TextLayoutState textLayoutState0, long v) {
        int v4;
        long v1 = textFieldSelectionState0.getHandleDragPosition-F1C5BW0();
        if(!j.isUnspecified-k-4lQ0M(v1) && transformedTextFieldState0.getVisualText().length() != 0) {
            long v2 = transformedTextFieldState0.getVisualText().getSelection-d9O1mEE();
            Handle handle0 = textFieldSelectionState0.getDraggingHandle();
            int v3 = handle0 == null ? -1 : f.$EnumSwitchMapping$0[handle0.ordinal()];
            if(v3 != -1) {
                if(v3 == 1 || v3 == 2) {
                    v4 = h0.getStart-impl(v2);
                }
                else {
                    if(v3 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    v4 = h0.getEnd-impl(v2);
                }
                a0 a00 = textLayoutState0.getLayoutResult();
                if(a00 == null) {
                    return i.Companion.getUnspecified-F1C5BW0();
                }
                float f = i.getX-impl(v1);
                int v5 = a00.getLineForOffset(v4);
                float f1 = a00.getLineLeft(v5);
                float f2 = a00.getLineRight(v5);
                float f3 = B.coerceIn(f, Math.min(f1, f2), Math.max(f1, f2));
                if(!A.equals-impl0(v, A.Companion.getZero-YbymL2g()) && Math.abs(f - f3) > ((float)(A.getWidth-impl(v) / 2))) {
                    return i.Companion.getUnspecified-F1C5BW0();
                }
                float f4 = a00.getLineTop(v5);
                long v6 = j.Offset(f3, (a00.getLineBottom(v5) - f4) / 2.0f + f4);
                N n0 = textLayoutState0.getTextLayoutNodeCoordinates();
                if(n0 != null) {
                    if(!n0.isAttached()) {
                        n0 = null;
                    }
                    if(n0 != null) {
                        v6 = C0.coerceIn-3MmeM6k(v6, G.visibleBounds(n0));
                    }
                }
                return C0.fromTextLayoutToCore-Uv8p0NA(textLayoutState0, v6);
            }
            return i.Companion.getUnspecified-F1C5BW0();
        }
        return i.Companion.getUnspecified-F1C5BW0();
    }
}

