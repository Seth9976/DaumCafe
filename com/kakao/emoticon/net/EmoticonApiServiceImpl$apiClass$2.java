package com.kakao.emoticon.net;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001A\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/kakao/emoticon/net/e;", "kotlin.jvm.PlatformType", "invoke", "()Lcom/kakao/emoticon/net/e;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonApiServiceImpl.apiClass.2 extends Lambda implements a {
    public static final EmoticonApiServiceImpl.apiClass.2 INSTANCE;

    static {
        EmoticonApiServiceImpl.apiClass.2.INSTANCE = new EmoticonApiServiceImpl.apiClass.2();
    }

    public EmoticonApiServiceImpl.apiClass.2() {
        super(0);
    }

    public final e invoke() {
        return (e)i.INSTANCE.getInstance().create(e.class);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

