package com.kakao.tv.ad;

import com.kakao.tv.ad.model.Creative;
import com.kakao.tv.ad.model.CreativeExtension;
import com.kakao.tv.ad.model.VastAdModel;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000B\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u00052\b\u0010\b\u001A\u0004\u0018\u00010\u00072\b\u0010\n\u001A\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u000F\u0010\u000E\u001A\u00020\u0002H&¢\u0006\u0004\b\u000E\u0010\u0004J\u000F\u0010\u000F\u001A\u00020\u0002H&¢\u0006\u0004\b\u000F\u0010\u0004J\u000F\u0010\u0010\u001A\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0004J\u000F\u0010\u0011\u001A\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001A\u00020\u00022\u0006\u0010\u0013\u001A\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001F\u0010\u0019\u001A\u00020\u00022\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0018\u001A\u00020\u0016H&¢\u0006\u0004\b\u0019\u0010\u001AJ\u000F\u0010\u001B\u001A\u00020\u0002H&¢\u0006\u0004\b\u001B\u0010\u0004J\u000F\u0010\u001C\u001A\u00020\u0002H&¢\u0006\u0004\b\u001C\u0010\u0004J\u000F\u0010\u001D\u001A\u00020\u0002H&¢\u0006\u0004\b\u001D\u0010\u0004J\u000F\u0010\u001E\u001A\u00020\u0002H&¢\u0006\u0004\b\u001E\u0010\u0004¨\u0006\u001F"}, d2 = {"Lcom/kakao/tv/ad/KTVAdTracker;", "", "Lkotlin/L;", "clear", "()V", "Lcom/kakao/tv/ad/model/VastAdModel;", "vastAdModel", "Lcom/kakao/tv/ad/model/Creative;", "creative", "Lcom/kakao/tv/ad/model/CreativeExtension;", "extension", "setVastModel", "(Lcom/kakao/tv/ad/model/VastAdModel;Lcom/kakao/tv/ad/model/Creative;Lcom/kakao/tv/ad/model/CreativeExtension;)V", "onImpression", "onStart", "onResume", "onPause", "onSkip", "", "error", "onError", "(Ljava/lang/String;)V", "", "currentPositionMs", "durationMs", "onProgress", "(JJ)V", "onComplete", "onClickAdMore", "onClickAdTextBanner", "onClickAdUnMute", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public interface KTVAdTracker {
    void clear();

    void onClickAdMore();

    void onClickAdTextBanner();

    void onClickAdUnMute();

    void onComplete();

    void onError(String arg1);

    void onImpression();

    void onPause();

    void onProgress(long arg1, long arg2);

    void onResume();

    void onSkip();

    void onStart();

    void setVastModel(VastAdModel arg1, Creative arg2, CreativeExtension arg3);
}

