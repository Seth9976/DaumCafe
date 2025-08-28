package androidx.compose.material3;

import androidx.compose.ui.text.input.M;

public final class k0 implements M {
    public final l0 a;

    public k0(l0 l00) {
        super();
        this.a = l00;
    }

    @Override  // androidx.compose.ui.text.input.M
    public int originalToTransformed(int v) {
        l0 l00 = this.a;
        if(v >= l0.access$getFirstDelimiterOffset$p(l00)) {
            if(v < l0.access$getSecondDelimiterOffset$p(l00)) {
                return v + 1;
            }
            return v > l0.access$getDateFormatLength$p(l00) ? l0.access$getDateFormatLength$p(l00) + 2 : v + 2;
        }
        return v;
    }

    @Override  // androidx.compose.ui.text.input.M
    public int transformedToOriginal(int v) {
        l0 l00 = this.a;
        if(v > l0.access$getFirstDelimiterOffset$p(l00) - 1) {
            if(v <= l0.access$getSecondDelimiterOffset$p(l00) - 1) {
                return v - 1;
            }
            return v > l0.access$getDateFormatLength$p(l00) + 1 ? l0.access$getDateFormatLength$p(l00) : v - 2;
        }
        return v;
    }
}

