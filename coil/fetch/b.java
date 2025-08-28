package coil.fetch;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import coil.decode.ImageSources;
import coil.decode.a;
import coil.request.p;
import coil.util.q;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import okio.N;

public final class b implements n {
    public final Uri a;
    public final p b;

    public b(Uri uri0, p p0) {
        super();
        this.a = uri0;
        this.b = p0;
    }

    @Override  // coil.fetch.n
    public Object fetch(d d0) {
        String s = s0.joinToString$default(s0.drop(this.a.getPathSegments(), 1), "/", null, null, 0, null, null, 62, null);
        okio.n n0 = N.buffer(N.source(this.b.getContext().getAssets().open(s)));
        a a0 = new a(s);
        return new v(ImageSources.create(n0, this.b.getContext(), a0), q.getMimeTypeFromUrl(MimeTypeMap.getSingleton(), s), DataSource.DISK);
    }
}

