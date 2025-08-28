package com.squareup.moshi;

import androidx.compose.ui.contentcapture.a;

public abstract class v0 {
    public static final B FACTORY;
    public static final l0 a;
    public static final m0 b;
    public static final n0 c;
    public static final o0 d;
    public static final p0 e;
    public static final q0 f;
    public static final r0 g;
    public static final s0 h;
    public static final i0 i;

    static {
        v0.FACTORY = new k0();  // 初始化器: Ljava/lang/Object;-><init>()V
        v0.a = new l0();  // 初始化器: Lcom/squareup/moshi/C;-><init>()V
        v0.b = new m0();  // 初始化器: Lcom/squareup/moshi/C;-><init>()V
        v0.c = new n0();  // 初始化器: Lcom/squareup/moshi/C;-><init>()V
        v0.d = new o0();  // 初始化器: Lcom/squareup/moshi/C;-><init>()V
        v0.e = new p0();  // 初始化器: Lcom/squareup/moshi/C;-><init>()V
        v0.f = new q0();  // 初始化器: Lcom/squareup/moshi/C;-><init>()V
        v0.g = new r0();  // 初始化器: Lcom/squareup/moshi/C;-><init>()V
        v0.h = new s0();  // 初始化器: Lcom/squareup/moshi/C;-><init>()V
        v0.i = new i0();  // 初始化器: Lcom/squareup/moshi/C;-><init>()V
    }

    public static int a(H h0, String s, int v, int v1) {
        int v2 = h0.nextInt();
        if(v2 >= v && v2 <= v1) {
            return v2;
        }
        String s1 = h0.getPath();
        StringBuilder stringBuilder0 = a.v("Expected ", v2, s, " but was ", " at path ");
        stringBuilder0.append(s1);
        throw new JsonDataException(stringBuilder0.toString());
    }
}

