package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.p;
import java.util.List;

public interface o {
    int getAfterContentPadding();

    int getBeforeContentPadding();

    int getBeyondViewportPageCount();

    Orientation getOrientation();

    int getPageSize();

    int getPageSpacing();

    boolean getReverseLayout();

    static void getReverseLayout$annotations() {
    }

    p getSnapPosition();

    int getViewportEndOffset();

    long getViewportSize-YbymL2g();

    int getViewportStartOffset();

    List getVisiblePagesInfo();
}

