package androidx.compose.material3;

import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.o;
import androidx.compose.ui.text.k0;
import kotlin.NoWhenBranchMatchedException;

public abstract class a3 {
    public static final Z0 a;

    static {
        a3.a = CompositionLocalKt.staticCompositionLocalOf(TypographyKt.LocalTypography.1.INSTANCE);
    }

    public static final Z0 getLocalTypography() {
        return a3.a;
    }

    public static final k0 getValue(TypographyKeyTokens typographyKeyTokens0, o o0, int v) {
        Y2 y20 = W0.INSTANCE.getTypography(o0, 6);
        switch(Z2.$EnumSwitchMapping$0[typographyKeyTokens0.ordinal()]) {
            case 1: {
                return y20.getDisplayLarge();
            }
            case 2: {
                return y20.getDisplayMedium();
            }
            case 3: {
                return y20.getDisplaySmall();
            }
            case 4: {
                return y20.getHeadlineLarge();
            }
            case 5: {
                return y20.getHeadlineMedium();
            }
            case 6: {
                return y20.getHeadlineSmall();
            }
            case 7: {
                return y20.getTitleLarge();
            }
            case 8: {
                return y20.getTitleMedium();
            }
            case 9: {
                return y20.getTitleSmall();
            }
            case 10: {
                return y20.getBodyLarge();
            }
            case 11: {
                return y20.getBodyMedium();
            }
            case 12: {
                return y20.getBodySmall();
            }
            case 13: {
                return y20.getLabelLarge();
            }
            case 14: {
                return y20.getLabelMedium();
            }
            case 15: {
                return y20.getLabelSmall();
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

