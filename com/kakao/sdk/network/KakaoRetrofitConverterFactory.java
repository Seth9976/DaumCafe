package com.kakao.sdk.network;

import com.kakao.sdk.common.json.IntDate;
import com.kakao.sdk.common.json.MapToQuery;
import com.kakao.sdk.common.util.KakaoJson;
import com.kakao.sdk.common.util.Utility;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import retrofit2.g0;
import retrofit2.r;
import retrofit2.s;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\r\u001A\u000E\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000B2\u0006\u0010\u0005\u001A\u00020\u00042\u000E\u0010\b\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00062\u0006\u0010\n\u001A\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/sdk/network/KakaoRetrofitConverterFactory;", "Lretrofit2/r;", "<init>", "()V", "Ljava/lang/reflect/Type;", "type", "", "", "annotations", "Lretrofit2/g0;", "retrofit", "Lretrofit2/s;", "", "stringConverter", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/g0;)Lretrofit2/s;", "network_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class KakaoRetrofitConverterFactory extends r {
    public KakaoRetrofitConverterFactory() {
        super();
    }

    @Override  // retrofit2.r
    public s stringConverter(Type type0, Annotation[] arr_annotation, g0 g00) {
        int v = 0;
        A.checkNotNullParameter(type0, "type");
        A.checkNotNullParameter(arr_annotation, "annotations");
        A.checkNotNullParameter(g00, "retrofit");
        if(A.areEqual(type0, String.class)) {
            return null;
        }
        if(type0 instanceof Class && ((Class)type0).isEnum()) {
            return new b(0);
        }
        if(A.areEqual(type0, Date.class)) {
            ArrayList arrayList0 = new ArrayList();
            int v1 = 0;
            while(v1 < arr_annotation.length) {
                Annotation annotation0 = arr_annotation[v1];
                ++v1;
                if(annotation0 instanceof IntDate) {
                    arrayList0.add(annotation0);
                }
            }
            if(((IntDate)s0.firstOrNull(arrayList0)) != null) {
                return new b(1);
            }
        }
        if(type0 instanceof ParameterizedType && A.areEqual(((ParameterizedType)type0).getRawType(), Map.class)) {
            ArrayList arrayList1 = new ArrayList();
            while(v < arr_annotation.length) {
                Annotation annotation1 = arr_annotation[v];
                ++v;
                if(annotation1 instanceof MapToQuery) {
                    arrayList1.add(annotation1);
                }
            }
            return ((MapToQuery)s0.firstOrNull(arrayList1)) == null ? new b(3) : new b(2);
        }
        return new b(3);
    }

    private static final String stringConverter$lambda-0(Enum enum0) {
        A.checkNotNullParameter(enum0, "enum");
        String s = KakaoJson.INSTANCE.toJson(enum0);
        String s1 = s.substring(1, s.length() - 1);
        A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
        return s1;
    }

    private static final String stringConverter$lambda-2$lambda-1(Date date0) {
        A.checkNotNullParameter(date0, "value");
        return String.valueOf(date0.getTime() / 1000L);
    }

    private static final String stringConverter$lambda-4$lambda-3(Map map0) {
        A.checkNotNullParameter(map0, "map");
        return Utility.INSTANCE.buildQuery(map0);
    }

    private static final String stringConverter$lambda-5(Object object0) {
        A.checkNotNullParameter(object0, "value");
        return KakaoJson.INSTANCE.toJson(object0);
    }
}

