package com.kakao.adfit.ads.talk;

import androidx.lifecycle.y;
import com.kakao.adfit.ads.OnPrivateAdEventListener;
import com.kakao.adfit.ads.media.AdFitVideoAutoPlayPolicy;
import com.kakao.adfit.n.r;
import kotlin.Metadata;

@r
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0001(J\u001F\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000B\u001A\u00020\u0006H&¢\u0006\u0004\b\u000B\u0010\nJ\u000F\u0010\f\u001A\u00020\u0006H&¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u000E\u001A\u00020\r8&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u000E\u0010\u000FR\u0016\u0010\u0005\u001A\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0010\u0010\u0011R\u001C\u0010\u0017\u001A\u00020\u00128&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001E\u0010\u001D\u001A\u0004\u0018\u00010\u00188&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\u001E\u0010#\u001A\u0004\u0018\u00010\u001E8&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R\u0016\u0010\'\u001A\u0004\u0018\u00010$8&X¦\u0004¢\u0006\u0006\u001A\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/kakao/adfit/ads/talk/TalkNativeAdBinder;", "", "Landroidx/lifecycle/y;", "lifecycle", "Lcom/kakao/adfit/ads/talk/TalkNativeAdLayout;", "layout", "Lkotlin/L;", "bind", "(Landroidx/lifecycle/y;Lcom/kakao/adfit/ads/talk/TalkNativeAdLayout;)V", "unbind", "()V", "block", "closeExpandableAdView", "", "isBound", "()Z", "getLayout", "()Lcom/kakao/adfit/ads/talk/TalkNativeAdLayout;", "Lcom/kakao/adfit/ads/media/AdFitVideoAutoPlayPolicy;", "getVideoAutoPlayPolicy", "()Lcom/kakao/adfit/ads/media/AdFitVideoAutoPlayPolicy;", "setVideoAutoPlayPolicy", "(Lcom/kakao/adfit/ads/media/AdFitVideoAutoPlayPolicy;)V", "videoAutoPlayPolicy", "Lcom/kakao/adfit/ads/OnPrivateAdEventListener;", "getPrivateAdEventListener", "()Lcom/kakao/adfit/ads/OnPrivateAdEventListener;", "setPrivateAdEventListener", "(Lcom/kakao/adfit/ads/OnPrivateAdEventListener;)V", "privateAdEventListener", "Lcom/kakao/adfit/ads/talk/TalkNativeAdBinder$AdClickListener;", "getAdClickListener", "()Lcom/kakao/adfit/ads/talk/TalkNativeAdBinder$AdClickListener;", "setAdClickListener", "(Lcom/kakao/adfit/ads/talk/TalkNativeAdBinder$AdClickListener;)V", "adClickListener", "", "getFeedbackUrl", "()Ljava/lang/String;", "feedbackUrl", "AdClickListener", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public interface TalkNativeAdBinder {
    @r
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/adfit/ads/talk/TalkNativeAdBinder$AdClickListener;", "", "Lcom/kakao/adfit/ads/talk/TalkNativeAdBinder;", "binder", "Lkotlin/L;", "onAdClicked", "(Lcom/kakao/adfit/ads/talk/TalkNativeAdBinder;)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public interface AdClickListener {
        void onAdClicked(TalkNativeAdBinder arg1);
    }

    void bind(y arg1, TalkNativeAdLayout arg2);

    void block();

    void closeExpandableAdView();

    AdClickListener getAdClickListener();

    String getFeedbackUrl();

    TalkNativeAdLayout getLayout();

    OnPrivateAdEventListener getPrivateAdEventListener();

    AdFitVideoAutoPlayPolicy getVideoAutoPlayPolicy();

    boolean isBound();

    void setAdClickListener(AdClickListener arg1);

    void setPrivateAdEventListener(OnPrivateAdEventListener arg1);

    void setVideoAutoPlayPolicy(AdFitVideoAutoPlayPolicy arg1);

    void unbind();
}

