package com.kakao.editortracker;

import android.util.Log;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0012\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00062\u0012\u0010\n\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\"\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u000F\u0010\u0010J\u0015\u0010\u0012\u001A\u00020\u000B2\u0006\u0010\u0011\u001A\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0014\u001A\u00020\u000B2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00062\u0012\u0010\n\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\"\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0016\u001A\u00020\u000B2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00062\u0012\u0010\n\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\"\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0015J1\u0010\u0017\u001A\u00020\u000B2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00062\u0012\u0010\n\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\"\u00020\u0001¢\u0006\u0004\b\u0017\u0010\u0015J1\u0010\u0018\u001A\u00020\u000B2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00062\u0012\u0010\n\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\"\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0015J1\u0010\u0019\u001A\u00020\u000B2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00062\u0012\u0010\n\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\"\u00020\u0001¢\u0006\u0004\b\u0019\u0010\u0015R\"\u0010\u001A\u001A\u00020\u000E8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u001A\u0010\u001B\u001A\u0004\b\u001A\u0010\u001C\"\u0004\b\u001D\u0010\u001ER\u0016\u0010\u0011\u001A\u00020\u00048\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0011\u0010\u001F¨\u0006 "}, d2 = {"Lcom/kakao/editortracker/Logger;", "", "<init>", "()V", "", "level", "", "tag", "format", "", "args", "Lkotlin/L;", "print", "(ILjava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V", "", "isLoggable", "(I)Z", "loggingLevel", "setLoggingLevel", "(I)V", "verbose", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V", "debug", "info", "warn", "error", "isEnabled", "Z", "()Z", "setEnabled", "(Z)V", "I", "editortracker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Logger {
    public static final Logger INSTANCE;
    private static boolean isEnabled;
    private static int loggingLevel;

    static {
        Logger.INSTANCE = new Logger();
        Logger.loggingLevel = 3;
    }

    private Logger() {
        super();
    }

    public final void debug(String s, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(s1, "format");
        A.checkNotNullParameter(arr_object, "args");
        this.print(3, s, s1, Arrays.copyOf(arr_object, arr_object.length));
    }

    public final void error(String s, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(s1, "format");
        A.checkNotNullParameter(arr_object, "args");
        this.print(6, s, s1, Arrays.copyOf(arr_object, arr_object.length));
    }

    public final void info(String s, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(s1, "format");
        A.checkNotNullParameter(arr_object, "args");
        this.print(4, s, s1, Arrays.copyOf(arr_object, arr_object.length));
    }

    public final boolean isEnabled() {
        return Logger.isEnabled;
    }

    private final boolean isLoggable(int v) {
        return Logger.isEnabled && v >= Logger.loggingLevel;
    }

    private final void print(int v, String s, String s1, Object[] arr_object) {
        Object object0;
        if(!this.isLoggable(v)) {
            return;
        }
        try {
            Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
            String s2 = String.format(s1, Arrays.copyOf(arr_object1, arr_object1.length));
            A.checkNotNullExpressionValue(s2, "format(...)");
            object0 = s2;
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(!Result.isFailure-impl(object0)) {
            s1 = object0;
        }
        switch(v) {
            case 2: {
                Log.v(s, s1);
                return;
            }
            case 3: {
                Log.d(s, s1);
                return;
            }
            case 4: {
                Log.i(s, s1);
                return;
            }
            case 5: {
                Log.w(s, s1);
                return;
            }
            case 6: {
                Log.e(s, s1);
            }
        }
    }

    public final void setEnabled(boolean z) {
        Logger.isEnabled = z;
    }

    public final void setLoggingLevel(int v) {
        Logger.loggingLevel = v;
    }

    public final void verbose(String s, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(s1, "format");
        A.checkNotNullParameter(arr_object, "args");
        this.print(2, s, s1, Arrays.copyOf(arr_object, arr_object.length));
    }

    public final void warn(String s, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(s1, "format");
        A.checkNotNullParameter(arr_object, "args");
        this.print(5, s, s1, Arrays.copyOf(arr_object, arr_object.length));
    }
}

