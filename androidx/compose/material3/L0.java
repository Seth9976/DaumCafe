package androidx.compose.material3;

import Z7.B;
import androidx.compose.animation.j0;
import androidx.compose.material3.internal.t;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.input.i0;
import androidx.compose.ui.text.input.k0;
import kotlin.text.T;

public final class l0 implements k0 {
    public final t b;
    public final int c;
    public final int d;
    public final int e;
    public final androidx.compose.material3.k0 f;

    public l0(t t0) {
        super();
        this.b = t0;
        this.c = T.indexOf$default(t0.getPatternWithDelimiters(), t0.getDelimiter(), 0, false, 6, null);
        this.d = T.lastIndexOf$default(t0.getPatternWithDelimiters(), t0.getDelimiter(), 0, false, 6, null);
        this.e = t0.getPatternWithoutDelimiters().length();
        this.f = new androidx.compose.material3.k0(this);
    }

    public static final int access$getDateFormatLength$p(l0 l00) {
        return l00.e;
    }

    public static final int access$getFirstDelimiterOffset$p(l0 l00) {
        return l00.c;
    }

    public static final int access$getSecondDelimiterOffset$p(l0 l00) {
        return l00.d;
    }

    @Override  // androidx.compose.ui.text.input.k0
    public i0 filter(i i0) {
        int v = 0;
        String s = i0.getText().length() <= this.e ? i0.getText() : T.substring(i0.getText(), B.until(0, this.e));
        String s1 = "";
        for(int v1 = 0; v < s.length(); ++v1) {
            String s2 = s1 + s.charAt(v);
            if(v1 + 1 == this.c || v1 + 2 == this.d) {
                StringBuilder stringBuilder0 = j0.s(s2);
                stringBuilder0.append(this.b.getDelimiter());
                s1 = stringBuilder0.toString();
            }
            else {
                s1 = s2;
            }
            ++v;
        }
        return new i0(new i(s1, null, null, 6, null), this.f);
    }
}

