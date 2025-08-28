package androidx.compose.ui.graphics.layer;

import G0.k;
import android.graphics.Outline;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.r;

public final class z {
    public static final z INSTANCE;

    static {
        z.INSTANCE = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void setPath(Outline outline0, U0 u00) {
        if(!(u00 instanceof r)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        k.o(outline0, ((r)u00).getInternalPath());
    }
}

