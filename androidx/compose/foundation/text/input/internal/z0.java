package androidx.compose.foundation.text.input.internal;

import B.e;
import androidx.compose.runtime.M1;
import androidx.compose.ui.text.k0;

public final class z0 {
    public static final y0 Companion;
    public final TransformedTextFieldState a;
    public final k0 b;
    public final boolean c;
    public final boolean d;
    public static final x0 e;

    static {
        z0.Companion = new y0(null);
        z0.e = new x0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public z0(TransformedTextFieldState transformedTextFieldState0, k0 k00, boolean z, boolean z1) {
        super();
        this.a = transformedTextFieldState0;
        this.b = k00;
        this.c = z;
        this.d = z1;
    }

    public static final M1 access$getMutationPolicy$cp() {
        return z0.e;
    }

    public final boolean getSingleLine() {
        return this.c;
    }

    public final boolean getSoftWrap() {
        return this.d;
    }

    public final TransformedTextFieldState getTextFieldState() {
        return this.a;
    }

    public final k0 getTextStyle() {
        return this.b;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("NonMeasureInputs(textFieldState=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", textStyle=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", singleLine=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", softWrap=");
        return e.s(stringBuilder0, this.d, ')');
    }
}

