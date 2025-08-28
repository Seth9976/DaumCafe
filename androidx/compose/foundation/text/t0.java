package androidx.compose.foundation.text;

import B.e;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.input.M;
import androidx.compose.ui.text.input.i0;
import androidx.compose.ui.text.input.k0;

public abstract class t0 {
    public static final s0 a;

    static {
        t0.a = new s0(M.Companion.getIdentity(), 0, 0);
    }

    public static final void a(int v, int v1, int v2) {
        if(v < 0 || v > v1) {
            throw new IllegalStateException(e.r(e.t(v2, v, "OffsetMapping.originalToTransformed returned invalid mapping: ", " -> ", " is not in range of transformed text [0, "), v1, ']').toString());
        }
    }

    public static final void access$validateOriginalToTransformed(int v, int v1, int v2) {
        t0.a(v, v1, v2);
    }

    public static final void access$validateTransformedToOriginal(int v, int v1, int v2) {
        t0.b(v, v1, v2);
    }

    public static final void b(int v, int v1, int v2) {
        if(v < 0 || v > v1) {
            throw new IllegalStateException(e.r(e.t(v2, v, "OffsetMapping.transformedToOriginal returned invalid mapping: ", " -> ", " is not in range of original text [0, "), v1, ']').toString());
        }
    }

    public static final i0 filterWithValidation(k0 k00, i i0) {
        i0 i00 = k00.filter(i0);
        t0.throwIfNotValidTransform$default(i00, i0.length(), 0, 2, null);
        return new i0(i00.getText(), new s0(i00.getOffsetMapping(), i0.length(), i00.getText().length()));
    }

    public static final M getValidatingEmptyOffsetMappingIdentity() {
        return t0.a;
    }

    public static final void throwIfNotValidTransform(i0 i00, int v, int v1) {
        int v2 = i00.getText().length();
        int v3 = Math.min(v, v1);
        for(int v5 = 0; v5 < v3; ++v5) {
            t0.a(i00.getOffsetMapping().originalToTransformed(v5), v2, v5);
        }
        t0.a(i00.getOffsetMapping().originalToTransformed(v), v2, v);
        int v6 = Math.min(v2, v1);
        for(int v4 = 0; v4 < v6; ++v4) {
            t0.b(i00.getOffsetMapping().transformedToOriginal(v4), v, v4);
        }
        t0.b(i00.getOffsetMapping().transformedToOriginal(v2), v, v2);
    }

    public static void throwIfNotValidTransform$default(i0 i00, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 100;
        }
        t0.throwIfNotValidTransform(i00, v, v1);
    }
}

