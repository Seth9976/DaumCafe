package coil.compose;

import coil.size.k;
import kotlin.coroutines.d;

public final class j implements k {
    public final AsyncImagePainter b;

    public j(AsyncImagePainter asyncImagePainter0) {
        super();
        this.b = asyncImagePainter0;
    }

    @Override  // coil.size.k
    public final Object size(d d0) {
        return kotlinx.coroutines.flow.j.first(new i(this.b.h), d0);
    }
}

