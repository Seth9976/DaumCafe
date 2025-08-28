package net.daum.android.cafe.activity.cafe.home.view;

import Qb.m;
import Qb.z;
import android.content.Context;
import android.graphics.drawable.GradientDrawable.Orientation;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.external.imageload.ImageLoadOption.CacheType;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.j;
import v9.b;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B)\b\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012J\u0010\u0010\u0013\u001A\u00020\u00102\b\u0010\u0014\u001A\u0004\u0018\u00010\u0012J\u000E\u0010\u0015\u001A\u00020\u00102\u0006\u0010\u0016\u001A\u00020\u0017R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u000EX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/view/CafeHomeImageView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "imageView", "Landroid/widget/ImageView;", "blurImageView", "gradientView", "Landroid/view/View;", "setImageUrl", "", "url", "", "setImageLocalUri", "uri", "setClearImageAlpha", "fl", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeHomeImageView extends FrameLayout {
    public static final int $stable;
    public static final b Companion;
    public final ImageView b;
    public final ImageView c;
    public final View d;

    static {
        CafeHomeImageView.Companion = new b(null);
        CafeHomeImageView.$stable = 8;
    }

    public CafeHomeImageView(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public CafeHomeImageView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafeHomeImageView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNull(context0);
        super(context0, attributeSet0, v);
        this.setBackgroundColor(-3750202);
        ImageView imageView0 = new ImageView(context0);
        ImageView.ScaleType imageView$ScaleType0 = ImageView.ScaleType.CENTER_CROP;
        imageView0.setScaleType(imageView$ScaleType0);
        this.b = imageView0;
        ImageView imageView1 = new ImageView(context0);
        imageView1.setScaleType(imageView$ScaleType0);
        this.c = imageView1;
        View view0 = new View(context0);
        GradientDrawable gradientDrawable0 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0x66000000, 0x33000000, 0x22000000, 0x22000000, 0x33000000, 0x66000000});
        gradientDrawable0.setGradientType(0);
        view0.setBackground(gradientDrawable0);
        this.addView(imageView1, new FrameLayout.LayoutParams(-1, -1));
        this.addView(imageView0, new FrameLayout.LayoutParams(-1, -1));
        this.addView(view0, new FrameLayout.LayoutParams(-1, -1));
    }

    public CafeHomeImageView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final void setClearImageAlpha(float f) {
        this.b.setAlpha(f);
    }

    public final void setImageLocalUri(String s) {
        m.loadImage$default(this.b, s, null, null, null, null, 30, null);
        z z0 = z.blur$default(new z(), 0.0f, 1, null).cacheType(ImageLoadOption.CacheType.Resource);
        m.loadBitmap$default(this.c, s, z0, null, null, 12, null);
    }

    public final void setImageUrl(String s) {
        String s1 = c.convertImageSize(s, new j(600, 0));
        m.loadImage$default(this.b, s1, null, null, null, null, 30, null);
        z z0 = z.blur$default(new z(), 0.0f, 1, null).cacheType(ImageLoadOption.CacheType.Resource);
        m.loadBitmap$default(this.c, s1, z0, null, null, 12, null);
    }
}

