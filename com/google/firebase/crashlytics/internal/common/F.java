package com.google.firebase.crashlytics.internal.common;

public final class f {
    public final String a;
    public final String b;
    public final String c;

    public f(String s, String s1, String s2) {
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
    }

    public String getArch() {
        return this.b;
    }

    public String getBuildId() {
        return this.c;
    }

    public String getLibraryName() {
        return this.a;
    }
}

