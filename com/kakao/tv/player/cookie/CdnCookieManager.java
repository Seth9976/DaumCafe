package com.kakao.tv.player.cookie;

import android.net.Uri;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001B\u0010\u0007\u001A\u00020\u00042\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0007\u0010\fJ\u001B\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u000E\u001A\u00020\r¢\u0006\u0004\b\u000F\u0010\u0010R$\u0010\u000B\u001A\u0012\u0012\u0004\u0012\u00020\n0\u0011j\b\u0012\u0004\u0012\u00020\n`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000B\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/tv/player/cookie/CdnCookieManager;", "", "<init>", "()V", "Lkotlin/L;", "clear", "manager", "setCookie", "(Lcom/kakao/tv/player/cookie/CdnCookieManager;)V", "", "Ljava/net/HttpCookie;", "cookieList", "(Ljava/util/List;)V", "", "videoUrl", "getCookie", "(Ljava/lang/String;)Ljava/util/List;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class CdnCookieManager {
    private final ArrayList cookieList;

    public CdnCookieManager() {
        super();
        this.cookieList = new ArrayList();
    }

    public final void clear() {
        this.cookieList.clear();
    }

    public final List getCookie(String s) {
        A.checkNotNullParameter(s, "videoUrl");
        Uri uri0 = Uri.parse(s);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.cookieList) {
            HttpCookie httpCookie0 = (HttpCookie)object0;
            A.checkNotNullExpressionValue(uri0, "uri");
            String s1 = uri0.getHost();
            String s2 = uri0.getPath();
            if(s1 != null && s1.length() != 0) {
                String s3 = httpCookie0.getDomain();
                A.checkNotNullExpressionValue(s3, "it.domain");
                if(!T.contains$default(s1, s3, false, 2, null)) {
                }
                else if(s2 != null && s2.length() != 0) {
                    String s4 = httpCookie0.getPath();
                    A.checkNotNullExpressionValue(s4, "it.path");
                    if(T.contains$default(s2, s4, false, 2, null)) {
                        arrayList0.add(object0);
                    }
                }
                else {
                    arrayList0.add(object0);
                }
            }
        }
        List list0 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            list0.add(((HttpCookie)object1).toString());
        }
        return list0;
    }

    public final void setCookie(CdnCookieManager cdnCookieManager0) {
        A.checkNotNullParameter(cdnCookieManager0, "manager");
        this.cookieList.clear();
        this.cookieList.addAll(cdnCookieManager0.cookieList);
    }

    public final void setCookie(List list0) {
        A.checkNotNullParameter(list0, "cookieList");
        this.cookieList.clear();
        this.cookieList.addAll(list0);
    }
}

