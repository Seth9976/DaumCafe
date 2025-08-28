package com.kakao.emoticon.net;

import N6.b;
import com.google.gson.e;
import kotlin.jvm.internal.A;
import okhttp3.r0;
import qe.a;
import retrofit2.f0;
import retrofit2.g0;

public final class i {
    public static final i INSTANCE;
    public static g0 a;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final g0 getInstance() {
        if(i.a == null) {
            i.a = new f0().baseUrl("https://" + b.ITEM_API_AUTHORITY).addConverterFactory(a.create(new e().setLenient().create())).client(new r0().addInterceptor(new h()).build()).build();
        }
        g0 g00 = i.a;
        A.checkNotNull(g00);
        return g00;
    }
}

