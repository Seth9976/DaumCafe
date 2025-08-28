package androidx.compose.material3;

import B.a;
import B.b;
import B.d;
import B.k;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.w1;
import kotlin.NoWhenBranchMatchedException;

public abstract class f2 {
    public static final Z0 a;

    static {
        f2.a = CompositionLocalKt.staticCompositionLocalOf(ShapesKt.LocalShapes.1.INSTANCE);
    }

    public static final a bottom(a a0) {
        return a.copy$default(a0, d.CornerSize-0680j_4(0.0f), d.CornerSize-0680j_4(0.0f), null, null, 12, null);
    }

    public static final a end(a a0) {
        return a.copy$default(a0, d.CornerSize-0680j_4(0.0f), null, null, d.CornerSize-0680j_4(0.0f), 6, null);
    }

    public static final w1 fromToken(d2 d20, ShapeKeyTokens shapeKeyTokens0) {
        switch(e2.$EnumSwitchMapping$0[shapeKeyTokens0.ordinal()]) {
            case 1: {
                return d20.getExtraLarge();
            }
            case 2: {
                return f2.top(d20.getExtraLarge());
            }
            case 3: {
                return d20.getExtraSmall();
            }
            case 4: {
                return f2.top(d20.getExtraSmall());
            }
            case 5: {
                return k.getCircleShape();
            }
            case 6: {
                return d20.getLarge();
            }
            case 7: {
                return f2.end(d20.getLarge());
            }
            case 8: {
                return f2.top(d20.getLarge());
            }
            case 9: {
                return d20.getMedium();
            }
            case 10: {
                return m1.getRectangleShape();
            }
            case 11: {
                return d20.getSmall();
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final Z0 getLocalShapes() {
        return f2.a;
    }

    public static final w1 getValue(ShapeKeyTokens shapeKeyTokens0, o o0, int v) {
        return f2.fromToken(W0.INSTANCE.getShapes(o0, 6), shapeKeyTokens0);
    }

    public static final a start(a a0) {
        return a.copy$default(a0, null, d.CornerSize-0680j_4(0.0f), d.CornerSize-0680j_4(0.0f), null, 9, null);
    }

    public static final a top(a a0) {
        b b0 = d.CornerSize-0680j_4(0.0f);
        return a.copy$default(a0, null, null, d.CornerSize-0680j_4(0.0f), b0, 3, null);
    }
}

