package com.kakao.sdk.common.json;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.v;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import u6.a;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001A\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001A\u00020\u00052\f\u0010\b\u001A\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/sdk/common/json/KakaoTypeAdapterFactory;", "Lcom/google/gson/v;", "<init>", "()V", "T", "Lcom/google/gson/d;", "gson", "Lu6/a;", "type", "Lcom/google/gson/TypeAdapter;", "create", "(Lcom/google/gson/d;Lu6/a;)Lcom/google/gson/TypeAdapter;", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class KakaoTypeAdapterFactory implements v {
    public KakaoTypeAdapterFactory() {
        super();
    }

    @Override  // com.google.gson.v
    public TypeAdapter create(d d0, a a0) {
        A.checkNotNullParameter(d0, "gson");
        A.checkNotNullParameter(a0, "type");
        Class class0 = a0.getRawType();
        if(class0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<*>");
        }
        if(A.areEqual(class0, Date.class)) {
            return new KakaoDateTypeAdapter();
        }
        return class0.isEnum() ? new KakaoEnumTypeAdapter(class0) : null;
    }
}

