package com.kakao.tv.player.utils;

import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\b¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/utils/ImageUtil;", "", "()V", "makeAlvoloThumbnail", "", "url", "size", "adultThumbnail", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ImageUtil {
    public static final ImageUtil INSTANCE;

    static {
        ImageUtil.INSTANCE = new ImageUtil();
    }

    private ImageUtil() {
        super();
    }

    public final String makeAlvoloThumbnail(String s, String s1, boolean z) {
        String s2;
        A.checkNotNullParameter(s1, "size");
        if(s != null && !T.isBlank(s)) {
            try {
                s = URLEncoder.encode(s, "UTF-8");
            }
            catch(Throwable unused_ex) {
            }
            switch(s1) {
                case "C399x225": {
                    s2 = "R399x225";
                    break;
                }
                case "C435x270": {
                    s2 = "R435x270";
                    break;
                }
                case "C465x261": {
                    s2 = "R465x261";
                    break;
                }
                default: {
                    s2 = null;
                }
            }
            String s3 = z ? "https://img1.daumcdn.net/thumb/" + s1 + "/?fname=" + s + "&scode=kakaotv" + "&mode=watermark&wm_id=kakaotv_14" : "https://img1.daumcdn.net/thumb/" + s1 + "/?fname=" + s + "&scode=kakaotv";
            return !z || s2 == null ? s3 : s3 + "&wm_img_type1=" + s2;
        }
        return "";
    }

    public static String makeAlvoloThumbnail$default(ImageUtil imageUtil0, String s, String s1, boolean z, int v, Object object0) {
        if((v & 4) != 0) {
            z = false;
        }
        return imageUtil0.makeAlvoloThumbnail(s, s1, z);
    }
}

