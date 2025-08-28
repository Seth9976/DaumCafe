package j7;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.J;
import i7.a;
import kotlin.jvm.internal.A;

public final class b {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final Object fromActivity(Activity activity0, Class class0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(class0, "entryPoint");
        return a.get(activity0, class0);
    }

    public final Object fromActivity(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        A.reifiedOperationMarker(4, "T");
        return b.fromActivity(activity0, Object.class);
    }

    public static final Object fromApplication(Context context0, Class class0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(class0, "entryPoint");
        return a.get(m7.a.getApplication(context0.getApplicationContext()), class0);
    }

    public final Object fromApplication(Context context0) {
        A.checkNotNullParameter(context0, "context");
        A.reifiedOperationMarker(4, "T");
        return b.fromApplication(context0, Object.class);
    }

    public static final Object fromFragment(J j0, Class class0) {
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(class0, "entryPoint");
        return a.get(j0, class0);
    }

    public final Object fromFragment(J j0) {
        A.checkNotNullParameter(j0, "fragment");
        A.reifiedOperationMarker(4, "T");
        return b.fromFragment(j0, Object.class);
    }

    public static final Object fromView(View view0, Class class0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(class0, "entryPoint");
        return a.get(view0, class0);
    }

    public final Object fromView(View view0) {
        A.checkNotNullParameter(view0, "view");
        A.reifiedOperationMarker(4, "T");
        return b.fromView(view0, Object.class);
    }
}

