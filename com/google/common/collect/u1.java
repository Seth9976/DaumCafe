package com.google.common.collect;

import androidx.compose.ui.contentcapture.a;

public final class U1 {
    public final Object a;
    public final Object b;
    public final Object c;

    public U1(Object object0, Object object1, Object object2) {
        super();
        this.a = object0;
        this.b = object1;
        this.c = object2;
    }

    public final IllegalArgumentException a() {
        String s = String.valueOf(this.a);
        String s1 = String.valueOf(this.b);
        String s2 = String.valueOf(this.a);
        String s3 = String.valueOf(this.c);
        StringBuilder stringBuilder0 = new StringBuilder(s3.length() + (s2.length() + (s1.length() + (s.length() + 39))));
        stringBuilder0.append("Multiple entries with same key: ");
        stringBuilder0.append(s);
        stringBuilder0.append("=");
        stringBuilder0.append(s1);
        return new IllegalArgumentException(a.t(stringBuilder0, " and ", s2, "=", s3));
    }
}

