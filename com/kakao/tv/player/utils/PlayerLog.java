package com.kakao.tv.player.utils;

import B.e;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00C6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00A2\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\u0005\u001A\u00020\u00042\u0016\u0010\u0007\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0006\"\u0004\u0018\u00010\u0001H\u0007\u00A2\u0006\u0004\b\t\u0010\nJ1\u0010\u000B\u001A\u00020\b2\b\b\u0002\u0010\u0005\u001A\u00020\u00042\u0016\u0010\u0007\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0006\"\u0004\u0018\u00010\u0001H\u0007\u00A2\u0006\u0004\b\u000B\u0010\nJ1\u0010\f\u001A\u00020\b2\b\b\u0002\u0010\u0005\u001A\u00020\u00042\u0016\u0010\u0007\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0006\"\u0004\u0018\u00010\u0001H\u0007\u00A2\u0006\u0004\b\f\u0010\nJ1\u0010\r\u001A\u00020\b2\b\b\u0002\u0010\u0005\u001A\u00020\u00042\u0016\u0010\u0007\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0006\"\u0004\u0018\u00010\u0001H\u0007\u00A2\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000E\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u0004H\u0007\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0017\u0010\u000E\u001A\u00020\b2\u0006\u0010\u0011\u001A\u00020\u0010H\u0007\u00A2\u0006\u0004\b\u000E\u0010\u0012J!\u0010\u000E\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010H\u0007\u00A2\u0006\u0004\b\u000E\u0010\u0013J7\u0010\u0016\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0015\u001A\u00020\u00142\u0016\u0010\u0007\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0006\"\u0004\u0018\u00010\u0001H\u0007\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u001F\u0010\u0016\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0015\u001A\u00020\u0014H\u0007\u00A2\u0006\u0004\b\u0016\u0010\u0018J\u000F\u0010\u0019\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u0019\u0010\u001AR\u0014\u0010\u001B\u001A\u00020\u00048\u0002X\u0082T\u00A2\u0006\u0006\n\u0004\b\u001B\u0010\u001CR(\u0010\u001E\u001A\u00020\u001D8\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0018\n\u0004\b\u001E\u0010\u001F\u0012\u0004\b#\u0010\u0003\u001A\u0004\b\u001E\u0010 \"\u0004\b!\u0010\"R\u001A\u0010&\u001A\u00020\u0004*\u0004\u0018\u00010\u00108BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b$\u0010%R\u0018\u0010*\u001A\u00020\u0004*\u00020\'8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b(\u0010)\u00A8\u0006+"}, d2 = {"Lcom/kakao/tv/player/utils/PlayerLog;", "", "<init>", "()V", "", "message", "", "args", "Lkotlin/L;", "v", "(Ljava/lang/String;[Ljava/lang/Object;)V", "i", "d", "w", "e", "(Ljava/lang/String;)V", "", "t", "(Ljava/lang/Throwable;)V", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "", "priority", "log", "(Ljava/lang/String;I[Ljava/lang/Object;)V", "(Ljava/lang/String;I)V", "getPrefix", "()Ljava/lang/String;", "TAG", "Ljava/lang/String;", "", "isDebug", "Z", "()Z", "setDebug", "(Z)V", "isDebug$annotations", "getStackTraceMessage", "(Ljava/lang/Throwable;)Ljava/lang/String;", "stackTraceMessage", "Ljava/lang/StackTraceElement;", "getDescription", "(Ljava/lang/StackTraceElement;)Ljava/lang/String;", "description", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlayerLog {
    public static final PlayerLog INSTANCE = null;
    private static final String TAG = "KTV_LOG";
    private static boolean isDebug;

    static {
        PlayerLog.INSTANCE = new PlayerLog();
    }

    private PlayerLog() {
        super();
    }

    public static final void d(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(arr_object, "args");
        PlayerLog.log(s, 3, Arrays.copyOf(arr_object, arr_object.length));
    }

    public static void d$default(String s, Object[] arr_object, int v, Object object0) {
        if((v & 1) != 0) {
            s = "";
        }
        PlayerLog.d(s, arr_object);
    }

    public static final void e(String s) {
        A.checkNotNullParameter(s, "message");
        PlayerLog.e(s, null);
    }

    public static final void e(String s, Throwable throwable0) {
        String s1;
        A.checkNotNullParameter(s, "message");
        if(T.isBlank(s)) {
            s1 = PlayerLog.INSTANCE.getStackTraceMessage(throwable0);
        }
        else {
            StringBuilder stringBuilder0 = e.x(s, " : ");
            stringBuilder0.append(PlayerLog.INSTANCE.getStackTraceMessage(throwable0));
            s1 = stringBuilder0.toString();
        }
        PlayerLog.log(s1, 6);
    }

    public static final void e(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "t");
        PlayerLog.e("kakaotv player error", throwable0);
    }

    private final String getDescription(StackTraceElement stackTraceElement0) {
        return "(" + stackTraceElement0.getFileName() + ':' + stackTraceElement0.getLineNumber() + ") [" + stackTraceElement0.getMethodName() + ']';
    }

    private final String getPrefix() {
        Thread thread0 = Thread.currentThread();
        A.checkNotNullExpressionValue(thread0, "Thread.currentThread()");
        StackTraceElement[] arr_stackTraceElement = thread0.getStackTrace();
        A.checkNotNullExpressionValue(arr_stackTraceElement, "stackTrace");
        int v;
        for(v = 0; true; ++v) {
            if(v >= arr_stackTraceElement.length) {
                v = -1;
                break;
            }
            StackTraceElement stackTraceElement0 = arr_stackTraceElement[v];
            A.checkNotNullExpressionValue(stackTraceElement0, "it");
            if(A.areEqual(stackTraceElement0.getClassName(), PlayerLog.INSTANCE.getClass().getName())) {
                break;
            }
        }
        for(int v1 = v + 1; v1 < arr_stackTraceElement.length; ++v1) {
            StackTraceElement stackTraceElement1 = arr_stackTraceElement[v1];
            A.checkNotNullExpressionValue(stackTraceElement1, "element");
            if(!A.areEqual(stackTraceElement1.getClassName(), PlayerLog.INSTANCE.getClass().getName())) {
                return this.getDescription(stackTraceElement1);
            }
        }
        return "";
    }

    private final String getStackTraceMessage(Throwable throwable0) {
        String s;
        if(throwable0 == null) {
            s = "";
        }
        else {
            StringWriter stringWriter0 = new StringWriter(0x100);
            PrintWriter printWriter0 = new PrintWriter(stringWriter0, false);
            throwable0.printStackTrace(printWriter0);
            printWriter0.flush();
            s = stringWriter0.toString();
            if(s == null) {
                s = "";
            }
        }
        A.checkNotNullExpressionValue(s, "this?.let { t ->\n       …oString()\n        } ?: \"\"");
        return s;
    }

    public static final void i(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(arr_object, "args");
        PlayerLog.log(s, 4, Arrays.copyOf(arr_object, arr_object.length));
    }

    public static void i$default(String s, Object[] arr_object, int v, Object object0) {
        if((v & 1) != 0) {
            s = "";
        }
        PlayerLog.i(s, arr_object);
    }

    public static final boolean isDebug() {
        return PlayerLog.isDebug;
    }

    public static void isDebug$annotations() {
    }

    public static final void log(String s, int v) {
        A.checkNotNullParameter(s, "message");
        if(PlayerLog.isDebug) {
            Log.println(v, "KTV_LOG", PlayerLog.INSTANCE.getPrefix() + ' ' + s);
        }
    }

    public static final void log(String s, int v, Object[] arr_object) {
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(arr_object, "args");
        if(arr_object.length != 0) {
            try {
                String s1 = String.format(s, Arrays.copyOf(new Object[]{arr_object}, 1));
                A.checkNotNullExpressionValue(s1, "java.lang.String.format(this, *args)");
                s = s1;
            }
            catch(Exception unused_ex) {
            }
        }
        PlayerLog.log(s, v);
    }

    public static final void setDebug(boolean z) {
        PlayerLog.isDebug = z;
    }

    public static final void v(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(arr_object, "args");
        PlayerLog.log(s, 2, Arrays.copyOf(arr_object, arr_object.length));
    }

    public static void v$default(String s, Object[] arr_object, int v, Object object0) {
        if((v & 1) != 0) {
            s = "";
        }
        PlayerLog.v(s, arr_object);
    }

    public static final void w(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(arr_object, "args");
        PlayerLog.log(s, 5, Arrays.copyOf(arr_object, arr_object.length));
    }

    public static void w$default(String s, Object[] arr_object, int v, Object object0) {
        if((v & 1) != 0) {
            s = "";
        }
        PlayerLog.w(s, arr_object);
    }
}

