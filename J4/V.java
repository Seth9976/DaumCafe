package j4;

import B.e;
import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

public abstract class v {
    public static final int LOG_LEVEL_ALL = 0;
    public static final int LOG_LEVEL_ERROR = 3;
    public static final int LOG_LEVEL_INFO = 1;
    public static final int LOG_LEVEL_OFF = 0x7FFFFFFF;
    public static final int LOG_LEVEL_WARNING = 2;
    public static int a = 0;
    public static boolean b = true;

    public static String a(String s, Throwable throwable0) {
        String s1 = v.getThrowableString(throwable0);
        if(!TextUtils.isEmpty(s1)) {
            StringBuilder stringBuilder0 = e.x(s, "\n  ");
            stringBuilder0.append(s1.replace("\n", "\n  "));
            stringBuilder0.append('\n');
            return stringBuilder0.toString();
        }
        return s;
    }

    public static void d(String s, String s1) {
        if(v.a == 0) {
            Log.d(s, s1);
        }
    }

    public static void d(String s, String s1, Throwable throwable0) {
        v.d(s, v.a(s1, throwable0));
    }

    public static void e(String s, String s1) {
        if(v.a <= 3) {
            Log.e(s, s1);
        }
    }

    public static void e(String s, String s1, Throwable throwable0) {
        v.e(s, v.a(s1, throwable0));
    }

    public static int getLogLevel() {
        return v.a;
    }

    public static String getThrowableString(Throwable throwable0) {
        if(throwable0 == null) {
            return null;
        }
        for(Throwable throwable1 = throwable0; throwable1 != null; throwable1 = throwable1.getCause()) {
            if(throwable1 instanceof UnknownHostException) {
                return "UnknownHostException (no network)";
            }
        }
        return v.b ? Log.getStackTraceString(throwable0).trim().replace("\t", "    ") : throwable0.getMessage();
    }

    public static void i(String s, String s1) {
        if(v.a <= 1) {
            Log.i(s, s1);
        }
    }

    public static void i(String s, String s1, Throwable throwable0) {
        v.i(s, v.a(s1, throwable0));
    }

    public static void setLogLevel(int v) {
        v.a = v;
    }

    public static void setLogStackTraces(boolean z) {
        v.b = z;
    }

    public static void w(String s, String s1) {
        if(v.a <= 2) {
            Log.w(s, s1);
        }
    }

    public static void w(String s, String s1, Throwable throwable0) {
        v.w(s, v.a(s1, throwable0));
    }
}

