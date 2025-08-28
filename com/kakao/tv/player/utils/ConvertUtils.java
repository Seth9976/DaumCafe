package com.kakao.tv.player.utils;

import android.content.Context;
import com.kakao.tv.player.R.string;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004¨\u0006\b"}, d2 = {"Lcom/kakao/tv/player/utils/ConvertUtils;", "", "()V", "getLanguageText", "", "context", "Landroid/content/Context;", "language", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ConvertUtils {
    public static final ConvertUtils INSTANCE;

    static {
        ConvertUtils.INSTANCE = new ConvertUtils();
    }

    private ConvertUtils() {
        super();
    }

    public final String getLanguageText(Context context0, String s) {
        String s3;
        String s1;
        A.checkNotNullParameter(context0, "context");
        if(s != null && s.hashCode() == 0x1AD6F && s.equals("off")) {
            s1 = context0.getString(string.subtitle_language_off_item);
            A.checkNotNullExpressionValue(s1, "context.getString(R.stri…btitle_language_off_item)");
            return s1;
        }
        List list0 = s == null ? null : T.split$default(s, new String[]{"-"}, false, 0, 6, null);
        String s2 = "";
        if(list0 == null) {
            s3 = "";
        }
        else {
            s3 = (String)s0.getOrNull(list0, 0);
            if(s3 == null) {
                s3 = "";
            }
        }
        if(list0 != null) {
            String s4 = (String)s0.getOrNull(list0, 1);
            if(s4 != null) {
                s2 = s4;
            }
        }
        Locale locale0 = new Locale(s3, s2);
        s1 = locale0.getDisplayLanguage(locale0);
        A.checkNotNullExpressionValue(s1, "locale.getDisplayLanguage(locale)");
        return s1;
    }
}

