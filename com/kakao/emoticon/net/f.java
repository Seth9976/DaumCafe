package com.kakao.emoticon.net;

import kotlin.l;
import kotlin.n;

public final class f {
    public static final f INSTANCE;
    public static final l a;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        f.a = n.lazy(EmoticonApiServiceImpl.apiClass.2.INSTANCE);
    }

    public final e getApiClass() {
        return (e)f.a.getValue();
    }
}

