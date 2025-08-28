package androidx.compose.ui.draw;

import U7.l;
import androidx.compose.ui.w;

public abstract class i {
    public static final e CacheDrawModifierNode(l l0) {
        return new CacheDrawModifierNodeImpl(new CacheDrawScope(), l0);
    }

    public static final w drawBehind(w w0, l l0) {
        return w0.then(new DrawBehindElement(l0));
    }

    public static final w drawWithCache(w w0, l l0) {
        return w0.then(new DrawWithCacheElement(l0));
    }

    public static final w drawWithContent(w w0, l l0) {
        return w0.then(new DrawWithContentElement(l0));
    }
}

