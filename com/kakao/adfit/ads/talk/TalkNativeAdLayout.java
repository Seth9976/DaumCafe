package com.kakao.adfit.ads.talk;

import android.widget.FrameLayout;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.n.r;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@r
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001,B!\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000E\u001A\u0004\b\u000F\u0010\u0010R\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0017\u0010\u0018R$\u0010\u001F\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00198\u0000@BX\u0080\u000E¢\u0006\f\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u001D\u0010\u001ER.\u0010%\u001A\u0004\u0018\u00010\u00192\b\u0010 \u001A\u0004\u0018\u00010\u00198\u0000@@X\u0080\u000E¢\u0006\u0012\n\u0004\b!\u0010\u001C\u001A\u0004\b\"\u0010\u001E\"\u0004\b#\u0010$R(\u0010\'\u001A\u0004\u0018\u00010&2\b\u0010\'\u001A\u0004\u0018\u00010&8F@@X\u0086\u000E¢\u0006\f\u001A\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/kakao/adfit/ads/talk/TalkNativeAdLayout;", "", "Landroid/widget/FrameLayout;", "containerView", "", "containerViewClickable", "Lcom/kakao/adfit/ads/talk/TalkMediaAdView;", "mediaAdView", "<init>", "(Landroid/widget/FrameLayout;ZLcom/kakao/adfit/ads/talk/TalkMediaAdView;)V", "Lkotlin/L;", "closeExpandableAdView", "()V", "a", "Landroid/widget/FrameLayout;", "getContainerView", "()Landroid/widget/FrameLayout;", "b", "Z", "getContainerViewClickable", "()Z", "c", "Lcom/kakao/adfit/ads/talk/TalkMediaAdView;", "getMediaAdView", "()Lcom/kakao/adfit/ads/talk/TalkMediaAdView;", "", "<set-?>", "d", "Ljava/lang/String;", "getName$library_kakaoRelease", "()Ljava/lang/String;", "name", "value", "e", "getAdUnitId$library_kakaoRelease", "setAdUnitId$library_kakaoRelease", "(Ljava/lang/String;)V", "adUnitId", "Lcom/kakao/adfit/ads/talk/TalkNativeAdBinder;", "binder", "getBinder", "()Lcom/kakao/adfit/ads/talk/TalkNativeAdBinder;", "setBinder$library_kakaoRelease", "(Lcom/kakao/adfit/ads/talk/TalkNativeAdBinder;)V", "Builder", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class TalkNativeAdLayout {
    @r
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\r\u001A\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u000E\u0010\u0004\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002J\u000E\u0010\u0007\u001A\u00020\u00002\u0006\u0010\u0006\u001A\u00020\u0005J\u0006\u0010\t\u001A\u00020\bR\u0014\u0010\r\u001A\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000B\u0010\fR\u0016\u0010\u0010\u001A\u00020\u00028\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u000E\u0010\u000FR\u0018\u0010\u0013\u001A\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/kakao/adfit/ads/talk/TalkNativeAdLayout$Builder;", "", "", "clickable", "setContainerViewClickable", "Lcom/kakao/adfit/ads/talk/TalkMediaAdView;", "view", "setMediaAdView", "Lcom/kakao/adfit/ads/talk/TalkNativeAdLayout;", "build", "Landroid/widget/FrameLayout;", "a", "Landroid/widget/FrameLayout;", "containerView", "b", "Z", "containerViewClickable", "c", "Lcom/kakao/adfit/ads/talk/TalkMediaAdView;", "mediaAdView", "<init>", "(Landroid/widget/FrameLayout;)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Builder {
        private final FrameLayout a;
        private boolean b;
        private TalkMediaAdView c;

        public Builder(FrameLayout frameLayout0) {
            A.checkNotNullParameter(frameLayout0, "containerView");
            super();
            this.a = frameLayout0;
        }

        public final TalkNativeAdLayout build() {
            FrameLayout frameLayout0 = this.a;
            boolean z = this.b;
            TalkMediaAdView talkMediaAdView0 = this.c;
            if(talkMediaAdView0 == null) {
                throw new IllegalArgumentException("TalkMediaAdView is null");
            }
            return new TalkNativeAdLayout(frameLayout0, z, talkMediaAdView0);
        }

        public final Builder setContainerViewClickable(boolean z) {
            this.b = z;
            return this;
        }

        public final Builder setMediaAdView(TalkMediaAdView talkMediaAdView0) {
            A.checkNotNullParameter(talkMediaAdView0, "view");
            this.c = talkMediaAdView0;
            return this;
        }
    }

    private final FrameLayout a;
    private final boolean b;
    private final TalkMediaAdView c;
    private String d;
    private String e;

    public TalkNativeAdLayout(FrameLayout frameLayout0, boolean z, TalkMediaAdView talkMediaAdView0) {
        A.checkNotNullParameter(frameLayout0, "containerView");
        A.checkNotNullParameter(talkMediaAdView0, "mediaAdView");
        super();
        this.a = frameLayout0;
        this.b = z;
        this.c = talkMediaAdView0;
        this.d = "TalkNativeAdLayout@" + frameLayout0.hashCode();
    }

    public TalkNativeAdLayout(FrameLayout frameLayout0, boolean z, TalkMediaAdView talkMediaAdView0, int v, s s0) {
        if((v & 2) != 0) {
            z = false;
        }
        this(frameLayout0, z, talkMediaAdView0);
    }

    public final void closeExpandableAdView() {
        TalkNativeAdBinder talkNativeAdBinder0 = this.getBinder();
        if(talkNativeAdBinder0 != null) {
            talkNativeAdBinder0.closeExpandableAdView();
        }
    }

    public final String getAdUnitId$library_kakaoRelease() {
        return this.e;
    }

    public final TalkNativeAdBinder getBinder() {
        Object object0 = this.a.getTag(id.adfit_binder);
        return object0 instanceof TalkNativeAdBinder ? ((TalkNativeAdBinder)object0) : null;
    }

    public final FrameLayout getContainerView() {
        return this.a;
    }

    public final boolean getContainerViewClickable() {
        return this.b;
    }

    public final TalkMediaAdView getMediaAdView() {
        return this.c;
    }

    public final String getName$library_kakaoRelease() {
        return this.d;
    }

    public final void setAdUnitId$library_kakaoRelease(String s) {
        if(!A.areEqual(this.e, s)) {
            this.e = s;
            StringBuilder stringBuilder0 = new StringBuilder("TalkNativeAdLayout(\"");
            if(s == null) {
                s = "unknown";
            }
            stringBuilder0.append(s);
            stringBuilder0.append("\")@");
            stringBuilder0.append(this.a.hashCode());
            this.d = stringBuilder0.toString();
        }
    }

    public final void setBinder$library_kakaoRelease(TalkNativeAdBinder talkNativeAdBinder0) {
        this.a.setTag(id.adfit_binder, talkNativeAdBinder0);
    }
}

