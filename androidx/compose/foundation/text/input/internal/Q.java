package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.K;
import androidx.compose.foundation.text.input.l;
import kotlin.jvm.internal.A;

public abstract class q {
    public static final p mask(o o0, char c) {
        return new Z(c);
    }

    public static final CharSequence toVisualText(l l0, p p0, b0 b00) {
        StringBuilder stringBuilder0 = new StringBuilder();
        int v = 0;
        boolean z = false;
        for(int v1 = 0; v < l0.length(); ++v1) {
            int v2 = n.codePointAt(l0, v);
            int v3 = p0.transform(v1, v2);
            int v4 = n.charCount(v2);
            if(v3 != v2) {
                b00.recordEditOperation(stringBuilder0.length(), stringBuilder0.length() + v4, n.charCount(v3));
                z = true;
            }
            K.appendCodePointX(stringBuilder0, v3);
            v += v4;
        }
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return z ? s : l0;
    }
}

