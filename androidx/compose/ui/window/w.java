package androidx.compose.ui.window;

import kotlin.NoWhenBranchMatchedException;

public abstract class w {
    public static final boolean shouldApplySecureFlag(SecureFlagPolicy secureFlagPolicy0, boolean z) {
        switch(v.$EnumSwitchMapping$0[secureFlagPolicy0.ordinal()]) {
            case 1: {
                return false;
            }
            case 2: {
                return true;
            }
            case 3: {
                return z;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

