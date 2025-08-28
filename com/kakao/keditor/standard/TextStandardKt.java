package com.kakao.keditor.standard;

import U7.l;
import com.kakao.keditor.plugin.itemspec.paragraph.URLInfo;
import java.text.BreakIterator;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.Regex;
import kotlin.text.T;
import kotlin.text.s;
import kotlin.text.t;
import kotlin.text.x;
import kotlin.text.z;

@Metadata(d1 = {"\u00002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\n\u001A\u001D\u0010\u0004\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001A/\u0010\n\u001A\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0012\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000B\u001A#\u0010\u000F\u001A\u00020\u000E*\u00020\u00002\u0006\u0010\f\u001A\u00020\u00012\u0006\u0010\r\u001A\u00020\u0001H\u0000¢\u0006\u0004\b\u000F\u0010\u0010\u001A\u0013\u0010\u0012\u001A\u00020\u000E*\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001A\u0011\u0010\u0014\u001A\u00020\u0001*\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001A\u0019\u0010\u0017\u001A\u00020\u0007*\u00020\u00072\u0006\u0010\u0016\u001A\u00020\u0001¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u0019\u001A\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001A¨\u0006\u001B"}, d2 = {"", "", "cursorPosition", "Lcom/kakao/keditor/plugin/itemspec/paragraph/URLInfo;", "getUrlOrNull", "(Ljava/lang/CharSequence;I)Lcom/kakao/keditor/plugin/itemspec/paragraph/URLInfo;", "Lkotlin/Function1;", "", "Lkotlin/L;", "block", "ifHasUrl", "(Ljava/lang/CharSequence;ILU7/l;)V", "start", "after", "", "checkLineBreakInput", "(Ljava/lang/CharSequence;II)Z", "", "isLineBreak", "(C)Z", "getGraphemeLength", "(Ljava/lang/String;)I", "endOffset", "getBreakIteratorSubstring", "(Ljava/lang/String;I)Ljava/lang/String;", "URL_PATTERN", "Ljava/lang/String;", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class TextStandardKt {
    public static final String URL_PATTERN = "(\\s|^)((www\\.)|(m\\.)|(http://)|(https://))[-a-zA-Z0-9가-힣@:%._+~#=]{1,256}\\.[a-z]{2,6}\\b[-a-zA-Z0-9가-힣@:%_+.~#?&/=()\\[\\]!$\'*,;]*";

    public static final boolean checkLineBreakInput(CharSequence charSequence0, int v, int v1) {
        A.checkNotNullParameter(charSequence0, "<this>");
        return v1 == 1 && charSequence0.length() > 0 && charSequence0.length() > v && TextStandardKt.isLineBreak(charSequence0.charAt(v));
    }

    public static final String getBreakIteratorSubstring(String s, int v) {
        A.checkNotNullParameter(s, "<this>");
        BreakIterator breakIterator0 = BreakIterator.getCharacterInstance();
        breakIterator0.setText(s);
        int v1 = breakIterator0.following(v - 2);
        if(v1 >= 0) {
            s = s.substring(0, v1);
            A.checkNotNullExpressionValue(s, "substring(...)");
        }
        return s;
    }

    public static final int getGraphemeLength(String s) {
        A.checkNotNullParameter(s, "<this>");
        BreakIterator breakIterator0 = BreakIterator.getCharacterInstance();
        breakIterator0.setText(s);
        return breakIterator0.last();
    }

    public static final URLInfo getUrlOrNull(CharSequence charSequence0, int v) {
        A.checkNotNullParameter(charSequence0, "<this>");
        if(v <= 0) {
            return null;
        }
        String s = charSequence0.subSequence(0, Math.min(charSequence0.length(), v - 1)).toString();
        String s1 = System.lineSeparator();
        A.checkNotNullExpressionValue(s1, "lineSeparator(...)");
        String s2 = (String)s0.getOrNull(s0.reversed(T.split$default(s, new String[]{s1, " "}, false, 0, 6, null)), 0);
        if(s2 != null && s2.length() == T.trimEnd(s2).toString().length()) {
            x x0 = Regex.find$default(new Regex("(\\s|^)((www\\.)|(m\\.)|(http://)|(https://))[-a-zA-Z0-9가-힣@:%._+~#=]{1,256}\\.[a-z]{2,6}\\b[-a-zA-Z0-9가-힣@:%_+.~#?&/=()\\[\\]!$\'*,;]*"), s2, 0, 2, null);
            if(x0 != null) {
                t t0 = ((kotlin.text.A)x0).getGroups();
                if(t0 != null) {
                    s s3 = ((z)t0).get(0);
                    if(s3 != null) {
                        String s4 = T.trimStart(s3.getValue()).toString();
                        return N.startsWith$default(s4, "http", false, 2, null) ? new URLInfo(s4, s4) : new URLInfo(s4, "http://" + s4);
                    }
                }
            }
        }
        return null;
    }

    public static final void ifHasUrl(CharSequence charSequence0, int v, l l0) {
        A.checkNotNullParameter(charSequence0, "<this>");
        A.checkNotNullParameter(l0, "block");
        URLInfo uRLInfo0 = TextStandardKt.getUrlOrNull(charSequence0, v);
        if(uRLInfo0 != null) {
            l0.invoke(uRLInfo0.getLinkUrl());
        }
    }

    public static final boolean isLineBreak(char c) {
        return A.areEqual(String.valueOf(c), System.lineSeparator());
    }
}

