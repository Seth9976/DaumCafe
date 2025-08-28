package com.kakao.tv.ad.util;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import org.xmlpull.v1.XmlPullParser;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\u001A/\u0010\u0006\u001A\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001A\u0013\u0010\t\u001A\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001A\u0013\u0010\u000B\u001A\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\u000B\u0010\n¨\u0006\f"}, d2 = {"Lorg/xmlpull/v1/XmlPullParser;", "", "name", "Lkotlin/Function1;", "Lkotlin/L;", "block", "foreachUntil", "(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;LU7/l;)V", "", "isEnd", "(Lorg/xmlpull/v1/XmlPullParser;)Z", "isStart", "kakaotv-ad-release"}, k = 2, mv = {1, 4, 1})
public final class ParserUtilsKt {
    public static final void foreachUntil(XmlPullParser xmlPullParser0, String s, l l0) {
        A.checkNotNullParameter(xmlPullParser0, "$this$foreachUntil");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(l0, "block");
        while(true) {
            xmlPullParser0.next();
            if(ParserUtilsKt.isEnd(xmlPullParser0) && A.areEqual(xmlPullParser0.getName(), s)) {
                break;
            }
            l0.invoke(xmlPullParser0);
        }
    }

    public static final boolean isEnd(XmlPullParser xmlPullParser0) {
        A.checkNotNullParameter(xmlPullParser0, "$this$isEnd");
        return xmlPullParser0.getEventType() == 3;
    }

    public static final boolean isStart(XmlPullParser xmlPullParser0) {
        A.checkNotNullParameter(xmlPullParser0, "$this$isStart");
        return xmlPullParser0.getEventType() == 2;
    }
}

