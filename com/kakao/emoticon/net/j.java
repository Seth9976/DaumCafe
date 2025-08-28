package com.kakao.emoticon.net;

import com.kakao.emoticon.util.ScreenUtils;
import kotlin.l;
import kotlin.n;

public final class j {
    public static final j INSTANCE;
    public static final l a;

    static {
        j.INSTANCE = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j.a = n.lazy(HeaderInfo.eAHeader.2.INSTANCE);
    }

    public static final String access$getEmoticonDensity$p(j j0) {
        j0.getClass();
        int v = ScreenUtils.INSTANCE.getDensityDPI();
        if(v <= 120) {
            return "ldpi";
        }
        if(v <= 0xA0) {
            return "mdpi";
        }
        if(v <= 0xF0) {
            return "hdpi";
        }
        if(v <= 320) {
            return "xhdpi";
        }
        if(v <= 480) {
            return "xxhdpi";
        }
        return v > 640 ? "xxhdpi" : "xxxhdpi";
    }

    public final String getEAHeader() {
        return (String)j.a.getValue();
    }
}

