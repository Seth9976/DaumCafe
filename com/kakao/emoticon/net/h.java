package com.kakao.emoticon.net;

import android.os.Build.VERSION;
import ce.i;
import com.kakao.emoticon.KakaoEmoticon;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;
import okhttp3.D0;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.v0;
import retrofit2.y;

public final class h implements h0 {
    public h() {
        super();
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        k k0;
        A.checkNotNullParameter(e00, "chain");
        y y0 = (y)((i)e00).request().tag(y.class);
        if(y0 == null) {
            k0 = null;
        }
        else {
            Method method0 = y0.method();
            k0 = method0 == null ? null : ((k)method0.getAnnotation(k.class));
        }
        if(k0 != null) {
            v0 v00 = ((i)e00).request().newBuilder();
            HashMap hashMap0 = new HashMap();
            hashMap0.put("Content-Type", "application/x-www-form-urlencoded");
            hashMap0.put("Accept", "*/*");
            hashMap0.put("User-Agent", "os/android-" + Build.VERSION.SDK_INT);
            hashMap0.put("EA", j.INSTANCE.getEAHeader());
            KakaoEmoticon kakaoEmoticon0 = KakaoEmoticon.INSTANCE;
            String s = kakaoEmoticon0.getKAHeader();
            if(s != null) {
                hashMap0.put("KA", s);
            }
            if(KakaoEmoticon.isConnectedAccount()) {
                switch(g.$EnumSwitchMapping$0[KakaoEmoticon.getIdpType().ordinal()]) {
                    case 1: {
                        String s2 = KakaoEmoticon.getIdpToken();
                        if(s2 == null) {
                            s2 = com.kakao.emoticon.util.j.EMPTY;
                        }
                        A.checkNotNullExpressionValue(s2, "KakaoEmoticon.idpToken ?: StringUtils.EMPTY");
                        hashMap0.put("Cookie", s2);
                        StringBuilder stringBuilder1 = new StringBuilder("KakaoAK ");
                        String s3 = kakaoEmoticon0.getAppKey();
                        if(s3 == null) {
                            s3 = com.kakao.emoticon.util.j.EMPTY;
                        }
                        stringBuilder1.append(s3);
                        hashMap0.put("Authorization", stringBuilder1.toString());
                        break;
                    }
                    case 2: {
                        String s4 = KakaoEmoticon.getIdpToken();
                        if(s4 == null) {
                            s4 = com.kakao.emoticon.util.j.EMPTY;
                        }
                        A.checkNotNullExpressionValue(s4, "KakaoEmoticon.idpToken ?: StringUtils.EMPTY");
                        hashMap0.put("LKA", s4);
                        StringBuilder stringBuilder2 = new StringBuilder("KakaoAK ");
                        String s5 = kakaoEmoticon0.getAppKey();
                        if(s5 == null) {
                            s5 = com.kakao.emoticon.util.j.EMPTY;
                        }
                        stringBuilder2.append(s5);
                        hashMap0.put("Authorization", stringBuilder2.toString());
                        break;
                    }
                    default: {
                        StringBuilder stringBuilder0 = new StringBuilder("Bearer ");
                        String s1 = KakaoEmoticon.getIdpToken();
                        if(s1 == null) {
                            s1 = com.kakao.emoticon.util.j.EMPTY;
                        }
                        stringBuilder0.append(s1);
                        hashMap0.put("Authorization", stringBuilder0.toString());
                    }
                }
            }
            else {
                StringBuilder stringBuilder3 = new StringBuilder("KakaoAK ");
                String s6 = kakaoEmoticon0.getAppKey();
                if(s6 == null) {
                    s6 = com.kakao.emoticon.util.j.EMPTY;
                }
                stringBuilder3.append(s6);
                hashMap0.put("Authorization", stringBuilder3.toString());
            }
            for(Object object0: hashMap0.entrySet()) {
                v00.header(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue()));
            }
            return ((i)e00).proceed(v00.build());
        }
        return ((i)e00).proceed(((i)e00).request());
    }
}

