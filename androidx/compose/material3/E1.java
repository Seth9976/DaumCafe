package androidx.compose.material3;

import U7.a;
import android.window.OnBackAnimationCallback;
import androidx.compose.animation.core.Animatable;
import kotlinx.coroutines.V;

public final class e1 {
    public static final e1 INSTANCE;

    static {
        e1.INSTANCE = new e1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final OnBackAnimationCallback createBackCallback(a a0, Animatable animatable0, V v0) {
        return new ModalBottomSheetDialogLayout.Api34Impl.createBackCallback.1(a0, animatable0, v0);
    }
}

