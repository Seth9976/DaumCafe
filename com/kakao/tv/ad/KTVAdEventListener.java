package com.kakao.tv.ad;

import com.kakao.tv.ad.exception.KTVAdException;
import com.kakao.tv.ad.model.ADBanner;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000B\u001A\u00020\u0004H&¢\u0006\u0004\b\u000B\u0010\fJ\u001D\u0010\u000F\u001A\u00020\u00042\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00020\rH&¢\u0006\u0004\b\u000F\u0010\u0010J\u0019\u0010\u0013\u001A\u00020\u00042\b\u0010\u0012\u001A\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0016\u001A\u00020\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001A\u001A\u00020\u00178&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u001A\u0010\u001B¨\u0006\u001C"}, d2 = {"Lcom/kakao/tv/ad/KTVAdEventListener;", "", "", "url", "Lkotlin/L;", "onStartAdVideo", "(Ljava/lang/String;)V", "", "contentsPositionMs", "onStartContentsVideo", "(J)V", "onFinishAllAdVideo", "()V", "", "timeoffsets", "onMidRollTimeoffsets", "(Ljava/util/List;)V", "Lcom/kakao/tv/ad/model/ADBanner;", "adBanner", "onChangedSMRAdBanner", "(Lcom/kakao/tv/ad/model/ADBanner;)V", "Lcom/kakao/tv/ad/exception/KTVAdException;", "exception", "", "onInterceptException", "(Lcom/kakao/tv/ad/exception/KTVAdException;)Z", "isAdPlaying", "()Z", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public interface KTVAdEventListener {
    boolean isAdPlaying();

    void onChangedSMRAdBanner(ADBanner arg1);

    void onFinishAllAdVideo();

    boolean onInterceptException(KTVAdException arg1);

    void onMidRollTimeoffsets(List arg1);

    void onStartAdVideo(String arg1);

    void onStartContentsVideo(long arg1);
}

