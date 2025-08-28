package androidx.compose.foundation.text.selection;

import androidx.compose.ui.layout.N;
import androidx.compose.ui.text.i;

public interface l {
    void appendSelectableInfoToBuilder(B arg1);

    O.l getBoundingBox(int arg1);

    float getCenterYForOffset(int arg1);

    long getHandlePosition-dBAh8RU(o arg1, boolean arg2);

    int getLastVisibleOffset();

    N getLayoutCoordinates();

    float getLineLeft(int arg1);

    float getLineRight(int arg1);

    long getRangeOfLineContaining--jx7JFs(int arg1);

    o getSelectAllSelection();

    long getSelectableId();

    i getText();
}

