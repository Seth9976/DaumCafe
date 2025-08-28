package com.kakao.tv.ad;

import U7.l;
import com.kakao.tv.ad.http.HttpParameter;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J[\u0010\r\u001A\u00020\t2\u0006\u0010\u0003\u001A\u00020\u00022\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u00022\u0012\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\t0\u0007H&¢\u0006\u0004\b\r\u0010\u000EJG\u0010\u0012\u001A\u00020\t2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0010\u001A\u00020\u000F2\u0012\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\t0\u0007H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001F\u0010\u0015\u001A\u00020\t2\u0006\u0010\u0014\u001A\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/tv/ad/KTVAdProvider;", "", "", "url", "", "header", "body", "Lkotlin/Function1;", "Lcom/kakao/tv/ad/model/VMapModel;", "Lkotlin/L;", "onSuccess", "Lcom/kakao/tv/ad/exception/KTVAdException;", "onFail", "loadVmap", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;LU7/l;LU7/l;)V", "Lcom/kakao/tv/ad/http/HttpParameter;", "param", "Lcom/kakao/tv/ad/model/VastModel;", "loadVast", "(Ljava/lang/String;Lcom/kakao/tv/ad/http/HttpParameter;LU7/l;LU7/l;)V", "prefix", "sendTracking", "(Ljava/lang/String;Ljava/lang/String;)V", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public interface KTVAdProvider {
    void loadVast(String arg1, HttpParameter arg2, l arg3, l arg4);

    void loadVmap(String arg1, Map arg2, String arg3, l arg4, l arg5);

    void sendTracking(String arg1, String arg2);
}

