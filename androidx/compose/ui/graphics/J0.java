package androidx.compose.ui.graphics;

import U7.l;
import java.util.function.DoubleUnaryOperator;

public final class j0 implements DoubleUnaryOperator {
    public final int a;
    public final l b;

    public j0(l l0, int v) {
        this.a = v;
        this.b = l0;
        super();
    }

    @Override
    public final double applyAsDouble(double f) {
        return ((Number)this.b.invoke(f)).doubleValue();
    }
}

