package com.bumptech.glide;

import C2.a;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.imageload.CafeGlideModule;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\b\u001A\u00020\t2\u0006\u0010\u0002\u001A\u00020\u00032\u0006\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\rH\u0016J\u0018\u0010\u000E\u001A\u00020\t2\u0006\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u000F\u001A\u00020\u0010H\u0016J\b\u0010\u0011\u001A\u00020\u0012H\u0016R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;", "Lcom/bumptech/glide/GeneratedAppGlideModule;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appGlideModule", "Lnet/daum/android/cafe/external/imageload/CafeGlideModule;", "registerComponents", "", "glide", "Lcom/bumptech/glide/Glide;", "registry", "Lcom/bumptech/glide/Registry;", "applyOptions", "builder", "Lcom/bumptech/glide/GlideBuilder;", "isManifestParsingEnabled", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {
    public static final int $stable = 8;
    public final CafeGlideModule a;

    public GeneratedAppGlideModuleImpl(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = new CafeGlideModule();
    }

    @Override  // R2.a
    public void applyOptions(Context context0, i i0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(i0, "builder");
        this.a.applyOptions(context0, i0);
    }

    @Override  // R2.a
    public boolean isManifestParsingEnabled() {
        return false;
    }

    @Override  // R2.d
    public void registerComponents(Context context0, c c0, n n0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(c0, "glide");
        A.checkNotNullParameter(n0, "registry");
        new a().registerComponents(context0, c0, n0);
        this.a.registerComponents(context0, c0, n0);
    }
}

