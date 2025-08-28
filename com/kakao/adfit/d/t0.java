package com.kakao.adfit.d;

import U7.a;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import com.kakao.adfit.a.b;
import com.kakao.adfit.ads.AdListener;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public final class t0 implements b {
    private final Context a;
    private String b;
    private String c;
    public a d;
    private boolean e;
    private String f;
    private int g;
    private long h;
    private final Map i;
    private AdListener j;
    private final Map k;
    private final SparseArray l;

    public t0(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        Context context1 = context0.getApplicationContext();
        A.checkNotNullExpressionValue(context1, "context.applicationContext");
        this.a = context1;
        this.b = "https://display.ad.daum.net/sdk/native";
        String s = context0.getPackageName();
        A.checkNotNullExpressionValue(s, "context.packageName");
        this.f = s;
        this.i = new LinkedHashMap();
        this.k = new HashMap();
        this.l = new SparseArray();
    }

    @Override  // com.kakao.adfit.a.b
    public Context a() {
        return this.a;
    }

    public Object a(int v) {
        return this.l.get(v);
    }

    public void a(int v, Object object0) {
        this.l.put(v, object0);
    }

    public void a(long v) {
        this.h = v;
    }

    public void a(a a0) {
        A.checkNotNullParameter(a0, "<set-?>");
        this.d = a0;
    }

    public void a(String s) {
        if(s != null && !T.isBlank(s) == 1) {
            this.c = s;
        }
    }

    public void a(String s, String s1) {
        com.kakao.adfit.a.b.a.a(this, s, s1);
    }

    public void a(boolean z) {
        this.e = z;
    }

    @Override  // com.kakao.adfit.a.b
    public int b() {
        return this.g;
    }

    public void b(int v) {
        this.g = v;
    }

    @Override  // com.kakao.adfit.a.b
    public String c() {
        return this.b;
    }

    @Override  // com.kakao.adfit.a.b
    public Map d() {
        return this.i;
    }

    @Override  // com.kakao.adfit.a.b
    public long e() {
        return this.h;
    }

    @Override  // com.kakao.adfit.a.b
    public a f() {
        a a0 = this.d;
        if(a0 != null) {
            return a0;
        }
        A.throwUninitializedPropertyAccessException("isForeground");
        return null;
    }

    @Override  // com.kakao.adfit.a.b
    public String g() {
        return this.f;
    }

    @Override  // com.kakao.adfit.a.b
    public String h() {
        return this.k();
    }

    @Override  // com.kakao.adfit.a.b
    public AdListener i() {
        return this.j;
    }

    @Override  // com.kakao.adfit.a.b
    public boolean j() {
        return this.e;
    }

    public String k() {
        return this.c;
    }

    public Bundle l() {
        return com.kakao.adfit.a.b.a.a(this);
    }

    public Map m() {
        return this.k;
    }

    public final boolean n() [...] // Inlined contents
}

