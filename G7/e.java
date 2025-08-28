package g7;

import android.content.ContentResolver;
import dagger.internal.b;
import dagger.internal.d;
import kotlin.jvm.internal.A;

public final class e implements b {
    public final g7.b a;

    public e(g7.b b0) {
        super();
        this.a = b0;
    }

    @Override  // dagger.internal.b
    public final Object get() {
        ContentResolver contentResolver0 = this.a.a.getContentResolver();
        A.checkNotNullExpressionValue(contentResolver0, "getContentResolver(...)");
        return (ContentResolver)d.checkNotNullFromProvides(contentResolver0);
    }
}

