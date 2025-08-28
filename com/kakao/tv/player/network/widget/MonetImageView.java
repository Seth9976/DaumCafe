package com.kakao.tv.player.network.widget;

import U7.l;
import U7.p;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import android.widget.ImageView.ScaleType;
import androidx.appcompat.widget.AppCompatImageView;
import com.kakao.tv.player.R.drawable;
import com.kakao.tv.player.R.styleable;
import com.kakao.tv.player.network.common.KTVCoroutineScope;
import com.kakao.tv.player.network.request.base.Response;
import com.kakao.tv.player.network.request.http.HttpRequest.Builder;
import com.kakao.tv.player.network.request.image.ImageMemoryCache;
import com.kakao.tv.player.utils.BitmapUtils;
import com.kakao.tv.player.utils.animation.AnimationUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001D\b\u0016\u0018\u0000 ?2\u00020\u0001:\u0003?@AB\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b\r\u0010\u000EJ7\u0010\u0015\u001A\u00020\f2\u0006\u0010\u0010\u001A\u00020\u000F2\b\b\u0002\u0010\u0011\u001A\u00020\n2\u0014\u0010\u0014\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\f0\u0012H\u0007\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0017\u001A\u00020\fH\u0014\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001B\u001A\u00020\f2\u0006\u0010\u001A\u001A\u00020\u0019\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u001F\u0010\u001F\u001A\u00020\f2\u0006\u0010\u001D\u001A\u00020\u00062\u0006\u0010\u001E\u001A\u00020\u0006H\u0014\u00A2\u0006\u0004\b\u001F\u0010 J\u0017\u0010#\u001A\u00020\f2\b\u0010\"\u001A\u0004\u0018\u00010!\u00A2\u0006\u0004\b#\u0010$J7\u0010&\u001A\u00020%2\u0006\u0010\u0010\u001A\u00020\u000F2\b\b\u0002\u0010\u0011\u001A\u00020\n2\u0014\u0010\u0014\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\f0\u0012H\u0002\u00A2\u0006\u0004\b&\u0010\'R\u0016\u0010(\u001A\u00020\u00198\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b(\u0010)R\"\u0010*\u001A\u00020\u00198\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\b*\u0010)\u001A\u0004\b+\u0010,\"\u0004\b-\u0010\u001CR\u0018\u0010.\u001A\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b.\u0010/R\"\u00100\u001A\u00020\u00068G@\u0006X\u0087\u000E\u00A2\u0006\u0012\n\u0004\b0\u00101\u001A\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00106\u001A\u00020\u00068G@\u0006X\u0087\u000E\u00A2\u0006\u0012\n\u0004\b6\u00101\u001A\u0004\b7\u00103\"\u0004\b8\u00105R*\u0010:\u001A\u00020\u00062\u0006\u00109\u001A\u00020\u00068F@BX\u0086\u000E\u00A2\u0006\u0012\n\u0004\b:\u00101\u0012\u0004\b<\u0010\u0018\u001A\u0004\b;\u00103R\u0016\u0010\u000B\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u000B\u0010=R\u0018\u0010\"\u001A\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\"\u0010>\u00A8\u0006B"}, d2 = {"Lcom/kakao/tv/player/network/widget/MonetImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "resizeable", "Lkotlin/L;", "setResizeable", "(Z)V", "", "url", "withAnimation", "Lkotlin/Function1;", "", "onFail", "load", "(Ljava/lang/String;ZLU7/l;)V", "onDetachedFromWindow", "()V", "", "widthHeightRatio", "setAspectRatio", "(F)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Lcom/kakao/tv/player/network/widget/MonetImageView$OnMonetImageViewListener;", "monetImageViewListener", "setOnMonetImageViewListener", "(Lcom/kakao/tv/player/network/widget/MonetImageView$OnMonetImageViewListener;)V", "Lkotlinx/coroutines/N0;", "loadBitmap", "(Ljava/lang/String;ZLU7/l;)Lkotlinx/coroutines/N0;", "videoAspectRatio", "F", "roundedRadius", "getRoundedRadius", "()F", "setRoundedRadius", "imageJob", "Lkotlinx/coroutines/N0;", "defaultImage", "I", "getDefaultImage", "()I", "setDefaultImage", "(I)V", "failedImageResource", "getFailedImageResource", "setFailedImageResource", "<set-?>", "imageTransMode", "getImageTransMode", "getImageTransMode$annotations", "Z", "Lcom/kakao/tv/player/network/widget/MonetImageView$OnMonetImageViewListener;", "Companion", "MonetImageTrans", "OnMonetImageViewListener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public class MonetImageView extends AppCompatImageView {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u000E\u001A\u00020\n2\u0006\u0010\u000F\u001A\u00020\u00102\u0006\u0010\u0011\u001A\u00020\n2\u0006\u0010\u0012\u001A\u00020\nH\u0002R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006R\u000E\u0010\u0007\u001A\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/kakao/tv/player/network/widget/MonetImageView$Companion;", "", "()V", "DEFAULT_SCALE_TYPE", "Landroid/widget/ImageView$ScaleType;", "getDEFAULT_SCALE_TYPE", "()Landroid/widget/ImageView$ScaleType;", "MAX_ASPECT_RATIO_DEFORMATION_FRACTION", "", "TRANSFORM_CIRCLE", "", "TRANSFORM_NONE", "TRANSFORM_ROUNDED", "TRANSFORM_SQUIRCLE", "calculateInSampleSize", "options", "Landroid/graphics/BitmapFactory$Options;", "reqWidth", "reqHeight", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public static final int access$calculateInSampleSize(Companion monetImageView$Companion0, BitmapFactory.Options bitmapFactory$Options0, int v, int v1) {
            return monetImageView$Companion0.calculateInSampleSize(bitmapFactory$Options0, v, v1);
        }

        private final int calculateInSampleSize(BitmapFactory.Options bitmapFactory$Options0, int v, int v1) {
            int v2 = bitmapFactory$Options0.outHeight;
            int v3 = bitmapFactory$Options0.outWidth;
            int v4 = 1;
            if(v2 > v1 || v3 > v) {
                while((v2 >> 1) / v4 > v1 && (v3 >> 1) / v4 > v) {
                    v4 *= 2;
                }
            }
            return v4;
        }

        public final ImageView.ScaleType getDEFAULT_SCALE_TYPE() {
            return MonetImageView.DEFAULT_SCALE_TYPE;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001B\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/kakao/tv/player/network/widget/MonetImageView$MonetImageTrans;", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public @interface MonetImageTrans {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001A\u00020\u0003X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/player/network/widget/MonetImageView$OnMonetImageViewListener;", "", "isPlaying", "", "()Z", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface OnMonetImageViewListener {
        boolean isPlaying();
    }

    public static final Companion Companion = null;
    private static final ImageView.ScaleType DEFAULT_SCALE_TYPE = null;
    private static final float MAX_ASPECT_RATIO_DEFORMATION_FRACTION = 0.01f;
    public static final int TRANSFORM_CIRCLE = 1;
    public static final int TRANSFORM_NONE = 0;
    public static final int TRANSFORM_ROUNDED = 2;
    public static final int TRANSFORM_SQUIRCLE = 3;
    private HashMap _$_findViewCache;
    private int defaultImage;
    private int failedImageResource;
    private N0 imageJob;
    private int imageTransMode;
    private OnMonetImageViewListener monetImageViewListener;
    private boolean resizeable;
    private float roundedRadius;
    private float videoAspectRatio;

    static {
        MonetImageView.Companion = new Companion(null);
        MonetImageView.DEFAULT_SCALE_TYPE = ImageView.ScaleType.CENTER_INSIDE;
    }

    public MonetImageView(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public MonetImageView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public MonetImageView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.roundedRadius = 5.0f;
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.MonetImageView);
            A.checkNotNullExpressionValue(typedArray0, "context.obtainStyledAttr…styleable.MonetImageView)");
            this.defaultImage = typedArray0.getResourceId(styleable.MonetImageView_default_image, 0);
            this.failedImageResource = typedArray0.getResourceId(styleable.MonetImageView_failed_image, 0);
            this.imageTransMode = typedArray0.getInt(styleable.MonetImageView_transform_type, 0);
            this.roundedRadius = (float)typedArray0.getDimensionPixelSize(styleable.MonetImageView_rounded_radius, 0);
            typedArray0.recycle();
        }
        this.setResizeable(true);
        this.setScaleType(MonetImageView.DEFAULT_SCALE_TYPE);
        this.setAdjustViewBounds(true);
    }

    public MonetImageView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    public View _$_findCachedViewById(int v) {
        if(this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view0 = (View)this._$_findViewCache.get(v);
        if(view0 == null) {
            view0 = this.findViewById(v);
            this._$_findViewCache.put(v, view0);
        }
        return view0;
    }

    public static final int access$getImageTransMode$p(MonetImageView monetImageView0) {
        return monetImageView0.imageTransMode;
    }

    public static final void access$setImageTransMode$p(MonetImageView monetImageView0, int v) {
        monetImageView0.imageTransMode = v;
    }

    public static final void access$setMonetImageViewListener$p(MonetImageView monetImageView0, OnMonetImageViewListener monetImageView$OnMonetImageViewListener0) {
        monetImageView0.monetImageViewListener = monetImageView$OnMonetImageViewListener0;
    }

    public static final void access$setResizeable$p(MonetImageView monetImageView0, boolean z) {
        monetImageView0.resizeable = z;
    }

    public final int getDefaultImage() {
        return this.defaultImage;
    }

    public final int getFailedImageResource() {
        return this.failedImageResource;
    }

    public final int getImageTransMode() {
        return this.imageTransMode;
    }

    public static void getImageTransMode$annotations() {
    }

    public final float getRoundedRadius() {
        return this.roundedRadius;
    }

    @SuppressLint({"ResourceType"})
    public final void load(String s, l l0) {
        MonetImageView.load$default(this, s, false, l0, 2, null);
    }

    @SuppressLint({"ResourceType"})
    public final void load(String s, boolean z, l l0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(l0, "onFail");
        int v = this.defaultImage;
        if(v > 0) {
            this.setImageResource(v);
        }
        if(s.length() == 0) {
            l0.invoke(new Exception("Image url is empty."));
            return;
        }
        com.kakao.tv.player.network.request.image.ImageMemoryCache.Companion imageMemoryCache$Companion0 = ImageMemoryCache.Companion;
        Bitmap bitmap0 = imageMemoryCache$Companion0.getInstance().getBitmapFromCache(s);
        if(bitmap0 == null) {
            this.imageJob = this.loadBitmap(s, z, l0);
        }
        else {
            imageMemoryCache$Companion0.getInstance().addBitmapToCache(s, bitmap0);
            this.setImageBitmap(bitmap0);
            if(z && this.getVisibility() == 0) {
                this.setAlpha(0.0f);
                this.setVisibility(8);
                AnimationUtil.fadeInView$default(this, 0L, null, 3, null);
            }
        }
    }

    public static void load$default(MonetImageView monetImageView0, String s, boolean z, l l0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if((v & 2) != 0) {
            z = false;
        }
        monetImageView0.load(s, z, l0);
    }

    private final N0 loadBitmap(String s, boolean z, l l0) {
        return kotlinx.coroutines.l.launch$default(new KTVCoroutineScope(null, 1, null), null, null, new p(s, l0, z, null) {
            final l $onFail;
            final String $url;
            final boolean $withAnimation;
            int label;

            {
                MonetImageView.this = monetImageView0;
                this.$url = s;
                this.$onFail = l0;
                this.$withAnimation = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.tv.player.network.widget.MonetImageView.loadBitmap.1(MonetImageView.this, this.$url, this.$onFail, this.$withAnimation, d0);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.tv.player.network.widget.MonetImageView.loadBitmap.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        com.kakao.tv.player.network.widget.MonetImageView.loadBitmap.1.bitmap.1 monetImageView$loadBitmap$1$bitmap$10 = new p(null) {
                            int label;

                            {
                                com.kakao.tv.player.network.widget.MonetImageView.loadBitmap.1.this = monetImageView$loadBitmap$10;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                A.checkNotNullParameter(d0, "completion");
                                return new com.kakao.tv.player.network.widget.MonetImageView.loadBitmap.1.bitmap.1(com.kakao.tv.player.network.widget.MonetImageView.loadBitmap.1.this, d0);
                            }

                            @Override  // U7.p
                            public final Object invoke(Object object0, Object object1) {
                                return ((com.kakao.tv.player.network.widget.MonetImageView.loadBitmap.1.bitmap.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                try {
                                    Response response0 = new Builder(com.kakao.tv.player.network.widget.MonetImageView.loadBitmap.1.this.$url).build().request();
                                    BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
                                    bitmapFactory$Options0.inPreferredConfig = Bitmap.Config.RGB_565;
                                    if(!MonetImageView.this.resizeable) {
                                        bitmapFactory$Options0.inScaled = false;
                                    }
                                    else if(MonetImageView.this.getWidth() > 0 && MonetImageView.this.getHeight() > 0) {
                                        bitmapFactory$Options0.inJustDecodeBounds = true;
                                        BitmapFactory.decodeByteArray(response0.getBody(), 0, response0.getBody().length, bitmapFactory$Options0);
                                        int v = MonetImageView.this.getWidth();
                                        int v1 = MonetImageView.this.getHeight();
                                        bitmapFactory$Options0.inSampleSize = Companion.access$calculateInSampleSize(MonetImageView.Companion, bitmapFactory$Options0, v, v1);
                                        bitmapFactory$Options0.inJustDecodeBounds = false;
                                    }
                                    else {
                                        bitmapFactory$Options0.inSampleSize = 2;
                                    }
                                    Bitmap bitmap0 = BitmapFactory.decodeByteArray(response0.getBody(), 0, response0.getBody().length, bitmapFactory$Options0);
                                    int v2 = MonetImageView.this.getImageTransMode();
                                    switch(v2) {
                                        case 0: {
                                            return bitmap0;
                                        }
                                        case 1: {
                                            return BitmapUtils.INSTANCE.bitmapCircle(bitmap0);
                                        }
                                        case 2: {
                                            return BitmapUtils.INSTANCE.bitmapRoundedRect(bitmap0, MonetImageView.this.getRoundedRadius());
                                        label_24:
                                            if(v2 == 3) {
                                                A.checkNotNullExpressionValue(bitmap0, "bitmap");
                                                int v3 = drawable.ktv_mask_squarecle;
                                                int v4 = bitmap0.getWidth();
                                                int v5 = bitmap0.getHeight();
                                                return BitmapUtils.INSTANCE.bitmapMask(bitmap0, v3, v4, v5);
                                            }
                                            return null;
                                        }
                                        default: {
                                            goto label_24;
                                        }
                                    }
                                }
                                catch(Exception exception0) {
                                }
                                com.kakao.tv.player.network.widget.MonetImageView.loadBitmap.1.this.$onFail.invoke(exception0);
                                return null;
                            }
                        };
                        this.label = 1;
                        object0 = j.withContext(j0.getIO(), monetImageView$loadBitmap$1$bitmap$10, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(((Bitmap)object0) == null) {
                    MonetImageView.this.setImageResource(MonetImageView.this.getFailedImageResource());
                }
                else {
                    ImageMemoryCache.Companion.getInstance().addBitmapToCache(this.$url, ((Bitmap)object0));
                    MonetImageView.this.setImageBitmap(((Bitmap)object0));
                }
                OnMonetImageViewListener monetImageView$OnMonetImageViewListener0 = MonetImageView.this.monetImageViewListener;
                if(monetImageView$OnMonetImageViewListener0 != null && monetImageView$OnMonetImageViewListener0.isPlaying()) {
                    return L.INSTANCE;
                }
                if(this.$withAnimation && MonetImageView.this.getVisibility() == 0) {
                    MonetImageView.this.setAlpha(0.0f);
                    MonetImageView.this.setVisibility(8);
                    AnimationUtil.fadeInView$default(MonetImageView.this, 0L, null, 3, null);
                }
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public static N0 loadBitmap$default(MonetImageView monetImageView0, String s, boolean z, l l0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadBitmap");
        }
        if((v & 2) != 0) {
            z = false;
        }
        return monetImageView0.loadBitmap(s, z, l0);
    }

    @Override  // android.widget.ImageView
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        N0 n00 = this.imageJob;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
    }

    @Override  // android.widget.ImageView
    public void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        if(this.videoAspectRatio == 0.0f) {
            return;
        }
        int v2 = this.getMeasuredWidth();
        int v3 = this.getMeasuredHeight();
        float f = this.videoAspectRatio / (((float)v2) / ((float)v3)) - 1.0f;
        if(Math.abs(f) <= 0.01f) {
            return;
        }
        if(f > 0.0f) {
            v3 = (int)(((float)v2) / this.videoAspectRatio);
        }
        else {
            v2 = (int)(((float)v3) * this.videoAspectRatio);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(v2, 0), View.MeasureSpec.makeMeasureSpec(v3, 0));
    }

    public final void setAspectRatio(float f) {
        if(this.videoAspectRatio != f) {
            this.videoAspectRatio = f;
            this.requestLayout();
        }
    }

    public final void setDefaultImage(int v) {
        this.defaultImage = v;
    }

    public final void setFailedImageResource(int v) {
        this.failedImageResource = v;
    }

    public final void setOnMonetImageViewListener(OnMonetImageViewListener monetImageView$OnMonetImageViewListener0) {
        this.monetImageViewListener = monetImageView$OnMonetImageViewListener0;
    }

    public final void setResizeable(boolean z) {
        this.resizeable = z;
    }

    public final void setRoundedRadius(float f) {
        this.roundedRadius = f;
    }
}

