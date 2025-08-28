package Qb;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.external.imageload.ImageLoadOption.CacheType;
import net.daum.android.cafe.external.imageload.ImageLoadOption.ScaleType;

public final class z {
    public static final int $stable = 0;
    public static final x Companion = null;
    public static final int DEFAULT_FADE_IN_MILLI = 300;
    public ImageLoadOption.ScaleType a;
    public ImageLoadOption.CacheType b;
    public boolean c;
    public String d;
    public Integer e;
    public float f;
    public float g;
    public Integer h;
    public Integer i;
    public boolean j;
    public boolean k;
    public int l;
    public float m;
    public y n;
    public boolean o;

    static {
        z.Companion = new x(null);
        z.$stable = 8;
    }

    public z() {
        super();
        this.a = ImageLoadOption.ScaleType.None;
        this.b = ImageLoadOption.CacheType.Automatic;
        this.h = Q0.bg_1_white;
        this.i = Q0.line_thum;
        this.j = true;
        this.l = 300;
    }

    public final z blur(float f) {
        this.m = f;
        return this;
    }

    public static z blur$default(z z0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = 6.0f;
        }
        return z0.blur(f);
    }

    public final z border() {
        return z.border$default(this, 0.0f, 0, false, 7, null);
    }

    public final z border(float f) {
        return z.border$default(this, f, 0, false, 6, null);
    }

    public final z border(float f, int v) {
        return z.border$default(this, f, v, false, 4, null);
    }

    public final z border(float f, int v, boolean z) {
        this.f = f;
        this.i = v;
        this.j = z;
        return this;
    }

    public static z border$default(z z0, float f, int v, boolean z1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            f = 0.5f;
        }
        if((v1 & 2) != 0) {
            v = Q0.line_thum;
        }
        if((v1 & 4) != 0) {
            z1 = true;
        }
        return z0.border(f, v, z1);
    }

    public final z cacheType(ImageLoadOption.CacheType imageLoadOption$CacheType0) {
        A.checkNotNullParameter(imageLoadOption$CacheType0, "cacheType");
        this.b = imageLoadOption$CacheType0;
        return this;
    }

    public final z centerCrop() {
        this.a = ImageLoadOption.ScaleType.CenterCrop;
        return this;
    }

    public final z circle() {
        this.g = -1.0f;
        return this;
    }

    public final z circleCrop() {
        return this.centerCrop().circle();
    }

    public final z fadeIn(int v) {
        this.k = true;
        this.l = v;
        return this;
    }

    public static z fadeIn$default(z z0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 300;
        }
        return z0.fadeIn(v);
    }

    public final z fitCenter() {
        this.a = ImageLoadOption.ScaleType.FitCenter;
        return this;
    }

    public final Integer getBackgroundColorRes() {
        return this.h;
    }

    public final float getBlurRadius() {
        return this.m;
    }

    public final Integer getBorderColorRes() {
        return this.i;
    }

    public final float getBorderDp() {
        return this.f;
    }

    public final ImageLoadOption.CacheType getCacheType() {
        return this.b;
    }

    public final boolean getFadeIn() {
        return this.k;
    }

    public final int getFadeInMillis() {
        return this.l;
    }

    public final Integer getPlaceholderRes() {
        return this.e;
    }

    public final boolean getReduceLargeBitmap() {
        return this.o;
    }

    public final float getRoundDp() {
        return this.g;
    }

    public final ImageLoadOption.ScaleType getScaleType() {
        return this.a;
    }

    public final y getSize() {
        return this.n;
    }

    public final boolean getSkipMemoryCache() {
        return this.c;
    }

    public final String getThumbnailUrl() {
        return this.d;
    }

    public final boolean getTransformSquare() {
        return this.j;
    }

    public final z placeholder(Integer integer0) {
        this.e = integer0;
        return this;
    }

    public final z placeholder112() {
        return this.placeholder(S0.img_placeholder_cafe_112);
    }

    public final z placeholder98() {
        return this.placeholder(S0.img_placeholder_cafe_98);
    }

    public final z placeholderCircle98() {
        return this.placeholder(S0.img_default_98_cafe_circle);
    }

    public final z reduceLargeBitmap() {
        this.o = true;
        return this;
    }

    public final z rounded() {
        return z.rounded$default(this, 0.0f, 0, false, 7, null);
    }

    public final z rounded(float f) {
        return z.rounded$default(this, f, 0, false, 6, null);
    }

    public final z rounded(float f, int v) {
        return z.rounded$default(this, f, v, false, 4, null);
    }

    public final z rounded(float f, int v, boolean z) {
        this.g = f;
        this.h = v;
        this.j = z;
        return this;
    }

    public static z rounded$default(z z0, float f, int v, boolean z1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            f = 4.0f;
        }
        if((v1 & 2) != 0) {
            v = Q0.bg_1_white;
        }
        if((v1 & 4) != 0) {
            z1 = true;
        }
        return z0.rounded(f, v, z1);
    }

    public final z size(int v, int v1) {
        this.n = new y(v, v1);
        return this;
    }

    public final z skipMemoryCache() {
        this.c = true;
        return this;
    }

    public final z thumbnail(String s) {
        this.d = s;
        return this;
    }
}

