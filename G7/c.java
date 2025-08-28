package g7;

import android.content.res.AssetManager;
import dagger.internal.b;
import dagger.internal.d;
import kotlin.jvm.internal.A;

public final class c implements b {
    public final g7.b a;

    public c(g7.b b0) {
        super();
        this.a = b0;
    }

    @Override  // dagger.internal.b
    public final Object get() {
        AssetManager assetManager0 = this.a.a.getAssets();
        A.checkNotNullExpressionValue(assetManager0, "getAssets(...)");
        return (AssetManager)d.checkNotNullFromProvides(assetManager0);
    }
}

