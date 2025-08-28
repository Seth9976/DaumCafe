package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.J;
import androidx.compose.foundation.lazy.layout.N;
import androidx.compose.runtime.o;
import java.util.List;

public interface l extends J {
    @Override  // androidx.compose.foundation.lazy.layout.J
    void Item(int arg1, Object arg2, o arg3, int arg4);

    @Override  // androidx.compose.foundation.lazy.layout.J
    default Object getContentType(int v) {
        return J.super.getContentType(v);
    }

    List getHeaderIndexes();

    @Override  // androidx.compose.foundation.lazy.layout.J
    default int getIndex(Object object0) {
        return J.super.getIndex(object0);
    }

    @Override  // androidx.compose.foundation.lazy.layout.J
    int getItemCount();

    c getItemScope();

    @Override  // androidx.compose.foundation.lazy.layout.J
    default Object getKey(int v) {
        return J.super.getKey(v);
    }

    N getKeyIndexMap();
}

