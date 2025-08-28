package com.google.firebase.sessions;

import android.util.Base64;
import kotlin.text.N;

public final class u {
    public static final u INSTANCE;
    public static final String a;
    public static final String b;

    static {
        u.INSTANCE = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
        String s = Base64.encodeToString(N.encodeToByteArray(t.INSTANCE.getProcessName$com_google_firebase_firebase_sessions()), 10);
        u.a = "firebase_session_" + s + "_data";
        u.b = "firebase_session_" + s + "_settings";
    }

    public final String getSESSIONS_CONFIG_NAME() {
        return u.a;
    }

    public final String getSETTINGS_CONFIG_NAME() {
        return u.b;
    }
}

