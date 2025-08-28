package com.kakao.adfit.ads.media;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.adfit.ads.R.drawable;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.n.r;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@r
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0002deB\u00C3\u0001\u0012\u0006\u0010\r\u001A\u00020\t\u0012\b\b\u0002\u0010\u0013\u001A\u00020\u000E\u0012\n\b\u0002\u0010\u0019\u001A\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u001C\u001A\u00020\u000E\u0012\n\b\u0002\u0010\u001F\u001A\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\"\u001A\u00020\u000E\u0012\n\b\u0002\u0010(\u001A\u0004\u0018\u00010#\u0012\n\b\u0002\u0010.\u001A\u0004\u0018\u00010)\u0012\n\b\u0002\u0010H\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00101\u001A\u0004\u0018\u00010)\u0012\b\b\u0002\u00104\u001A\u00020\u000E\u0012\n\b\u0002\u0010K\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00107\u001A\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010:\u001A\u00020\u000E\u0012\n\b\u0002\u0010@\u001A\u0004\u0018\u00010;\u0012\b\b\u0002\u0010C\u001A\u00020\u000E\u0012\n\b\u0002\u0010N\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\bb\u0010cJ(\u0010\b\u001A\u0004\u0018\u00010\u00042\b\u0010\u0003\u001A\u0004\u0018\u00010\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0007\u001A\u00020\u0006H\u0002R\u0017\u0010\r\u001A\u00020\t8\u0006\u00A2\u0006\f\n\u0004\b\b\u0010\n\u001A\u0004\b\u000B\u0010\fR\u0017\u0010\u0013\u001A\u00020\u000E8\u0006\u00A2\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0019\u001A\u0004\u0018\u00010\u00148\u0006\u00A2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001C\u001A\u00020\u000E8\u0006\u00A2\u0006\f\n\u0004\b\u001A\u0010\u0010\u001A\u0004\b\u001B\u0010\u0012R\u0019\u0010\u001F\u001A\u0004\u0018\u00010\u00148\u0006\u00A2\u0006\f\n\u0004\b\u001D\u0010\u0016\u001A\u0004\b\u001E\u0010\u0018R\u0017\u0010\"\u001A\u00020\u000E8\u0006\u00A2\u0006\f\n\u0004\b \u0010\u0010\u001A\u0004\b!\u0010\u0012R\u0019\u0010(\u001A\u0004\u0018\u00010#8\u0006\u00A2\u0006\f\n\u0004\b$\u0010%\u001A\u0004\b&\u0010\'R\u0019\u0010.\u001A\u0004\u0018\u00010)8\u0006\u00A2\u0006\f\n\u0004\b*\u0010+\u001A\u0004\b,\u0010-R\u0019\u00101\u001A\u0004\u0018\u00010)8\u0006\u00A2\u0006\f\n\u0004\b/\u0010+\u001A\u0004\b0\u0010-R\u0017\u00104\u001A\u00020\u000E8\u0006\u00A2\u0006\f\n\u0004\b2\u0010\u0010\u001A\u0004\b3\u0010\u0012R\u0019\u00107\u001A\u0004\u0018\u00010\u00148\u0006\u00A2\u0006\f\n\u0004\b5\u0010\u0016\u001A\u0004\b6\u0010\u0018R\u0017\u0010:\u001A\u00020\u000E8\u0006\u00A2\u0006\f\n\u0004\b8\u0010\u0010\u001A\u0004\b9\u0010\u0012R\u0019\u0010@\u001A\u0004\u0018\u00010;8\u0006\u00A2\u0006\f\n\u0004\b<\u0010=\u001A\u0004\b>\u0010?R\u0017\u0010C\u001A\u00020\u000E8\u0006\u00A2\u0006\f\n\u0004\bA\u0010\u0010\u001A\u0004\bB\u0010\u0012R\u0019\u0010H\u001A\u0004\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\bD\u0010E\u001A\u0004\bF\u0010GR\u0019\u0010K\u001A\u0004\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\bI\u0010E\u001A\u0004\bJ\u0010GR\u0019\u0010N\u001A\u0004\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\bL\u0010E\u001A\u0004\bM\u0010GR$\u0010U\u001A\u00020O2\u0006\u0010P\u001A\u00020O8\u0000@BX\u0080\u000E\u00A2\u0006\f\n\u0004\bQ\u0010R\u001A\u0004\bS\u0010TR.\u0010[\u001A\u0004\u0018\u00010O2\b\u0010V\u001A\u0004\u0018\u00010O8\u0000@@X\u0080\u000E\u00A2\u0006\u0012\n\u0004\bW\u0010R\u001A\u0004\bX\u0010T\"\u0004\bY\u0010ZR(\u0010]\u001A\u0004\u0018\u00010\\2\b\u0010]\u001A\u0004\u0018\u00010\\8F@@X\u0086\u000E\u00A2\u0006\f\u001A\u0004\b^\u0010_\"\u0004\b`\u0010a\u00A8\u0006f"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdLayout;", "", "Landroid/view/View;", "targetView", "Lcom/kakao/adfit/ads/media/NativeAdLayout$ImageResIds;", "resIds", "", "defaultResId", "a", "Landroid/view/ViewGroup;", "Landroid/view/ViewGroup;", "getContainerView", "()Landroid/view/ViewGroup;", "containerView", "", "b", "Z", "getContainerViewClickable", "()Z", "containerViewClickable", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "titleView", "d", "getTitleViewClickable", "titleViewClickable", "e", "getBodyView", "bodyView", "f", "getBodyViewClickable", "bodyViewClickable", "Landroid/widget/Button;", "g", "Landroid/widget/Button;", "getCallToActionButton", "()Landroid/widget/Button;", "callToActionButton", "Landroid/widget/ImageView;", "h", "Landroid/widget/ImageView;", "getAdInfoIconView", "()Landroid/widget/ImageView;", "adInfoIconView", "i", "getProfileIconView", "profileIconView", "j", "getProfileIconViewClickable", "profileIconViewClickable", "k", "getProfileNameView", "profileNameView", "l", "getProfileNameViewClickable", "profileNameViewClickable", "Lcom/kakao/adfit/ads/media/MediaAdView;", "m", "Lcom/kakao/adfit/ads/media/MediaAdView;", "getMediaAdView", "()Lcom/kakao/adfit/ads/media/MediaAdView;", "mediaAdView", "n", "getMediaAdViewClickable", "mediaAdViewClickable", "o", "Lcom/kakao/adfit/ads/media/NativeAdLayout$ImageResIds;", "getAdInfoIconResIds", "()Lcom/kakao/adfit/ads/media/NativeAdLayout$ImageResIds;", "adInfoIconResIds", "p", "getProfileIconResIds", "profileIconResIds", "q", "getMediaAdImageResIds", "mediaAdImageResIds", "", "<set-?>", "r", "Ljava/lang/String;", "getName$library_kakaoRelease", "()Ljava/lang/String;", "name", "value", "s", "getAdUnitId$library_kakaoRelease", "setAdUnitId$library_kakaoRelease", "(Ljava/lang/String;)V", "adUnitId", "Lcom/kakao/adfit/ads/media/NativeAdBinder;", "binder", "getBinder", "()Lcom/kakao/adfit/ads/media/NativeAdBinder;", "setBinder$library_kakaoRelease", "(Lcom/kakao/adfit/ads/media/NativeAdBinder;)V", "<init>", "(Landroid/view/ViewGroup;ZLandroid/widget/TextView;ZLandroid/widget/TextView;ZLandroid/widget/Button;Landroid/widget/ImageView;Lcom/kakao/adfit/ads/media/NativeAdLayout$ImageResIds;Landroid/widget/ImageView;ZLcom/kakao/adfit/ads/media/NativeAdLayout$ImageResIds;Landroid/widget/TextView;ZLcom/kakao/adfit/ads/media/MediaAdView;ZLcom/kakao/adfit/ads/media/NativeAdLayout$ImageResIds;)V", "Builder", "ImageResIds", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class NativeAdLayout {
    @r
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u001E\u001A\u00020\u001B\u00A2\u0006\u0004\bE\u0010FJ\u000E\u0010\u0004\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002J\u000E\u0010\u0007\u001A\u00020\u00002\u0006\u0010\u0006\u001A\u00020\u0005J\u000E\u0010\b\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002J\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010\u0006\u001A\u00020\u0005J\u000E\u0010\n\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002J\u000E\u0010\r\u001A\u00020\u00002\u0006\u0010\f\u001A\u00020\u000BJ\u001C\u0010\u0011\u001A\u00020\u00002\b\u0010\u0006\u001A\u0004\u0018\u00010\u000E2\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u000FJ\u001A\u0010\u0012\u001A\u00020\u00002\u0006\u0010\u0006\u001A\u00020\u000E2\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u000FJ\u000E\u0010\u0013\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002J\u000E\u0010\u0014\u001A\u00020\u00002\u0006\u0010\u0006\u001A\u00020\u0005J\u000E\u0010\u0015\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002J\u001C\u0010\u0017\u001A\u00020\u00002\b\u0010\u0006\u001A\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u000FJ\u000E\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002J\u0006\u0010\u001A\u001A\u00020\u0019R\u0014\u0010\u001E\u001A\u00020\u001B8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u001C\u0010\u001DR\u0016\u0010!\u001A\u00020\u00028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001F\u0010 R\u0018\u0010$\u001A\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001A\u00020\u00028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b%\u0010 R\u0018\u0010(\u001A\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\'\u0010#R\u0016\u0010*\u001A\u00020\u00028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b)\u0010 R\u0018\u0010-\u001A\u0004\u0018\u00010\u000B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b4\u0010/R\u0016\u00107\u001A\u00020\u00028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b6\u0010 R\u0018\u00109\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b8\u00102R\u0018\u0010;\u001A\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b:\u0010#R\u0016\u0010=\u001A\u00020\u00028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b<\u0010 R\u0018\u0010@\u001A\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001A\u00020\u00028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bA\u0010 R\u0018\u0010D\u001A\u0004\u0018\u00010\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bC\u00102\u00A8\u0006G"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdLayout$Builder;", "", "", "clickable", "setContainerViewClickable", "Landroid/widget/TextView;", "view", "setTitleView", "setTitleViewClickable", "setBodyView", "setBodyViewClickable", "Landroid/widget/Button;", "button", "setCallToActionButton", "Landroid/widget/ImageView;", "Lcom/kakao/adfit/ads/media/NativeAdLayout$ImageResIds;", "resIds", "setAdInfoIconView", "setProfileIconView", "setProfileIconViewClickable", "setProfileNameView", "setProfileNameViewClickable", "Lcom/kakao/adfit/ads/media/MediaAdView;", "setMediaAdView", "setMediaAdViewClickable", "Lcom/kakao/adfit/ads/media/NativeAdLayout;", "build", "Landroid/view/ViewGroup;", "a", "Landroid/view/ViewGroup;", "containerView", "b", "Z", "containerViewClickable", "c", "Landroid/widget/TextView;", "titleView", "d", "titleViewClickable", "e", "bodyView", "f", "bodyViewClickable", "g", "Landroid/widget/Button;", "callToActionButton", "h", "Landroid/widget/ImageView;", "adInfoIconView", "i", "Lcom/kakao/adfit/ads/media/NativeAdLayout$ImageResIds;", "adInfoIconResIds", "j", "profileIconView", "k", "profileIconViewClickable", "l", "profileIconResIds", "m", "profileNameView", "n", "profileNameViewClickable", "o", "Lcom/kakao/adfit/ads/media/MediaAdView;", "mediaAdView", "p", "mediaAdViewClickable", "q", "mediaAdImageResIds", "<init>", "(Landroid/view/ViewGroup;)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Builder {
        private final ViewGroup a;
        private boolean b;
        private TextView c;
        private boolean d;
        private TextView e;
        private boolean f;
        private Button g;
        private ImageView h;
        private ImageResIds i;
        private ImageView j;
        private boolean k;
        private ImageResIds l;
        private TextView m;
        private boolean n;
        private MediaAdView o;
        private boolean p;
        private ImageResIds q;

        public Builder(ViewGroup viewGroup0) {
            A.checkNotNullParameter(viewGroup0, "containerView");
            super();
            this.a = viewGroup0;
            this.d = true;
            this.f = true;
            this.k = true;
            this.n = true;
            this.p = true;
        }

        public final NativeAdLayout build() {
            return new NativeAdLayout(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        }

        public final Builder setAdInfoIconView(ImageView imageView0, ImageResIds nativeAdLayout$ImageResIds0) {
            this.h = imageView0;
            this.i = nativeAdLayout$ImageResIds0;
            return this;
        }

        public static Builder setAdInfoIconView$default(Builder nativeAdLayout$Builder0, ImageView imageView0, ImageResIds nativeAdLayout$ImageResIds0, int v, Object object0) {
            if((v & 2) != 0) {
                nativeAdLayout$ImageResIds0 = null;
            }
            return nativeAdLayout$Builder0.setAdInfoIconView(imageView0, nativeAdLayout$ImageResIds0);
        }

        public final Builder setBodyView(TextView textView0) {
            A.checkNotNullParameter(textView0, "view");
            this.e = textView0;
            return this;
        }

        public final Builder setBodyViewClickable(boolean z) {
            this.f = z;
            return this;
        }

        public final Builder setCallToActionButton(Button button0) {
            A.checkNotNullParameter(button0, "button");
            this.g = button0;
            return this;
        }

        public final Builder setContainerViewClickable(boolean z) {
            this.b = z;
            return this;
        }

        public final Builder setMediaAdView(MediaAdView mediaAdView0, ImageResIds nativeAdLayout$ImageResIds0) {
            this.o = mediaAdView0;
            this.q = nativeAdLayout$ImageResIds0;
            return this;
        }

        public static Builder setMediaAdView$default(Builder nativeAdLayout$Builder0, MediaAdView mediaAdView0, ImageResIds nativeAdLayout$ImageResIds0, int v, Object object0) {
            if((v & 2) != 0) {
                nativeAdLayout$ImageResIds0 = null;
            }
            return nativeAdLayout$Builder0.setMediaAdView(mediaAdView0, nativeAdLayout$ImageResIds0);
        }

        public final Builder setMediaAdViewClickable(boolean z) {
            this.p = z;
            return this;
        }

        public final Builder setProfileIconView(ImageView imageView0, ImageResIds nativeAdLayout$ImageResIds0) {
            A.checkNotNullParameter(imageView0, "view");
            this.j = imageView0;
            this.l = nativeAdLayout$ImageResIds0;
            return this;
        }

        public static Builder setProfileIconView$default(Builder nativeAdLayout$Builder0, ImageView imageView0, ImageResIds nativeAdLayout$ImageResIds0, int v, Object object0) {
            if((v & 2) != 0) {
                nativeAdLayout$ImageResIds0 = null;
            }
            return nativeAdLayout$Builder0.setProfileIconView(imageView0, nativeAdLayout$ImageResIds0);
        }

        public final Builder setProfileIconViewClickable(boolean z) {
            this.k = z;
            return this;
        }

        public final Builder setProfileNameView(TextView textView0) {
            A.checkNotNullParameter(textView0, "view");
            this.m = textView0;
            return this;
        }

        public final Builder setProfileNameViewClickable(boolean z) {
            this.n = z;
            return this;
        }

        public final Builder setTitleView(TextView textView0) {
            A.checkNotNullParameter(textView0, "view");
            this.c = textView0;
            return this;
        }

        public final Builder setTitleViewClickable(boolean z) {
            this.d = z;
            return this;
        }
    }

    @r
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000B\b\u0007\u0018\u00002\u00020\u0001B\u001B\u0012\b\b\u0001\u0010\u0007\u001A\u00020\u0002\u0012\b\b\u0003\u0010\n\u001A\u00020\u0002¢\u0006\u0004\b\u000B\u0010\fR\u0017\u0010\u0007\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001A\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001A\u0004\b\t\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdLayout$ImageResIds;", "", "", "a", "I", "getDefaultResId", "()I", "defaultResId", "b", "getErrorResId", "errorResId", "<init>", "(II)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ImageResIds {
        private final int a;
        private final int b;

        public ImageResIds(int v, int v1) {
            super();
            this.a = v;
            this.b = v1;
        }

        public ImageResIds(int v, int v1, int v2, s s0) {
            if((v2 & 2) != 0) {
                v1 = 0;
            }
            this(v, v1);
        }

        public final int getDefaultResId() {
            return this.a;
        }

        public final int getErrorResId() {
            return this.b;
        }
    }

    private final ViewGroup a;
    private final boolean b;
    private final TextView c;
    private final boolean d;
    private final TextView e;
    private final boolean f;
    private final Button g;
    private final ImageView h;
    private final ImageView i;
    private final boolean j;
    private final TextView k;
    private final boolean l;
    private final MediaAdView m;
    private final boolean n;
    private final ImageResIds o;
    private final ImageResIds p;
    private final ImageResIds q;
    private String r;
    private String s;

    public NativeAdLayout(ViewGroup viewGroup0, boolean z, TextView textView0, boolean z1, TextView textView1, boolean z2, Button button0, ImageView imageView0, ImageResIds nativeAdLayout$ImageResIds0, ImageView imageView1, boolean z3, ImageResIds nativeAdLayout$ImageResIds1, TextView textView2, boolean z4, MediaAdView mediaAdView0, boolean z5, ImageResIds nativeAdLayout$ImageResIds2) {
        A.checkNotNullParameter(viewGroup0, "containerView");
        super();
        this.a = viewGroup0;
        this.b = z;
        this.c = textView0;
        this.d = z1;
        this.e = textView1;
        this.f = z2;
        this.g = button0;
        this.h = imageView0;
        this.i = imageView1;
        this.j = z3;
        this.k = textView2;
        this.l = z4;
        this.m = mediaAdView0;
        this.n = z5;
        this.o = this.a(imageView0, nativeAdLayout$ImageResIds0, drawable.adfit_icon_ad_info);
        this.p = this.a(imageView1, nativeAdLayout$ImageResIds1, drawable.adfit_inapp_error_icon_reload);
        this.q = this.a((mediaAdView0 == null ? null : mediaAdView0.getMainImageView()), nativeAdLayout$ImageResIds2, drawable.adfit_error_bg);
        this.r = "NativeAdLayout@" + viewGroup0.hashCode();
        if((textView0 == null || !z1) && (textView1 == null || !z2) && button0 == null && (imageView1 == null || !z3) && (textView2 == null || !z4) && (mediaAdView0 == null || !z5)) {
            throw new IllegalArgumentException("NativeAdLayout is empty");
        }
    }

    public NativeAdLayout(ViewGroup viewGroup0, boolean z, TextView textView0, boolean z1, TextView textView1, boolean z2, Button button0, ImageView imageView0, ImageResIds nativeAdLayout$ImageResIds0, ImageView imageView1, boolean z3, ImageResIds nativeAdLayout$ImageResIds1, TextView textView2, boolean z4, MediaAdView mediaAdView0, boolean z5, ImageResIds nativeAdLayout$ImageResIds2, int v, s s0) {
        this(viewGroup0, ((v & 2) == 0 ? z : false), ((v & 4) == 0 ? textView0 : null), ((v & 8) == 0 ? z1 : true), ((v & 16) == 0 ? textView1 : null), ((v & 0x20) == 0 ? z2 : true), ((v & 0x40) == 0 ? button0 : null), ((v & 0x80) == 0 ? imageView0 : null), ((v & 0x100) == 0 ? nativeAdLayout$ImageResIds0 : null), ((v & 0x200) == 0 ? imageView1 : null), ((v & 0x400) == 0 ? z3 : true), ((v & 0x800) == 0 ? nativeAdLayout$ImageResIds1 : null), ((v & 0x1000) == 0 ? textView2 : null), ((v & 0x2000) == 0 ? z4 : true), ((v & 0x4000) == 0 ? mediaAdView0 : null), ((v & 0x8000) == 0 ? z5 : true), ((v & 0x10000) == 0 ? nativeAdLayout$ImageResIds2 : null));
    }

    private final ImageResIds a(View view0, ImageResIds nativeAdLayout$ImageResIds0, int v) {
        if(view0 == null) {
            return null;
        }
        return nativeAdLayout$ImageResIds0 == null ? new ImageResIds(v, 0, 2, null) : nativeAdLayout$ImageResIds0;
    }

    public final ImageResIds getAdInfoIconResIds() {
        return this.o;
    }

    public final ImageView getAdInfoIconView() {
        return this.h;
    }

    public final String getAdUnitId$library_kakaoRelease() {
        return this.s;
    }

    public final NativeAdBinder getBinder() {
        Object object0 = this.a.getTag(id.adfit_binder);
        return object0 instanceof NativeAdBinder ? ((NativeAdBinder)object0) : null;
    }

    public final TextView getBodyView() {
        return this.e;
    }

    public final boolean getBodyViewClickable() {
        return this.f;
    }

    public final Button getCallToActionButton() {
        return this.g;
    }

    public final ViewGroup getContainerView() {
        return this.a;
    }

    public final boolean getContainerViewClickable() {
        return this.b;
    }

    public final ImageResIds getMediaAdImageResIds() {
        return this.q;
    }

    public final MediaAdView getMediaAdView() {
        return this.m;
    }

    public final boolean getMediaAdViewClickable() {
        return this.n;
    }

    public final String getName$library_kakaoRelease() {
        return this.r;
    }

    public final ImageResIds getProfileIconResIds() {
        return this.p;
    }

    public final ImageView getProfileIconView() {
        return this.i;
    }

    public final boolean getProfileIconViewClickable() {
        return this.j;
    }

    public final TextView getProfileNameView() {
        return this.k;
    }

    public final boolean getProfileNameViewClickable() {
        return this.l;
    }

    public final TextView getTitleView() {
        return this.c;
    }

    public final boolean getTitleViewClickable() {
        return this.d;
    }

    public final void setAdUnitId$library_kakaoRelease(String s) {
        if(!A.areEqual(this.s, s)) {
            this.s = s;
            StringBuilder stringBuilder0 = new StringBuilder("NativeAdLayout(\"");
            if(s == null) {
                s = "unknown";
            }
            stringBuilder0.append(s);
            stringBuilder0.append("\")@");
            stringBuilder0.append(this.a.hashCode());
            this.r = stringBuilder0.toString();
        }
    }

    public final void setBinder$library_kakaoRelease(NativeAdBinder nativeAdBinder0) {
        this.a.setTag(id.adfit_binder, nativeAdBinder0);
    }
}

