package com.kakao.sdk.network;

import java.util.Date;
import java.util.Map;
import retrofit2.s;

public final class b implements s {
    public final int a;

    public b(int v) {
        this.a = v;
        super();
    }

    @Override  // retrofit2.s
    public final Object convert(Object object0) {
        switch(this.a) {
            case 0: {
                return KakaoRetrofitConverterFactory.stringConverter$lambda-0(((Enum)object0));
            }
            case 1: {
                return KakaoRetrofitConverterFactory.stringConverter$lambda-2$lambda-1(((Date)object0));
            }
            case 2: {
                return KakaoRetrofitConverterFactory.stringConverter$lambda-4$lambda-3(((Map)object0));
            }
            default: {
                return KakaoRetrofitConverterFactory.stringConverter$lambda-5(object0);
            }
        }
    }
}

