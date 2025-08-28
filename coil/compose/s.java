package coil.compose;

import androidx.compose.foundation.layout.C;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.w;

public interface s extends C {
    @Override  // androidx.compose.foundation.layout.C
    w align(w arg1, g arg2);

    g getAlignment();

    float getAlpha();

    d0 getColorFilter();

    String getContentDescription();

    B getContentScale();

    AsyncImagePainter getPainter();

    @Override  // androidx.compose.foundation.layout.C
    w matchParentSize(w arg1);
}

