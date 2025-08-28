package net.daum.android.cafe.external.imageload;

import F2.m;
import F2.p;
import F2.s;
import F2.v;
import I2.I;
import Qb.G;
import Qb.w;
import R2.a;
import android.content.Context;
import com.bumptech.glide.c;
import com.bumptech.glide.i;
import com.bumptech.glide.load.engine.bitmap_recycle.o;
import com.bumptech.glide.n;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import okhttp3.r0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000F2\u00020\u0001:\u0001\u000FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\tH\u0016J \u0010\n\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\f2\u0006\u0010\r\u001A\u00020\u000EH\u0016¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/external/imageload/CafeGlideModule;", "Lcom/bumptech/glide/module/AppGlideModule;", "<init>", "()V", "applyOptions", "", "context", "Landroid/content/Context;", "builder", "Lcom/bumptech/glide/GlideBuilder;", "registerComponents", "glide", "Lcom/bumptech/glide/Glide;", "registry", "Lcom/bumptech/glide/Registry;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeGlideModule extends a {
    public static final int $stable;
    public static final Qb.a Companion;

    static {
        CafeGlideModule.Companion = new Qb.a(null);
        CafeGlideModule.$stable = 8;
    }

    public CafeGlideModule() {
        super();
    }

    @Override  // R2.a
    public void applyOptions(Context context0, i i0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(i0, "builder");
        v v0 = new s(context0).build();
        i0.setDiskCache(new m(context0, "cache", 0x3C00000L)).setMemoryCache(new p(((long)v0.getMemoryCacheSize()))).setBitmapPool(new o(((long)v0.getBitmapPoolSize())));
    }

    @Override  // R2.d
    public void registerComponents(Context context0, c c0, n n0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(c0, "glide");
        A.checkNotNullParameter(n0, "registry");
        r0 r00 = new r0();
        TimeUnit timeUnit0 = TimeUnit.SECONDS;
        C2.c c1 = new C2.c(r00.connectTimeout(15L, timeUnit0).readTimeout(15L, timeUnit0).writeTimeout(15L, timeUnit0).addInterceptor(new w()).addInterceptor(new G()).addNetworkInterceptor(Qb.v.INSTANCE.provideProgressInterceptor()).build());
        n0.replace(I.class, InputStream.class, c1);
    }
}

