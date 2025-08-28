package com.google.common.base;

import com.bumptech.glide.load.engine.o;
import java.util.Arrays;

public final class b0 {
    public final String a;
    public final o b;
    public o c;
    public boolean d;

    public b0(String s) {
        super();
        o o0 = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.b = o0;
        this.c = o0;
        this.d = false;
        this.a = (String)j0.checkNotNull(s);
    }

    public final a0 a() {
        a0 a00 = new a0();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.c.c = a00;
        this.c = a00;
        return a00;
    }

    public b0 add(String s, char c) {
        this.b(s, String.valueOf(c));
        return this;
    }

    public b0 add(String s, double f) {
        this.b(s, String.valueOf(f));
        return this;
    }

    public b0 add(String s, float f) {
        this.b(s, String.valueOf(f));
        return this;
    }

    public b0 add(String s, int v) {
        this.b(s, String.valueOf(v));
        return this;
    }

    public b0 add(String s, long v) {
        this.b(s, String.valueOf(v));
        return this;
    }

    public b0 add(String s, Object object0) {
        o o0 = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.c.c = o0;
        this.c = o0;
        o0.b = object0;
        o0.a = (String)j0.checkNotNull(s);
        return this;
    }

    public b0 add(String s, boolean z) {
        this.b(s, String.valueOf(z));
        return this;
    }

    public b0 addValue(char c) {
        this.a().b = String.valueOf(c);
        return this;
    }

    public b0 addValue(double f) {
        this.a().b = String.valueOf(f);
        return this;
    }

    public b0 addValue(float f) {
        this.a().b = String.valueOf(f);
        return this;
    }

    public b0 addValue(int v) {
        this.a().b = String.valueOf(v);
        return this;
    }

    public b0 addValue(long v) {
        this.a().b = String.valueOf(v);
        return this;
    }

    public b0 addValue(Object object0) {
        o o0 = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.c.c = o0;
        this.c = o0;
        o0.b = object0;
        return this;
    }

    public b0 addValue(boolean z) {
        this.a().b = String.valueOf(z);
        return this;
    }

    public final void b(String s, String s1) {
        a0 a00 = this.a();
        a00.b = s1;
        a00.a = (String)j0.checkNotNull(s);
    }

    public b0 omitNullValues() {
        this.d = true;
        return this;
    }

    @Override
    public String toString() {
        boolean z = this.d;
        StringBuilder stringBuilder0 = new StringBuilder(0x20);
        stringBuilder0.append(this.a);
        stringBuilder0.append('{');
        o o0 = (o)this.b.c;
        String s = "";
        while(o0 != null) {
            Object object0 = o0.b;
            if(o0 instanceof a0 || object0 != null || !z) {
                stringBuilder0.append(s);
                String s1 = (String)o0.a;
                if(s1 != null) {
                    stringBuilder0.append(s1);
                    stringBuilder0.append('=');
                }
                if(object0 == null || !object0.getClass().isArray()) {
                    stringBuilder0.append(object0);
                }
                else {
                    String s2 = Arrays.deepToString(new Object[]{object0});
                    stringBuilder0.append(s2, 1, s2.length() - 1);
                }
                s = ", ";
            }
            o0 = (o)o0.c;
        }
        stringBuilder0.append('}');
        return stringBuilder0.toString();
    }
}

