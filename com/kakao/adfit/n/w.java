package com.kakao.adfit.n;

import android.os.Build.VERSION;
import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import jeb.synthetic.TWR;
import kotlin.jvm.internal.A;

public final class w {
    public static final w a;

    static {
        w.a = new w();
    }

    private w() {
        super();
    }

    public static final String a() {
        String s = Build.DISPLAY;
        A.checkNotNullExpressionValue(s, "DISPLAY");
        return s;
    }

    public static final String b() {
        String s;
        BufferedReader bufferedReader0;
        File file0 = new File("/proc/version");
        if(file0.canRead()) {
            try {
                bufferedReader0 = null;
                bufferedReader0 = new BufferedReader(new FileReader(file0));
                s = bufferedReader0.readLine();
                if(TextUtils.isEmpty(s)) {
                    goto label_16;
                }
                A.checkNotNullExpressionValue(s, "line");
            }
            catch(IOException unused_ex) {
                if(bufferedReader0 != null) {
                    try {
                        bufferedReader0.close();
                    }
                    catch(Exception unused_ex) {
                    }
                }
                goto label_17;
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(bufferedReader0, throwable0);
                throw throwable0;
            }
            try {
                bufferedReader0.close();
            }
            catch(Exception unused_ex) {
            }
            return s;
            try {
            label_16:
                bufferedReader0.close();
            }
            catch(Exception unused_ex) {
            }
        }
    label_17:
        String s1 = System.getProperty("os.version");
        return s1 == null ? "unknown" : s1;
    }

    public static final String c() [...] // Inlined contents

    public static final String d() {
        String s = Build.VERSION.RELEASE;
        A.checkNotNullExpressionValue(s, "RELEASE");
        return s;
    }
}

