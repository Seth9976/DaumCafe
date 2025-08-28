package bc;

import Ca.c;
import android.app.Activity;
import android.util.Log;
import androidx.fragment.app.J;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import kotlin.n;
import net.daum.android.cafe.log.Logger.Tag;

public final class a {
    public static final int $stable = 0;
    public static final a INSTANCE = null;
    public static boolean a = true;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        n.lazy(new c(16));
        a.$stable = 8;
    }

    public static final void d(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "format");
        A.checkNotNullParameter(arr_object, "args");
        Arrays.copyOf(arr_object, arr_object.length);
        a.INSTANCE.getClass();
    }

    public static final void d(Logger.Tag logger$Tag0, String s, Object[] arr_object) {
        A.checkNotNullParameter(logger$Tag0, "tag");
        A.checkNotNullParameter(s, "format");
        A.checkNotNullParameter(arr_object, "args");
        Arrays.copyOf(arr_object, arr_object.length);
        a.INSTANCE.getClass();
    }

    public static final void e(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "format");
        A.checkNotNullParameter(arr_object, "args");
        Arrays.copyOf(arr_object, arr_object.length);
        a.INSTANCE.getClass();
    }

    public static final void e(Throwable throwable0) {
        a.INSTANCE.getClass();
    }

    public static final void e(Logger.Tag logger$Tag0, String s, Object[] arr_object) {
        A.checkNotNullParameter(logger$Tag0, "tag");
        A.checkNotNullParameter(s, "format");
        A.checkNotNullParameter(arr_object, "args");
        Arrays.copyOf(arr_object, arr_object.length);
        a.INSTANCE.getClass();
    }

    public static final void e(Logger.Tag logger$Tag0, Throwable throwable0) {
        A.checkNotNullParameter(logger$Tag0, "tag");
        a.INSTANCE.getClass();
    }

    public final boolean getUseLifeCycleLog() {
        return a.a;
    }

    public static final void i(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "format");
        A.checkNotNullParameter(arr_object, "args");
        Arrays.copyOf(arr_object, arr_object.length);
        a.INSTANCE.getClass();
    }

    public static final void i(Logger.Tag logger$Tag0, String s, Object[] arr_object) {
        A.checkNotNullParameter(logger$Tag0, "tag");
        A.checkNotNullParameter(s, "format");
        A.checkNotNullParameter(arr_object, "args");
        Arrays.copyOf(arr_object, arr_object.length);
        a.INSTANCE.getClass();
    }

    public final void printLifeCycleLog(Activity activity0, J j0, String s) {
        A.checkNotNullParameter(j0, "fragment");
        if(activity0 != null) {
            activity0.getTaskId();
        }
        if(activity0 != null) {
            activity0.hashCode();
        }
        j0.getClass();
    }

    public final void printLifeCycleLog(Activity activity0, String s) {
        A.checkNotNullParameter(activity0, "activity");
        activity0.getClass();
        activity0.getTaskId();
    }

    public final void setUseLifeCycleLog(boolean z) {
        a.a = z;
    }

    public static final void v(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "format");
        A.checkNotNullParameter(arr_object, "args");
        Arrays.copyOf(arr_object, arr_object.length);
        a.INSTANCE.getClass();
    }

    public static final void v(Logger.Tag logger$Tag0, String s, Object[] arr_object) {
        A.checkNotNullParameter(logger$Tag0, "tag");
        A.checkNotNullParameter(s, "format");
        A.checkNotNullParameter(arr_object, "args");
        Arrays.copyOf(arr_object, arr_object.length);
        a.INSTANCE.getClass();
    }

    public static final void w(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "format");
        A.checkNotNullParameter(arr_object, "args");
        Arrays.copyOf(arr_object, arr_object.length);
        a.INSTANCE.getClass();
    }

    public static final void w(Logger.Tag logger$Tag0, String s, Object[] arr_object) {
        A.checkNotNullParameter(logger$Tag0, "tag");
        A.checkNotNullParameter(s, "format");
        A.checkNotNullParameter(arr_object, "args");
        Arrays.copyOf(arr_object, arr_object.length);
        a.INSTANCE.getClass();
    }

    public static final void w(Logger.Tag logger$Tag0, Throwable throwable0) {
        A.checkNotNullParameter(logger$Tag0, "tag");
        A.checkNotNullExpressionValue(Log.getStackTraceString(throwable0), "getStackTraceString(...)");
        a.INSTANCE.getClass();
    }
}

