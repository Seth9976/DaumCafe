package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import g0.A;
import java.util.List;

public interface n {
    static int access$getAfterContentPadding$jd(n n0) {
        return n0.super.getAfterContentPadding();
    }

    static int access$getBeforeContentPadding$jd(n n0) {
        return n0.super.getBeforeContentPadding();
    }

    static int access$getMainAxisItemSpacing$jd(n n0) {
        return n0.super.getMainAxisItemSpacing();
    }

    static Orientation access$getOrientation$jd(n n0) {
        return n0.super.getOrientation();
    }

    static boolean access$getReverseLayout$jd(n n0) {
        return n0.super.getReverseLayout();
    }

    static long access$getViewportSize-YbymL2g$jd(n n0) {
        return n0.super.getViewportSize-YbymL2g();
    }

    default int getAfterContentPadding() {
        return 0;
    }

    default int getBeforeContentPadding() {
        return 0;
    }

    default int getMainAxisItemSpacing() {
        return 0;
    }

    default Orientation getOrientation() {
        return Orientation.Vertical;
    }

    default boolean getReverseLayout() {
        return false;
    }

    int getTotalItemsCount();

    int getViewportEndOffset();

    default long getViewportSize-YbymL2g() {
        return A.Companion.getZero-YbymL2g();
    }

    int getViewportStartOffset();

    List getVisibleItemsInfo();
}

