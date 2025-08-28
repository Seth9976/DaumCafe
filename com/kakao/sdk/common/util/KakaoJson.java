package com.kakao.sdk.common.util;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.d;
import com.google.gson.e;
import com.kakao.sdk.common.json.KakaoTypeAdapterFactory;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import u6.a;

@Metadata(d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001A\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001A\u00020\u00052\f\u0010\b\u001A\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000BJ+\u0010\u000F\u001A\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000E\u001A\u00020\f¢\u0006\u0004\b\u000F\u0010\u0010J\u001B\u0010\u0012\u001A\u00020\u0005\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0011\u001A\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001A\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\r\u001A\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001A\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001C\u0010\u001B\u001A\n \u001A*\u0004\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001B\u0010\u001CR\u0017\u0010\u001E\u001A\u00020\u001D8\u0006¢\u0006\f\n\u0004\b\u001E\u0010\u001F\u001A\u0004\b \u0010!R\u0017\u0010\"\u001A\u00020\u001D8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001F\u001A\u0004\b#\u0010!¨\u0006$"}, d2 = {"Lcom/kakao/sdk/common/util/KakaoJson;", "", "<init>", "()V", "T", "", "string", "Ljava/lang/Class;", "type", "", "listFromJson", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;", "Ljava/lang/reflect/Type;", "type1", "type2", "parameterizedFromJson", "(Ljava/lang/String;Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "model", "toJson", "(Ljava/lang/Object;)Ljava/lang/String;", "fromJson", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "com/kakao/sdk/common/util/KakaoJson$kakaoExclusionStrategy$1", "kakaoExclusionStrategy", "Lcom/kakao/sdk/common/util/KakaoJson$kakaoExclusionStrategy$1;", "Lcom/google/gson/e;", "kotlin.jvm.PlatformType", "internalBuilder", "Lcom/google/gson/e;", "Lcom/google/gson/d;", "base", "Lcom/google/gson/d;", "getBase", "()Lcom/google/gson/d;", "pretty", "getPretty", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class KakaoJson {
    public static final KakaoJson INSTANCE;
    private static final d base;
    private static final e internalBuilder;
    private static final KakaoJson.kakaoExclusionStrategy.1 kakaoExclusionStrategy;
    private static final d pretty;

    static {
        KakaoJson.INSTANCE = new KakaoJson();
        KakaoJson.kakaoExclusionStrategy.1 kakaoJson$kakaoExclusionStrategy$10 = new KakaoJson.kakaoExclusionStrategy.1();
        KakaoJson.kakaoExclusionStrategy = kakaoJson$kakaoExclusionStrategy$10;
        e e0 = new e().registerTypeAdapterFactory(new KakaoTypeAdapterFactory()).setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).addSerializationExclusionStrategy(kakaoJson$kakaoExclusionStrategy$10).addDeserializationExclusionStrategy(kakaoJson$kakaoExclusionStrategy$10);
        KakaoJson.internalBuilder = e0;
        d d0 = e0.create();
        A.checkNotNullExpressionValue(d0, "internalBuilder.create()");
        KakaoJson.base = d0;
        d d1 = e0.setPrettyPrinting().create();
        A.checkNotNullExpressionValue(d1, "internalBuilder.setPrettyPrinting().create()");
        KakaoJson.pretty = d1;
    }

    private KakaoJson() {
        super();
    }

    public final Object fromJson(String s, Type type0) {
        A.checkNotNullParameter(s, "string");
        A.checkNotNullParameter(type0, "type1");
        return KakaoJson.base.fromJson(s, type0);
    }

    public final d getBase() {
        return KakaoJson.base;
    }

    public final d getPretty() {
        return KakaoJson.pretty;
    }

    public final List listFromJson(String s, Class class0) {
        A.checkNotNullParameter(s, "string");
        A.checkNotNullParameter(class0, "type");
        Type type0 = a.getParameterized(List.class, new Type[]{class0}).getType();
        Object object0 = KakaoJson.base.fromJson(s, type0);
        A.checkNotNullExpressionValue(object0, "base.fromJson(string, Ty…::class.java, type).type)");
        return (List)object0;
    }

    public final Object parameterizedFromJson(String s, Type type0, Type type1) {
        A.checkNotNullParameter(s, "string");
        A.checkNotNullParameter(type0, "type1");
        A.checkNotNullParameter(type1, "type2");
        Type type2 = a.getParameterized(type0, new Type[]{type1}).getType();
        return KakaoJson.base.fromJson(s, type2);
    }

    public final String toJson(Object object0) {
        String s = KakaoJson.base.toJson(object0);
        A.checkNotNullExpressionValue(s, "base.toJson(model)");
        return s;
    }
}

