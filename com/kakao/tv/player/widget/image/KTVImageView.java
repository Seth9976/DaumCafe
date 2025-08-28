package com.kakao.tv.player.widget.image;

import U7.a;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.kakao.tv.player.KakaoTVSDK;
import com.kakao.tv.player.R.drawable;
import com.kakao.tv.player.external.ExternalImageLoader.Factory;
import com.kakao.tv.player.external.ExternalImageLoader;
import com.kakao.tv.player.network.widget.MonetImageView;
import java.util.HashMap;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import u0.h;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0012\u001A\u00020\u00102\u0006\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\r\u001A\u00020\f2\u0016\b\u0002\u0010\u0011\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000F\u0012\u0004\u0012\u00020\u00100\u000EH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001A\u00020\u00102\u0006\u0010\u0014\u001A\u00020\u00062\u0006\u0010\u0015\u001A\u00020\u00062\u0006\u0010\u0016\u001A\u00020\u00062\u0006\u0010\u0017\u001A\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001C\u001A\u00020\u00102\u0006\u0010\u001B\u001A\u00020\u001AH\u0014¢\u0006\u0004\b\u001C\u0010\u001DR!\u0010#\u001A\b\u0012\u0002\b\u0003\u0018\u00010\u001E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001F\u0010 \u001A\u0004\b!\u0010\"R\u0014\u0010%\u001A\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001A\u00020\'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001A\u00020\'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u001D\u0010/\u001A\u0004\u0018\u00010+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010 \u001A\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/kakao/tv/player/widget/image/KTVImageView;", "Lcom/kakao/tv/player/network/widget/MonetImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "url", "", "withAnimation", "Lkotlin/Function1;", "", "Lkotlin/L;", "onFailToLoadImage", "loadImage", "(Ljava/lang/String;ZLU7/l;)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/kakao/tv/player/external/ExternalImageLoader;", "imageLoader$delegate", "Lkotlin/l;", "getImageLoader", "()Lcom/kakao/tv/player/external/ExternalImageLoader;", "imageLoader", "Landroid/graphics/RectF;", "rect", "Landroid/graphics/RectF;", "Landroid/graphics/Paint;", "maskPaint", "Landroid/graphics/Paint;", "layerPaint", "Landroid/graphics/drawable/Drawable;", "squircleMaskDrawable$delegate", "getSquircleMaskDrawable", "()Landroid/graphics/drawable/Drawable;", "squircleMaskDrawable", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVImageView extends MonetImageView {
    private HashMap _$_findViewCache;
    private final l imageLoader$delegate;
    private final Paint layerPaint;
    private final Paint maskPaint;
    private final RectF rect;
    private final l squircleMaskDrawable$delegate;

    public KTVImageView(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public KTVImageView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public KTVImageView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.imageLoader$delegate = n.lazy(new a() {
            final Context $context;

            {
                this.$context = context0;
                super(0);
            }

            public final ExternalImageLoader invoke() {
                Factory externalImageLoader$Factory0 = KakaoTVSDK.INSTANCE.getExternalImageLoaderFactory();
                return externalImageLoader$Factory0 == null ? null : externalImageLoader$Factory0.create(this.$context);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.rect = new RectF();
        Paint paint0 = new Paint();
        paint0.setAntiAlias(true);
        paint0.setDither(false);
        paint0.setFilterBitmap(false);
        paint0.setColor(0xFF000000);
        this.maskPaint = paint0;
        Paint paint1 = new Paint();
        paint1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint1.setAntiAlias(false);
        paint1.setDither(false);
        paint1.setFilterBitmap(false);
        this.layerPaint = paint1;
        this.squircleMaskDrawable$delegate = n.lazy(new a() {
            final Context $context;

            {
                this.$context = context0;
                super(0);
            }

            public final Drawable invoke() {
                Drawable drawable0 = h.getDrawable(this.$context, drawable.ktv_mask_squarecle);
                return drawable0 == null ? null : drawable0.mutate();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public KTVImageView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // com.kakao.tv.player.network.widget.MonetImageView
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.network.widget.MonetImageView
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

    private final ExternalImageLoader getImageLoader() {
        return (ExternalImageLoader)this.imageLoader$delegate.getValue();
    }

    private final Drawable getSquircleMaskDrawable() {
        return (Drawable)this.squircleMaskDrawable$delegate.getValue();
    }

    public final void loadImage(String s) {
        KTVImageView.loadImage$default(this, s, false, null, 6, null);
    }

    public final void loadImage(String s, boolean z) {
        KTVImageView.loadImage$default(this, s, z, null, 4, null);
    }

    public final void loadImage(String s, boolean z, U7.l l0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(l0, "onFailToLoadImage");
        this.setImageDrawable(null);
        ExternalImageLoader externalImageLoader0 = this.getImageLoader();
        if(externalImageLoader0 != null) {
            externalImageLoader0.load(s, this, this.getDefaultImage(), this.getFailedImageResource(), new U7.l() {
                final U7.l $onFailToLoadImage;

                {
                    this.$onFailToLoadImage = l0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Exception)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Exception exception0) {
                    this.$onFailToLoadImage.invoke(exception0);
                }
            });
            return;
        }
        this.load(s, z, l0);
    }

    public static void loadImage$default(KTVImageView kTVImageView0, String s, boolean z, U7.l l0, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        if((v & 4) != 0) {
            l0 = com.kakao.tv.player.widget.image.KTVImageView.loadImage.1.INSTANCE;
        }
        kTVImageView0.loadImage(s, z, l0);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\b\u0010\u0001\u001A\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 4, 1})
        final class com.kakao.tv.player.widget.image.KTVImageView.loadImage.1 extends Lambda implements U7.l {
            public static final com.kakao.tv.player.widget.image.KTVImageView.loadImage.1 INSTANCE;

            static {
                com.kakao.tv.player.widget.image.KTVImageView.loadImage.1.INSTANCE = new com.kakao.tv.player.widget.image.KTVImageView.loadImage.1();
            }

            public com.kakao.tv.player.widget.image.KTVImageView.loadImage.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
            }
        }

    }

    @Override  // android.widget.ImageView
    public void onDraw(Canvas canvas0) {
        A.checkNotNullParameter(canvas0, "canvas");
        if(this.getDrawable() != null && this.getImageTransMode() != 0) {
            int v = canvas0.saveLayer(this.rect, null);
            super.onDraw(canvas0);
            int v1 = canvas0.saveLayer(this.rect, this.layerPaint);
            switch(this.getImageTransMode()) {
                case 1: {
                    canvas0.drawCircle(this.rect.centerX(), this.rect.centerY(), this.rect.width() / 2.0f, this.maskPaint);
                    break;
                }
                case 2: {
                    canvas0.drawRoundRect(this.rect, this.getRoundedRadius(), this.getRoundedRadius(), this.maskPaint);
                    break;
                }
                case 3: {
                    Drawable drawable0 = this.getSquircleMaskDrawable();
                    if(drawable0 != null) {
                        drawable0.draw(canvas0);
                    }
                }
            }
            canvas0.restoreToCount(v1);
            canvas0.restoreToCount(v);
            return;
        }
        super.onDraw(canvas0);
    }

    @Override  // android.view.View
    public void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        this.rect.set(0.0f, 0.0f, ((float)v), ((float)v1));
        if(this.getImageTransMode() == 3) {
            Drawable drawable0 = this.getSquircleMaskDrawable();
            if(drawable0 != null) {
                drawable0.setBounds(0, 0, v, v1);
            }
        }
    }
}

