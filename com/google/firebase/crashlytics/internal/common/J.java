package com.google.firebase.crashlytics.internal.common;

import D0.d;
import I5.g;
import P5.a;
import P5.c;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class j {
    public final c a;
    public String b;
    public String c;
    public static final a d;
    public static final d e;

    static {
        j.d = new a(2);
        j.e = new d(7);
    }

    public j(c c0) {
        super();
        this.b = null;
        this.c = null;
        this.a = c0;
    }

    public static void a(c c0, String s, String s1) {
        if(s != null && s1 != null) {
            try {
                c0.getSessionFile(s, "aqs." + s1).createNewFile();
            }
            catch(IOException iOException0) {
                g.getLogger().w("Failed to persist App Quality Sessions session id.", iOException0);
            }
        }
    }

    public String getAppQualitySessionId(String s) {
        String s1;
        __monitor_enter(this);
        try {
            if(!Objects.equals(this.b, s)) {
                List list0 = this.a.getSessionFiles(s, j.d);
                if(list0.isEmpty()) {
                    g.getLogger().w("Unable to read App Quality Sessions session id.");
                    s1 = null;
                }
                else {
                    s1 = ((File)Collections.min(list0, j.e)).getName().substring(4);
                }
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_12:
        __monitor_exit(this);
        return s1;
    label_14:
        __monitor_exit(this);
        return this.c;
    }

    public void rotateAppQualitySessionId(String s) {
        __monitor_enter(this);
        try {
            if(!Objects.equals(this.c, s)) {
                j.a(this.a, this.b, s);
                this.c = s;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void rotateSessionId(String s) {
        __monitor_enter(this);
        try {
            if(!Objects.equals(this.b, s)) {
                j.a(this.a, s, this.c);
                this.b = s;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

