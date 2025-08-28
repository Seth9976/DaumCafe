package androidx.compose.foundation.text.input.internal.selection;

import android.annotation.SuppressLint;
import androidx.compose.foundation.Z;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;

public abstract class b {
    @SuppressLint({"ModifierFactoryExtensionFunction", "ModifierFactoryReturnType"})
    public static final h textFieldMagnifierNode(TransformedTextFieldState transformedTextFieldState0, TextFieldSelectionState textFieldSelectionState0, TextLayoutState textLayoutState0, boolean z) {
        return Z.isPlatformMagnifierSupported$default(0, 1, null) ? new TextFieldMagnifierNodeImpl28(transformedTextFieldState0, textFieldSelectionState0, textLayoutState0, z) : new a();  // 初始化器: Landroidx/compose/foundation/text/input/internal/selection/h;-><init>()V
    }
}

