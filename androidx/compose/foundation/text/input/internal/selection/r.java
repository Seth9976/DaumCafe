package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.J;
import androidx.compose.foundation.text.input.internal.IndexTransformationType;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.WedgeAffinity;
import androidx.compose.ui.text.h0;
import kotlin.NoWhenBranchMatchedException;

public abstract class r {
    public static final int calculateAdjacentCursorPosition(String s, int v, boolean z, TransformedTextFieldState transformedTextFieldState0) {
        IndexTransformationType indexTransformationType0;
        int v1 = z ? J.findFollowingBreak(s, v) : J.findPrecedingBreak(s, v);
        if(v1 == -1) {
            return v;
        }
        long v2 = transformedTextFieldState0.mapFromTransformed--jx7JFs(v1);
        long v3 = transformedTextFieldState0.mapToTransformed-GEjPoXI(v2);
        if(h0.getCollapsed-impl(v2) && h0.getCollapsed-impl(v3)) {
            indexTransformationType0 = IndexTransformationType.Untransformed;
        }
        else if(h0.getCollapsed-impl(v2) || h0.getCollapsed-impl(v3)) {
            indexTransformationType0 = !h0.getCollapsed-impl(v2) || h0.getCollapsed-impl(v3) ? IndexTransformationType.Deletion : IndexTransformationType.Insertion;
        }
        else {
            indexTransformationType0 = IndexTransformationType.Replacement;
        }
        switch(q.$EnumSwitchMapping$0[indexTransformationType0.ordinal()]) {
            case 1: 
            case 2: {
                return v1;
            }
            case 3: {
                return z ? h0.getEnd-impl(v3) : h0.getStart-impl(v3);
            }
            case 4: {
                if(z) {
                    if(v1 == h0.getStart-impl(v3)) {
                        transformedTextFieldState0.setSelectionWedgeAffinity(new androidx.compose.foundation.text.input.internal.h0(WedgeAffinity.Start));
                        return v1;
                    }
                    transformedTextFieldState0.setSelectionWedgeAffinity(new androidx.compose.foundation.text.input.internal.h0(WedgeAffinity.End));
                    return v;
                }
                if(v1 == h0.getEnd-impl(v3)) {
                    transformedTextFieldState0.setSelectionWedgeAffinity(new androidx.compose.foundation.text.input.internal.h0(WedgeAffinity.End));
                    return v1;
                }
                transformedTextFieldState0.setSelectionWedgeAffinity(new androidx.compose.foundation.text.input.internal.h0(WedgeAffinity.Start));
                return v;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

