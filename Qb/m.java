package Qb;

import Rb.d;
import Rb.f;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.c;
import com.bumptech.glide.load.resource.bitmap.g;
import com.bumptech.glide.q;
import com.bumptech.glide.request.a;
import com.bumptech.glide.u;
import java.util.function.Consumer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.s;
import net.daum.android.cafe.external.imageload.ImageLoadOption.CacheType;
import net.daum.android.cafe.util.C0;
import u0.h;

public abstract class m {
    public static final q a(Context context0, D d0, z z0) {
        com.bumptech.glide.load.engine.z z1;
        q q0 = c.with(context0).asBitmap();
        A.checkNotNullExpressionValue(q0, "asBitmap(...)");
        a a0 = E.loadBy(q0, d0);
        if(z0 != null) {
            Integer integer0 = z0.getPlaceholderRes();
            if(integer0 != null) {
                a0 = a0.placeholder(h.getDrawable(context0, integer0.intValue()));
                A.checkNotNullExpressionValue(a0, "placeholder(...)");
            }
            switch(b.$EnumSwitchMapping$0[z0.getScaleType().ordinal()]) {
                case 1: {
                    a0 = ((q)a0).fitCenter();
                    A.checkNotNullExpressionValue(a0, "fitCenter(...)");
                    break;
                }
                case 2: {
                    a0 = ((q)a0).centerCrop();
                    A.checkNotNullExpressionValue(a0, "centerCrop(...)");
                    break;
                }
                case 3: {
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            switch(b.$EnumSwitchMapping$1[z0.getCacheType().ordinal()]) {
                case 1: {
                    z1 = com.bumptech.glide.load.engine.z.ALL;
                    break;
                }
                case 2: {
                    z1 = com.bumptech.glide.load.engine.z.DATA;
                    break;
                }
                case 3: {
                    z1 = com.bumptech.glide.load.engine.z.RESOURCE;
                    break;
                }
                case 4: {
                    z1 = com.bumptech.glide.load.engine.z.AUTOMATIC;
                    break;
                }
                case 5: {
                    z1 = com.bumptech.glide.load.engine.z.NONE;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            a0 = ((q)a0).diskCacheStrategy(z1);
            A.checkNotNullExpressionValue(a0, "diskCacheStrategy(...)");
            if(z0.getSkipMemoryCache()) {
                a0 = ((q)a0).skipMemoryCache(true);
                A.checkNotNullExpressionValue(a0, "skipMemoryCache(...)");
            }
            if(Float.compare(z0.getBlurRadius(), 0.0f) != 0) {
                a0 = ((q)a0).transform(new Rb.b(context0, z0.getBlurRadius(), false, 4, null));
                A.checkNotNullExpressionValue(a0, "transform(...)");
            }
            if(z0.getFadeIn()) {
                a0 = ((q)a0).transition(g.withCrossFade(300));
                A.checkNotNullExpressionValue(a0, "transition(...)");
            }
            if(z0.getBorderDp() > 0.0f || z0.getRoundDp() != 0.0f) {
                a a1 = ((q)a0).transform(new d(z0.getBackgroundColorRes(), z0.getBorderColorRes(), z0.getRoundDp(), z0.getBorderDp(), z0.getTransformSquare()));
                A.checkNotNullExpressionValue(a1, "transform(...)");
                a0 = a1;
            }
            if(z0.getReduceLargeBitmap()) {
                a0 = ((q)a0).transform(new f());
                A.checkNotNullExpressionValue(a0, "transform(...)");
            }
        }
        return (q)a0;
    }

    public static final q b(Context context0, C c0, z z0) {
        com.bumptech.glide.load.engine.z z1;
        u u0 = c.with(context0);
        A.checkNotNullExpressionValue(u0, "with(...)");
        a a0 = E.loadBy(u0, c0);
        if(z0 != null) {
            if(z0.getThumbnailUrl() != null) {
                u u1 = c.with(context0);
                A.checkNotNullExpressionValue(u1, "with(...)");
                q q0 = E.loadBy(u1, c0);
                switch(b.$EnumSwitchMapping$0[z0.getScaleType().ordinal()]) {
                    case 1: {
                        a a1 = q0.fitCenter();
                        A.checkNotNullExpressionValue(a1, "fitCenter(...)");
                        q0 = (q)a1;
                        break;
                    }
                    case 2: {
                        a a2 = q0.centerCrop();
                        A.checkNotNullExpressionValue(a2, "centerCrop(...)");
                        q0 = (q)a2;
                        break;
                    }
                    case 3: {
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                a0 = ((q)a0).thumbnail(q0);
                A.checkNotNullExpressionValue(a0, "thumbnail(...)");
            }
            Integer integer0 = z0.getPlaceholderRes();
            if(integer0 != null) {
                a0 = a0.placeholder(h.getDrawable(context0, integer0.intValue()));
                A.checkNotNullExpressionValue(a0, "placeholder(...)");
            }
            switch(b.$EnumSwitchMapping$0[z0.getScaleType().ordinal()]) {
                case 1: {
                    a0 = ((q)a0).fitCenter();
                    A.checkNotNullExpressionValue(a0, "fitCenter(...)");
                    break;
                }
                case 2: {
                    a0 = ((q)a0).centerCrop();
                    A.checkNotNullExpressionValue(a0, "centerCrop(...)");
                    break;
                }
                case 3: {
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            switch(b.$EnumSwitchMapping$1[z0.getCacheType().ordinal()]) {
                case 1: {
                    z1 = com.bumptech.glide.load.engine.z.ALL;
                    break;
                }
                case 2: {
                    z1 = com.bumptech.glide.load.engine.z.DATA;
                    break;
                }
                case 3: {
                    z1 = com.bumptech.glide.load.engine.z.RESOURCE;
                    break;
                }
                case 4: {
                    z1 = com.bumptech.glide.load.engine.z.AUTOMATIC;
                    break;
                }
                case 5: {
                    z1 = com.bumptech.glide.load.engine.z.NONE;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            a a3 = ((q)a0).diskCacheStrategy(z1);
            A.checkNotNullExpressionValue(a3, "diskCacheStrategy(...)");
            if(z0.getSkipMemoryCache()) {
                a3 = ((q)a3).skipMemoryCache(true);
                A.checkNotNullExpressionValue(a3, "skipMemoryCache(...)");
            }
            if(z0.getFadeIn()) {
                a3 = ((q)a3).transition(M2.g.withCrossFade(z0.getFadeInMillis()));
                A.checkNotNullExpressionValue(a3, "transition(...)");
            }
            a0 = a3;
            if(z0.getBorderDp() > 0.0f || z0.getRoundDp() != 0.0f) {
                a0 = ((q)a0).transform(new d(z0.getBackgroundColorRes(), z0.getBorderColorRes(), z0.getRoundDp(), z0.getBorderDp(), z0.getTransformSquare()));
                A.checkNotNullExpressionValue(a0, "transform(...)");
            }
        }
        return (q)a0;
    }

    public static final void clearImage(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        c.with(view0).clear(view0);
    }

    public static final void loadBitmap(Context context0, String s) {
        A.checkNotNullParameter(context0, "<this>");
        m.loadBitmap$default(context0, s, null, null, null, 14, null);
    }

    public static final void loadBitmap(Context context0, String s, z z0) {
        A.checkNotNullParameter(context0, "<this>");
        m.loadBitmap$default(context0, s, z0, null, null, 12, null);
    }

    public static final void loadBitmap(Context context0, String s, z z0, Consumer consumer0) {
        A.checkNotNullParameter(context0, "<this>");
        m.loadBitmap$default(context0, s, z0, consumer0, null, 8, null);
    }

    public static final void loadBitmap(Context context0, String s, z z0, Consumer consumer0, Consumer consumer1) {
        int v1;
        A.checkNotNullParameter(context0, "<this>");
        if(C0.isDestroyed(context0)) {
            return;
        }
        q q0 = m.a(context0, new C(s), z0);
        int v = 0x80000000;
        if(z0 == null) {
            v1 = 0x80000000;
        }
        else {
            y y0 = z0.getSize();
            v1 = y0 == null ? 0x80000000 : y0.getWidth();
        }
        if(z0 != null) {
            y y1 = z0.getSize();
            if(y1 != null) {
                v = y1.getHeight();
            }
        }
        q0.into(new Qb.d(consumer0, consumer1, v1, v));
    }

    public static final void loadBitmap(ImageView imageView0, int v, z z0) {
        A.checkNotNullParameter(imageView0, "<this>");
        A.checkNotNullParameter(z0, "imageLoadOption");
        Context context0 = imageView0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        m.a(context0, new Qb.A(v), z0).into(imageView0);
    }

    public static final void loadBitmap(ImageView imageView0, String s) {
        A.checkNotNullParameter(imageView0, "<this>");
        m.loadBitmap$default(imageView0, s, null, null, null, 14, null);
    }

    public static final void loadBitmap(ImageView imageView0, String s, z z0) {
        A.checkNotNullParameter(imageView0, "<this>");
        m.loadBitmap$default(imageView0, s, z0, null, null, 12, null);
    }

    public static final void loadBitmap(ImageView imageView0, String s, z z0, Consumer consumer0) {
        A.checkNotNullParameter(imageView0, "<this>");
        m.loadBitmap$default(imageView0, s, z0, consumer0, null, 8, null);
    }

    public static final void loadBitmap(ImageView imageView0, String s, z z0, Consumer consumer0, Consumer consumer1) {
        A.checkNotNullParameter(imageView0, "<this>");
        if(C0.isDestroyed(imageView0.getContext())) {
            return;
        }
        Context context0 = imageView0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        m.a(context0, new C(s), z0).listener(new Qb.c(consumer1, consumer0)).into(imageView0);
    }

    public static void loadBitmap$default(Context context0, String s, z z0, Consumer consumer0, Consumer consumer1, int v, Object object0) {
        if((v & 2) != 0) {
            z0 = null;
        }
        if((v & 4) != 0) {
            consumer0 = null;
        }
        if((v & 8) != 0) {
            consumer1 = null;
        }
        m.loadBitmap(context0, s, z0, consumer0, consumer1);
    }

    public static void loadBitmap$default(ImageView imageView0, String s, z z0, Consumer consumer0, Consumer consumer1, int v, Object object0) {
        if((v & 2) != 0) {
            z0 = null;
        }
        if((v & 4) != 0) {
            consumer0 = null;
        }
        if((v & 8) != 0) {
            consumer1 = null;
        }
        m.loadBitmap(imageView0, s, z0, consumer0, consumer1);
    }

    public static final void loadFile(Context context0, String s, Consumer consumer0, Consumer consumer1, Consumer consumer2) {
        A.checkNotNullParameter(context0, "<this>");
        A.checkNotNullParameter(s, "src");
        A.checkNotNullParameter(consumer0, "successCallback");
        A.checkNotNullParameter(consumer1, "failCallback");
        A.checkNotNullParameter(consumer2, "progressCallback");
        if(C0.isDestroyed(context0)) {
            return;
        }
        v.register(s, new e(consumer2));
        c.with(context0).downloadOnly().load(C.Companion.getUrlWithHeaders(s)).into(new Qb.f(s, consumer0, consumer1));
    }

    public static final void loadImage(Context context0, String s) {
        A.checkNotNullParameter(context0, "<this>");
        m.loadImage$default(context0, s, null, null, null, null, 30, null);
    }

    public static final void loadImage(Context context0, String s, z z0) {
        A.checkNotNullParameter(context0, "<this>");
        m.loadImage$default(context0, s, z0, null, null, null, 28, null);
    }

    public static final void loadImage(Context context0, String s, z z0, Consumer consumer0) {
        A.checkNotNullParameter(context0, "<this>");
        m.loadImage$default(context0, s, z0, consumer0, null, null, 24, null);
    }

    public static final void loadImage(Context context0, String s, z z0, Consumer consumer0, Consumer consumer1) {
        A.checkNotNullParameter(context0, "<this>");
        m.loadImage$default(context0, s, z0, consumer0, consumer1, null, 16, null);
    }

    public static final void loadImage(Context context0, String s, z z0, Consumer consumer0, Consumer consumer1, Consumer consumer2) {
        int v1;
        A.checkNotNullParameter(context0, "<this>");
        if(C0.isDestroyed(context0)) {
            return;
        }
        if(consumer2 != null && s != null) {
            v.register(s, new i(consumer2));
        }
        q q0 = m.b(context0, new C(s), z0);
        int v = 0x80000000;
        if(z0 == null) {
            v1 = 0x80000000;
        }
        else {
            y y0 = z0.getSize();
            v1 = y0 == null ? 0x80000000 : y0.getWidth();
        }
        if(z0 != null) {
            y y1 = z0.getSize();
            if(y1 != null) {
                v = y1.getHeight();
            }
        }
        q0.into(new j(s, consumer0, consumer1, v1, v));
    }

    public static final void loadImage(ImageView imageView0, String s) {
        A.checkNotNullParameter(imageView0, "<this>");
        m.loadImage$default(imageView0, s, null, null, null, null, 30, null);
    }

    public static final void loadImage(ImageView imageView0, String s, z z0) {
        A.checkNotNullParameter(imageView0, "<this>");
        m.loadImage$default(imageView0, s, z0, null, null, null, 28, null);
    }

    public static final void loadImage(ImageView imageView0, String s, z z0, Consumer consumer0) {
        A.checkNotNullParameter(imageView0, "<this>");
        m.loadImage$default(imageView0, s, z0, consumer0, null, null, 24, null);
    }

    public static final void loadImage(ImageView imageView0, String s, z z0, Consumer consumer0, Consumer consumer1) {
        A.checkNotNullParameter(imageView0, "<this>");
        m.loadImage$default(imageView0, s, z0, consumer0, consumer1, null, 16, null);
    }

    public static final void loadImage(ImageView imageView0, String s, z z0, Consumer consumer0, Consumer consumer1, Consumer consumer2) {
        A.checkNotNullParameter(imageView0, "<this>");
        if(C0.isDestroyed(imageView0.getContext())) {
            return;
        }
        if(consumer2 != null && s != null) {
            v.register(s, new Qb.g(consumer2));
        }
        Context context0 = imageView0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        m.b(context0, new C(s), z0).listener(new Qb.h(s, imageView0, consumer0, consumer1)).into(imageView0);
    }

    public static void loadImage$default(Context context0, String s, z z0, Consumer consumer0, Consumer consumer1, Consumer consumer2, int v, Object object0) {
        m.loadImage(context0, s, ((v & 2) == 0 ? z0 : null), ((v & 4) == 0 ? consumer0 : null), ((v & 8) == 0 ? consumer1 : null), ((v & 16) == 0 ? consumer2 : null));
    }

    public static void loadImage$default(ImageView imageView0, String s, z z0, Consumer consumer0, Consumer consumer1, Consumer consumer2, int v, Object object0) {
        m.loadImage(imageView0, s, ((v & 2) == 0 ? z0 : null), ((v & 4) == 0 ? consumer0 : null), ((v & 8) == 0 ? consumer1 : null), ((v & 16) == 0 ? consumer2 : null));
    }

    public static final z noDiskCache(z z0) {
        if(z0 == null) {
            z0 = new z();
        }
        return z0.cacheType(ImageLoadOption.CacheType.None);
    }

    public static final Object suspendLoadBitmap(Context context0, String s, z z0, kotlin.coroutines.d d0) {
        s s1 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s1.initCancellability();
        m.loadBitmap(context0, s, z0, new k(s1), new l(s1));
        Object object0 = s1.getResult();
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static Object suspendLoadBitmap$default(Context context0, String s, z z0, kotlin.coroutines.d d0, int v, Object object0) {
        if((v & 2) != 0) {
            z0 = null;
        }
        return m.suspendLoadBitmap(context0, s, z0, d0);
    }
}

