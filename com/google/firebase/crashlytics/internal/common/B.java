package com.google.firebase.crashlytics.internal.common;

import M5.F1;
import java.io.File;

public final class b extends L {
    public final F1 a;
    public final String b;
    public final File c;

    public b(F1 f10, String s, File file0) {
        super();
        if(f10 == null) {
            throw new NullPointerException("Null report");
        }
        this.a = f10;
        if(s == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.b = s;
        if(file0 == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.c = file0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof L) {
            F1 f10 = ((L)object0).getReport();
            if(this.a.equals(f10)) {
                String s = ((L)object0).getSessionId();
                if(this.b.equals(s)) {
                    File file0 = ((L)object0).getReportFile();
                    return this.c.equals(file0);
                }
            }
            return false;
        }
        return false;
    }

    @Override  // com.google.firebase.crashlytics.internal.common.L
    public F1 getReport() {
        return this.a;
    }

    @Override  // com.google.firebase.crashlytics.internal.common.L
    public File getReportFile() {
        return this.c;
    }

    @Override  // com.google.firebase.crashlytics.internal.common.L
    public String getSessionId() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003 ^ this.b.hashCode()) * 1000003 ^ this.c.hashCode();
    }

    @Override
    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.a + ", sessionId=" + this.b + ", reportFile=" + this.c + "}";
    }
}

