package coil.decode;

import U7.a;
import android.content.Context;
import java.io.Closeable;
import java.io.File;
import okio.V;
import okio.n;
import okio.x;

public abstract class ImageSources {
    public static final y create(V v0, x x0, String s, Closeable closeable0) {
        return new q(v0, x0, s, closeable0, null);
    }

    public static final y create(V v0, x x0, String s, Closeable closeable0, coil.decode.x x1) {
        return new q(v0, x0, s, closeable0, x1);
    }

    public static final y create(n n0, Context context0) {
        return new A(n0, new a(context0) {
            final Context $context;

            {
                this.$context = context0;
                super(0);
            }

            public final File invoke() {
                return coil.util.q.getSafeCacheDir(this.$context);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, null);
    }

    public static final y create(n n0, Context context0, coil.decode.x x0) {
        return new A(n0, new a(context0) {
            final Context $context;

            {
                this.$context = context0;
                super(0);
            }

            public final File invoke() {
                return coil.util.q.getSafeCacheDir(this.$context);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, x0);
    }

    public static final y create(n n0, File file0) {
        return new A(n0, new a(file0) {
            final File $cacheDirectory;

            {
                this.$cacheDirectory = file0;
                super(0);
            }

            public final File invoke() {
                return this.$cacheDirectory;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, null);
    }

    public static final y create(n n0, File file0, coil.decode.x x0) {
        return new A(n0, new a(file0) {
            final File $cacheDirectory;

            {
                this.$cacheDirectory = file0;
                super(0);
            }

            public final File invoke() {
                return this.$cacheDirectory;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, x0);
    }

    public static y create$default(V v0, x x0, String s, Closeable closeable0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            x0 = x.SYSTEM;
        }
        if((v1 & 4) != 0) {
            s = null;
        }
        if((v1 & 8) != 0) {
            closeable0 = null;
        }
        return ImageSources.create(v0, x0, s, closeable0);
    }

    public static y create$default(V v0, x x0, String s, Closeable closeable0, coil.decode.x x1, int v1, Object object0) {
        if((v1 & 2) != 0) {
            x0 = x.SYSTEM;
        }
        if((v1 & 4) != 0) {
            s = null;
        }
        if((v1 & 8) != 0) {
            closeable0 = null;
        }
        if((v1 & 16) != 0) {
            x1 = null;
        }
        return ImageSources.create(v0, x0, s, closeable0, x1);
    }

    public static y create$default(n n0, Context context0, coil.decode.x x0, int v, Object object0) {
        if((v & 4) != 0) {
            x0 = null;
        }
        return ImageSources.create(n0, context0, x0);
    }

    public static y create$default(n n0, File file0, coil.decode.x x0, int v, Object object0) {
        if((v & 4) != 0) {
            x0 = null;
        }
        return ImageSources.create(n0, file0, x0);
    }
}

