package com.kakao.emoticon.net;

import com.kakao.emoticon.controller.EmoticonManager;
import com.kakao.emoticon.net.response.EmoticonConfig;
import com.kakao.emoticon.net.response.EmoticonResourceAuth;
import java.util.Map;

public abstract class d {
    public static Object downloadEmoticonResource$default(e e0, String s, Map map0, kotlin.coroutines.d d0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadEmoticonResource");
        }
        if((v & 2) != 0) {
            EmoticonConfig emoticonConfig0 = EmoticonManager.INSTANCE.getEmoticonConfig();
            if(emoticonConfig0 != null) {
                EmoticonResourceAuth emoticonResourceAuth0 = emoticonConfig0.getResourceAuth();
                if(emoticonResourceAuth0 != null) {
                    return e0.downloadEmoticonResource(s, emoticonResourceAuth0.getToQueryMap(), d0);
                }
            }
            map0 = null;
        }
        return e0.downloadEmoticonResource(s, map0, d0);
    }
}

