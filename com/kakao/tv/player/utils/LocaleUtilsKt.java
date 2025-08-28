package com.kakao.tv.player.utils;

import android.annotation.TargetApi;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.text.Regex;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0002\"\u001C\u0010\u0000\u001A\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0018\u0010\u0004\u001A\u00020\u0005*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001A\u0004\b\u0006\u0010\u0007\"\u0018\u0010\b\u001A\u00020\u0005*\u00020\u00028CX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\t\u0010\u0007\"\u0018\u0010\n\u001A\u00020\u0005*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u000B\u0010\u0007\"\u0018\u0010\f\u001A\u00020\r*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001A\u0004\b\f\u0010\u000E¨\u0006\u000F"}, d2 = {"supportedLanguageList", "", "Ljava/util/Locale;", "kotlin.jvm.PlatformType", "bcp47Language", "", "getBcp47Language", "(Ljava/util/Locale;)Ljava/lang/String;", "bcp47LanguageApi21", "getBcp47LanguageApi21", "bcp47LanguageBase", "getBcp47LanguageBase", "isSupportedLanguage", "", "(Ljava/util/Locale;)Z", "kakaotv-player-release"}, k = 2, mv = {1, 4, 1})
public final class LocaleUtilsKt {
    private static final List supportedLanguageList;

    static {
        LocaleUtilsKt.supportedLanguageList = h0.listOf(new Locale[]{Locale.KOREAN, Locale.ENGLISH});
    }

    public static final String getBcp47Language(Locale locale0) {
        A.checkNotNullParameter(locale0, "$this$bcp47Language");
        return LocaleUtilsKt.getBcp47LanguageApi21(locale0);
    }

    @TargetApi(21)
    private static final String getBcp47LanguageApi21(Locale locale0) {
        String s = locale0.toLanguageTag();
        A.checkNotNullExpressionValue(s, "toLanguageTag()");
        return s;
    }

    private static final String getBcp47LanguageBase(Locale locale0) {
        String s = locale0.getLanguage();
        String s1 = locale0.getCountry();
        String s2 = locale0.getVariant();
        String s3 = "";
        if(A.areEqual(s, "no") && A.areEqual(s1, "NO") && A.areEqual(s2, "NY")) {
            s = "nn";
            s1 = "NO";
            s2 = "";
        }
        A.checkNotNullExpressionValue(s, "language");
        if(s.length() == 0 || !new Regex("\\p{Alpha}{2,8}").matches(s)) {
            s = "und";
        }
        else if(A.areEqual(s, "iw")) {
            s = "he";
        }
        else if(A.areEqual(s, "in")) {
            s = "id";
        }
        else if(A.areEqual(s, "ji")) {
            s = "yi";
        }
        A.checkNotNullExpressionValue(s1, "region");
        if(!new Regex("\\p{Alpha}{2}|\\p{Digit}{3}").matches(s1)) {
            s1 = "";
        }
        A.checkNotNullExpressionValue(s2, "variant");
        if(new Regex("\\p{Alnum}{5,8}|\\p{Digit}\\p{Alnum}{3}").matches(s2)) {
            s3 = s2;
        }
        StringBuilder stringBuilder0 = new StringBuilder(s);
        if(s1.length() > 0) {
            stringBuilder0.append('-');
            stringBuilder0.append(s1);
        }
        if(s3.length() > 0) {
            stringBuilder0.append('-');
            stringBuilder0.append(s3);
        }
        String s4 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s4, "bcp47Tag.toString()");
        return s4;
    }

    public static final boolean isSupportedLanguage(Locale locale0) {
        A.checkNotNullParameter(locale0, "$this$isSupportedLanguage");
        Iterable iterable0 = LocaleUtilsKt.supportedLanguageList;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                A.checkNotNullExpressionValue(((Locale)object0), "it");
                if(A.areEqual(((Locale)object0).getLanguage(), locale0.getLanguage())) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }
}

