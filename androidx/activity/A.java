package androidx.activity;

import android.app.Activity;
import android.app.PictureInPictureParams.Builder;
import android.graphics.Rect;
import kotlin.jvm.internal.A;

public final class a {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void setPipParamsSourceRectHint(Activity activity0, Rect rect0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(rect0, "hint");
        activity0.setPictureInPictureParams(new PictureInPictureParams.Builder().setSourceRectHint(rect0).build());
    }
}

