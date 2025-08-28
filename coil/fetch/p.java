package coil.fetch;

import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import coil.decode.ImageSources;
import java.io.File;
import kotlin.coroutines.d;
import kotlin.io.u;
import okio.U;
import okio.V;

public final class p implements n {
    public final File a;

    public p(File file0) {
        super();
        this.a = file0;
    }

    @Override  // coil.fetch.n
    public Object fetch(d d0) {
        return new v(ImageSources.create$default(U.get$default(V.Companion, this.a, false, 1, null), null, null, null, 14, null), MimeTypeMap.getSingleton().getMimeTypeFromExtension(u.getExtension(this.a)), DataSource.DISK);
    }
}

