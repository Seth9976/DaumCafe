package a0;

import androidx.compose.ui.state.ToggleableState;

public abstract class a {
    // 去混淆评级： 低(20)
    public static final ToggleableState ToggleableState(boolean z) {
        return z ? ToggleableState.On : ToggleableState.Off;
    }
}

