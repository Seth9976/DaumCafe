package com.kakao.adfit.ads.media;

import android.content.Context;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import com.kakao.adfit.ads.OnPrivateAdEventListener;
import com.kakao.adfit.d.s0;
import com.kakao.adfit.d.v0.e;
import com.kakao.adfit.d.v0;
import com.kakao.adfit.d.x0;
import com.kakao.adfit.n.f;
import com.kakao.adfit.n.r;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@r
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001aB!\b\u0000\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0015\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\u000F\u00A2\u0006\u0004\b\r\u0010\u0010J\r\u0010\u0011\u001A\u00020\f\u00A2\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001A\u00020\f\u00A2\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0018\u001A\u00020\f2\u0006\u0010\u0015\u001A\u00020\u0014H\u0000\u00A2\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0019\u0010\u001AR\u001A\u0010 \u001A\u00020\u001B8\u0000X\u0080\u0004\u00A2\u0006\f\n\u0004\b\u001C\u0010\u001D\u001A\u0004\b\u001E\u0010\u001FR\u0017\u0010&\u001A\u00020!8\u0006\u00A2\u0006\f\n\u0004\b\"\u0010#\u001A\u0004\b$\u0010%R\u0019\u0010,\u001A\u0004\u0018\u00010\'8\u0006\u00A2\u0006\f\n\u0004\b(\u0010)\u001A\u0004\b*\u0010+R\u0017\u0010/\u001A\u00020\u001B8\u0006\u00A2\u0006\f\n\u0004\b-\u0010\u001D\u001A\u0004\b.\u0010\u001FR\u0019\u00102\u001A\u0004\u0018\u00010\u001B8\u0006\u00A2\u0006\f\n\u0004\b0\u0010\u001D\u001A\u0004\b1\u0010\u001FR\u0019\u00105\u001A\u0004\u0018\u00010\u001B8\u0006\u00A2\u0006\f\n\u0004\b3\u0010\u001D\u001A\u0004\b4\u0010\u001FR\u0019\u00108\u001A\u0004\u0018\u00010\u001B8\u0006\u00A2\u0006\f\n\u0004\b6\u0010\u001D\u001A\u0004\b7\u0010\u001FR\u0019\u0010;\u001A\u0004\u0018\u00010\u001B8\u0006\u00A2\u0006\f\n\u0004\b9\u0010\u001D\u001A\u0004\b:\u0010\u001FR$\u0010C\u001A\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b=\u0010>\u001A\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010K\u001A\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bE\u0010F\u001A\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010O\u001A\u00020L8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bM\u0010NR\"\u0010\u0005\u001A\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u00040\u00040P8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010W\u001A\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bU\u0010VR\u0011\u0010Y\u001A\u00020X8F\u00A2\u0006\u0006\u001A\u0004\bY\u0010ZR\u0013\u0010\u000B\u001A\u0004\u0018\u00010\n8F\u00A2\u0006\u0006\u001A\u0004\b[\u0010\\R\u0014\u0010^\u001A\u00020X8@X\u0080\u0004\u00A2\u0006\u0006\u001A\u0004\b]\u0010ZR\u0014\u0010`\u001A\u00020X8@X\u0080\u0004\u00A2\u0006\u0006\u001A\u0004\b_\u0010Z\u00A8\u0006b"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdBinder;", "", "Landroid/content/Context;", "context", "Landroidx/lifecycle/y;", "lifecycle", "Lcom/kakao/adfit/d/x0;", "nativeAd", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/y;Lcom/kakao/adfit/d/x0;)V", "Lcom/kakao/adfit/ads/media/NativeAdLayout;", "layout", "Lkotlin/L;", "bind", "(Lcom/kakao/adfit/ads/media/NativeAdLayout;)V", "Lcom/kakao/adfit/ads/media/NativeAdTemplateLayout;", "(Lcom/kakao/adfit/ads/media/NativeAdTemplateLayout;)V", "unbind", "()V", "block", "Lcom/kakao/adfit/d/v0$e;", "callback", "prepareImage$library_kakaoRelease", "(Lcom/kakao/adfit/d/v0$e;)V", "prepareImage", "a", "Lcom/kakao/adfit/d/x0;", "", "b", "Ljava/lang/String;", "getName$library_kakaoRelease", "()Ljava/lang/String;", "name", "", "c", "I", "getMediaType", "()I", "mediaType", "Lcom/kakao/adfit/ads/media/NativeAdVideoPlayPolicy;", "d", "Lcom/kakao/adfit/ads/media/NativeAdVideoPlayPolicy;", "getVideoPlayPolicy", "()Lcom/kakao/adfit/ads/media/NativeAdVideoPlayPolicy;", "videoPlayPolicy", "e", "getDspId", "dspId", "f", "getReviewId", "reviewId", "g", "getDisplayUrl", "displayUrl", "h", "getKeywords", "keywords", "i", "getFeedbackUrl", "feedbackUrl", "Lcom/kakao/adfit/ads/OnPrivateAdEventListener;", "j", "Lcom/kakao/adfit/ads/OnPrivateAdEventListener;", "getPrivateAdEventListener", "()Lcom/kakao/adfit/ads/OnPrivateAdEventListener;", "setPrivateAdEventListener", "(Lcom/kakao/adfit/ads/OnPrivateAdEventListener;)V", "privateAdEventListener", "Lcom/kakao/adfit/ads/media/NativeAdBinder$AdClickListener;", "k", "Lcom/kakao/adfit/ads/media/NativeAdBinder$AdClickListener;", "getAdClickListener", "()Lcom/kakao/adfit/ads/media/NativeAdBinder$AdClickListener;", "setAdClickListener", "(Lcom/kakao/adfit/ads/media/NativeAdBinder$AdClickListener;)V", "adClickListener", "Lcom/kakao/adfit/d/v0;", "l", "Lcom/kakao/adfit/d/v0;", "imageLoader", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "m", "Ljava/lang/ref/WeakReference;", "Lcom/kakao/adfit/d/s0;", "n", "Lcom/kakao/adfit/d/s0;", "binding", "", "isBound", "()Z", "getLayout", "()Lcom/kakao/adfit/ads/media/NativeAdLayout;", "isImagePrepared$library_kakaoRelease", "isImagePrepared", "isMediaImagePrepared$library_kakaoRelease", "isMediaImagePrepared", "AdClickListener", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class NativeAdBinder {
    @r
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdBinder$AdClickListener;", "", "Lcom/kakao/adfit/ads/media/NativeAdBinder;", "binder", "Lkotlin/L;", "onAdClicked", "(Lcom/kakao/adfit/ads/media/NativeAdBinder;)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public interface AdClickListener {
        void onAdClicked(NativeAdBinder arg1);
    }

    private final x0 a;
    private final String b;
    private final int c;
    private final NativeAdVideoPlayPolicy d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private OnPrivateAdEventListener j;
    private AdClickListener k;
    private final v0 l;
    private final WeakReference m;
    private s0 n;

    public NativeAdBinder(Context context0, y y0, x0 x00) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(x00, "nativeAd");
        super();
        this.a = x00;
        String s = x00.o() + '@' + this.hashCode();
        this.b = s;
        int v = x00.n();
        this.c = v;
        this.d = v == 2 ? new NativeAdVideoPlayPolicy() : null;
        this.e = x00.h();
        this.f = x00.r();
        this.g = x00.g();
        this.h = x00.k();
        this.i = x00.j();
        this.l = new v0(context0, x00);
        this.m = new WeakReference(y0);
        f.a((s + " is created."));
    }

    public final void bind(NativeAdLayout nativeAdLayout0) {
        A.checkNotNullParameter(nativeAdLayout0, "layout");
        if(this.isBound() && A.areEqual(this.getLayout(), nativeAdLayout0) && A.areEqual(nativeAdLayout0.getBinder(), this)) {
            f.d((this.b + " is already bound. [layout = " + nativeAdLayout0.getName$library_kakaoRelease() + ']'));
            return;
        }
        this.unbind();
        NativeAdBinder nativeAdBinder0 = nativeAdLayout0.getBinder();
        if(nativeAdBinder0 != null) {
            nativeAdBinder0.unbind();
        }
        Object object0 = this.m.get();
        if(((y)object0) != null && ((y)object0).getCurrentState() != Lifecycle.State.DESTROYED) {
            nativeAdLayout0.setBinder$library_kakaoRelease(this);
            nativeAdLayout0.setAdUnitId$library_kakaoRelease(this.a.c());
            this.n = new s0(this, nativeAdLayout0, ((y)object0), this.a, this.l);
            f.a((this.b + " is bound. [layout = " + nativeAdLayout0.getName$library_kakaoRelease() + ']'));
            return;
        }
        f.b((this.b + " lifecycle owner is destroyed."));
    }

    public final void bind(NativeAdTemplateLayout nativeAdTemplateLayout0) {
        A.checkNotNullParameter(nativeAdTemplateLayout0, "layout");
        this.bind(nativeAdTemplateLayout0.getNativeAdLayout());
    }

    public final void block() {
        this.a.i().d().c();
        f.a((this.b + " is blocked."));
    }

    public final AdClickListener getAdClickListener() {
        return this.k;
    }

    public final String getDisplayUrl() {
        return this.g;
    }

    public final String getDspId() {
        return this.e;
    }

    public final String getFeedbackUrl() {
        return this.i;
    }

    public final String getKeywords() {
        return this.h;
    }

    public final NativeAdLayout getLayout() {
        return this.n == null ? null : this.n.b();
    }

    public final int getMediaType() {
        return this.c;
    }

    public final String getName$library_kakaoRelease() {
        return this.b;
    }

    public final OnPrivateAdEventListener getPrivateAdEventListener() {
        return this.j;
    }

    public final String getReviewId() {
        return this.f;
    }

    public final NativeAdVideoPlayPolicy getVideoPlayPolicy() {
        return this.d;
    }

    public final boolean isBound() {
        return this.n != null;
    }

    public final boolean isImagePrepared$library_kakaoRelease() {
        return this.l.b();
    }

    public final boolean isMediaImagePrepared$library_kakaoRelease() {
        return this.l.a();
    }

    public final void prepareImage$library_kakaoRelease(e v0$e0) {
        A.checkNotNullParameter(v0$e0, "callback");
        this.l.a(v0$e0);
    }

    public final void setAdClickListener(AdClickListener nativeAdBinder$AdClickListener0) {
        this.k = nativeAdBinder$AdClickListener0;
    }

    public final void setPrivateAdEventListener(OnPrivateAdEventListener onPrivateAdEventListener0) {
        this.j = onPrivateAdEventListener0;
    }

    public final void unbind() {
        s0 s00 = this.n;
        if(s00 == null) {
            return;
        }
        this.n = null;
        s00.b().setBinder$library_kakaoRelease(null);
        s00.c();
        f.a((this.b + " is unbound. [layout = " + s00.b().getName$library_kakaoRelease() + ']'));
    }
}

