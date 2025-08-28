package com.kakao.kandinsky.utils;

import android.util.Log;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.text.N;
import kotlin.text.Regex;
import kotlin.text.T;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000E\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000B\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000B\u0010\bJ\u0015\u0010\u000E\u001A\u00020\r2\u0006\u0010\f\u001A\u00020\u0006¢\u0006\u0004\b\u000E\u0010\u000FJ\u001D\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u00062\u0006\u0010\f\u001A\u00020\u0006¢\u0006\u0004\b\u000E\u0010\u0011J\u0015\u0010\u0012\u001A\u00020\r2\u0006\u0010\f\u001A\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u000FR\u001C\u0010\u0014\u001A\n \u0013*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001B\u0010\u001A\u001A\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0018\u0010\u0019¨\u0006\u001B"}, d2 = {"Lcom/kakao/kandinsky/utils/Logger;", "", "<init>", "()V", "Ljava/lang/StackTraceElement;", "info", "", "getLocator", "(Ljava/lang/StackTraceElement;)Ljava/lang/String;", "getStack", "()Ljava/lang/StackTraceElement;", "getTag", "msg", "Lkotlin/L;", "log", "(Ljava/lang/String;)V", "tag", "(Ljava/lang/String;Ljava/lang/String;)V", "error", "kotlin.jvm.PlatformType", "LOG_CLASS", "Ljava/lang/String;", "ANDROID_CLASS$delegate", "Lkotlin/l;", "getANDROID_CLASS", "()Ljava/lang/String;", "ANDROID_CLASS", "utils_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Logger {
    private static final l ANDROID_CLASS$delegate;
    public static final Logger INSTANCE;
    private static final String LOG_CLASS;

    static {
        Logger logger0 = new Logger();
        Logger.INSTANCE = logger0;
        Logger.LOG_CLASS = logger0.getClass().getName();
        Logger.ANDROID_CLASS$delegate = n.lazy(Logger.ANDROID_CLASS.2.INSTANCE);
    }

    private Logger() {
        super();
    }

    public final void error(String s) {
        A.checkNotNullParameter(s, "msg");
        Log.println(6, this.getLocator(this.getStack()), s);
    }

    private final String getANDROID_CLASS() {
        return (String)Logger.ANDROID_CLASS$delegate.getValue();
    }

    private final String getLocator(StackTraceElement stackTraceElement0) {
        if(stackTraceElement0 == null) {
            return "";
        }
        String s = String.format(Locale.getDefault(), "(%s:%d)", Arrays.copyOf(new Object[]{stackTraceElement0.getFileName(), stackTraceElement0.getLineNumber()}, 2));
        A.checkNotNullExpressionValue(s, "format(...)");
        return s;
    }

    private final StackTraceElement getStack() {
        StackTraceElement[] arr_stackTraceElement = new Exception().getStackTrace();
        StackTraceElement stackTraceElement0 = arr_stackTraceElement[0];
        int v;
        for(v = 0; v < arr_stackTraceElement.length; ++v) {
            stackTraceElement0 = arr_stackTraceElement[v];
            String s = stackTraceElement0.getClassName();
            A.checkNotNull(s);
            A.checkNotNullExpressionValue(Logger.LOG_CLASS, "LOG_CLASS");
            if(!N.startsWith$default(s, Logger.LOG_CLASS, false, 2, null)) {
                break;
            }
        }
        while(v < arr_stackTraceElement.length) {
            stackTraceElement0 = arr_stackTraceElement[v];
            String s1 = stackTraceElement0.getClassName();
            A.checkNotNull(s1);
            if(!new Regex(this.getANDROID_CLASS()).matches(s1)) {
                break;
            }
            ++v;
        }
        while(v >= arr_stackTraceElement.length) {
            --v;
        }
        while(v >= 0) {
            stackTraceElement0 = arr_stackTraceElement[v];
            if(stackTraceElement0.getLineNumber() >= 0) {
                break;
            }
            --v;
        }
        A.checkNotNull(stackTraceElement0);
        return stackTraceElement0;
    }

    private final String getTag(StackTraceElement stackTraceElement0) {
        if(stackTraceElement0 == null) {
            return "";
        }
        String s = stackTraceElement0.getMethodName();
        try {
            String s1 = stackTraceElement0.getClassName();
            A.checkNotNull(s1);
            String s2 = s1.substring(T.lastIndexOf$default(s1, '.', 0, false, 6, null) + 1);
            A.checkNotNullExpressionValue(s2, "substring(...)");
            s = s2 + "." + stackTraceElement0.getMethodName();
        }
        catch(Exception unused_ex) {
        }
        A.checkNotNull(s);
        return new Regex("\\$").replace(s, "_");
    }

    public final void log(String s) {
        A.checkNotNullParameter(s, "msg");
    }

    public final void log(String s, String s1) {
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(s1, "msg");
    }
}

