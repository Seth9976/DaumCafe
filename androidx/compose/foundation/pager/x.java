package androidx.compose.foundation.pager;

import W7.d;

public abstract class x {
    public static final int NearestItemsExtraItemCount = 100;
    public static final int NearestItemsSlidingWindowSize = 30;

    public static final long currentAbsoluteScrollOffset(PagerState pagerState0) {
        long v = ((long)pagerState0.getCurrentPage()) * ((long)pagerState0.getPageSizeWithSpacing$foundation_release());
        return d.roundToLong(pagerState0.getCurrentPageOffsetFraction() * ((float)pagerState0.getPageSizeWithSpacing$foundation_release())) + v;
    }
}

