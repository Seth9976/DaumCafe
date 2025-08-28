package androidx.compose.foundation.text.input.internal;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;

public final class g {
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean commitContent(InputConnection inputConnection0, InputContentInfo inputContentInfo0, int v, Bundle bundle0) {
        return inputConnection0.commitContent(inputContentInfo0, v, bundle0);
    }
}

