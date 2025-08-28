package com.kakao.tv.player.utils;

import com.google.gson.i;
import com.google.gson.k;
import com.google.gson.l;
import com.kakao.tv.player.develop.PreRollType;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0007\u001A\u0015\u0010\u0002\u001A\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001A\u0015\u0010\u0004\u001A\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001A\u001D\u0010\b\u001A\u00020\u0007*\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001A\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001A\u000F\u0010\n\u001A\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000B\u001A\u0013\u0010\r\u001A\u00020\f*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000E\u001A\u0013\u0010\u000F\u001A\u00020\f*\u00020\u0000H\u0000¢\u0006\u0004\b\u000F\u0010\u000E\u001A\u0011\u0010\u0010\u001A\u00020\f*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u000E\u001A\u0011\u0010\u0011\u001A\u00020\u0000*\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/google/gson/i;", "", "isNull", "(Lcom/google/gson/i;)Z", "isNotNull", "Lcom/kakao/tv/player/develop/PreRollType;", "preRollType", "Lkotlin/L;", "convert", "(Lcom/google/gson/i;Lcom/kakao/tv/player/develop/PreRollType;)V", "getSampleAdJsonElement", "()Lcom/google/gson/i;", "", "getReqUrl", "(Lcom/google/gson/i;)Ljava/lang/String;", "getBodyString", "toJson", "toJsonElement", "(Ljava/lang/String;)Lcom/google/gson/i;", "kakaotv-player-release"}, k = 2, mv = {1, 4, 1})
public final class JsonUtils {
    public static final void convert(i i0, PreRollType preRollType0) {
        A.checkNotNullParameter(preRollType0, "preRollType");
        if(i0 != null) {
            if(i0.getAsJsonObject().has("req_url")) {
                i0.getAsJsonObject().remove("req_url");
            }
            i0.getAsJsonObject().addProperty("req_url", "http://videoapp.devel.kakao.com/vmap/" + preRollType0.getCode());
        }
    }

    public static final String getBodyString(i i0) {
        A.checkNotNullParameter(i0, "$this$getBodyString");
        return JsonUtils.toJson(i0);
    }

    public static final String getReqUrl(i i0) {
        A.checkNotNullParameter(i0, "$this$getReqUrl");
        k k0 = i0.getAsJsonObject();
        if(k0 != null) {
            i i1 = k0.get("req_url");
            if(i1 != null) {
                String s = i1.getAsString();
                return s == null ? "" : s;
            }
        }
        return "";
    }

    public static final i getSampleAdJsonElement() {
        return JsonUtils.toJsonElement("{\"req_url\":\"https://vads-api.ad.daum.net/xylophone/adrequest/vmap/accept\",\"imp_request\":{\"phase\":\"\",\"uuid\":\"9c1c40e1cc7027806e015c208504c617\",\"tid\":\"c02ccc2465f9ba1693e6d66cfe086e90\",\"ctry\":\"KR\",\"replay\":\"#IMP_REQUEST__REPLAY#\",\"grade\":0,\"cp_id\":\"C1\",\"content_id\":\"317257481\",\"channel_id\":2653176,\"media_type\":\"vod\",\"category_id\":51,\"dsp_data\":{\"ispay\":\"N\",\"gender\":3,\"vodtype\":\"C\",\"section\":\"02\",\"media\":\"DAUM\",\"playtime\":42,\"starttime\":\"1650\",\"uuid\":\"9c1c40e1cc7027806e015c208504c617\",\"tid\":\"c02ccc2465f9ba1693e6d66cfe086e90\",\"platform\":\"MOBILEAPP\",\"telco\":\"ETC\",\"targetnation\":\"KR\",\"isonair\":\"Y\",\"programid\":\"S01_V0000330171\",\"devicemodel\":\"\",\"adtype\":\"PRE\",\"playertype\":\"ANDROID\",\"os\":\"ANDROID\",\"adlink\":\"cpid=C1&channelid=S01&category=01&section=02&programid=S01_V0000330171&clipid=S01_22000312338&contentnumber=432&targetnation=KR&isonair=Y&ispay=N&vodtype=C&broaddate=20181230&playtime=42&starttime=0&endtime=0\",\"cpid\":\"C1\",\"contentnumber\":432,\"endtime\":\"1825\",\"version\":\"2.0\",\"referrer\":\"\",\"site\":\"TVPOT\",\"broaddate\":\"20181230\",\"tagsection\":\"1t_kakaotv\",\"clipid\":\"S01_22000312338\",\"customkeyword\":\"\",\"location\":\"1t_kakaotv\",\"page\":\"1t_kakaotv\",\"channelid\":\"S01\",\"age\":99},\"dsp_id\":\"smr\",\"svc_id\":\"kakaotv\",\"player_type\":\"#IMP_REQUEST__PLAYER_TYPE#\"},\"device\":{\"ua\":\"Dalvik/2.1.0 (Linux; U; Android 8.1.0; Android SDK built for x86 Build/OSM1.180201.007); Android 8.1.0; API 27; Android SDK built for x86; Monet-Android/2.3.1-RC1-SNAPSHOT; kakaotv-player; mobile\",\"ip\":\"172.26.114.97\",\"os\":\"#DEVICE__OS#\",\"maker\":\"#DEVICE__MAKER#\",\"local\":\"#DEVICE__LOCALE#\",\"model\":\"#DEVICE__MODEL#\",\"version\":\"#DEVICE__VERSION#\",\"device_type\":1,\"device_id\":\"#DEVICE__ID#\"},\"info\":{\"req_time\":\"#INFO__REQ_TIME#\",\"api_version\":\"1.3\"},\"user\":{\"ad_user_id\":\"\"},\"app_data\":{\"service\":\"sample_tv_sdk\",\"section\":\"sample_feed\",\"player\":\"monet_android\"},\"use_gdn\":false,\"phase_data\":{\"post\":{\"dsp_data\":{\"adtype\":\"POST\"}}}}");
    }

    public static final boolean isNotNull(i i0) {
        return i0 != null && !i0.isJsonNull();
    }

    // 去混淆评级： 低(20)
    public static final boolean isNull(i i0) {
        return i0 != null && i0.isJsonNull();
    }

    public static final String toJson(i i0) {
        A.checkNotNullParameter(i0, "$this$toJson");
        String s = GsonFactory.INSTANCE.getGsonForApi().toJson(i0);
        A.checkNotNullExpressionValue(s, "GsonFactory.gsonForApi.toJson(this)");
        return s;
    }

    public static final i toJsonElement(String s) {
        A.checkNotNullParameter(s, "$this$toJsonElement");
        i i0 = new l().parse(s);
        A.checkNotNullExpressionValue(i0, "JsonParser().parse(this)");
        return i0;
    }
}

