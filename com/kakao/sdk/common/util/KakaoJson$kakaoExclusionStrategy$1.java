package com.kakao.sdk.common.util;

import com.google.gson.a;
import com.google.gson.b;
import com.kakao.sdk.common.json.Exclude;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001D\u0010\u0005\u001A\u00020\u00042\f\u0010\u0003\u001A\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001A\u00020\u00042\b\u0010\b\u001A\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"com/kakao/sdk/common/util/KakaoJson$kakaoExclusionStrategy$1", "Lcom/google/gson/a;", "Ljava/lang/Class;", "clazz", "", "shouldSkipClass", "(Ljava/lang/Class;)Z", "Lcom/google/gson/b;", "f", "shouldSkipField", "(Lcom/google/gson/b;)Z", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class KakaoJson.kakaoExclusionStrategy.1 implements a {
    public KakaoJson.kakaoExclusionStrategy.1() {
        super();
    }

    @Override  // com.google.gson.a
    public boolean shouldSkipClass(Class class0) {
        return false;
    }

    @Override  // com.google.gson.a
    public boolean shouldSkipField(b b0) {
        A.checkNotNull(b0);
        return ((Exclude)b0.getAnnotation(Exclude.class)) != null;
    }
}

