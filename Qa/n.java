package qa;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.SubscribeItemType;

public final class n {
    public n(s s0) {
        super();
    }

    public final SubscribeItemType from(String s) {
        A.checkNotNullParameter(s, "category");
        switch(s) {
            case "AD": {
                return SubscribeItemType.AD;
            }
            case "BOARD": {
                return SubscribeItemType.FEED_BOARD;
            }
            case "HOTARTICLE": {
                return SubscribeItemType.FEED_HOTARTICLE;
            }
            case "KEYWORD": {
                return SubscribeItemType.FEED_KEYWORD;
            }
            case "POPULAR_ARTICLE": {
                return SubscribeItemType.POPULAR_ARTICLE;
            }
            case "USER": {
                return SubscribeItemType.FEED_USER;
            }
            default: {
                return SubscribeItemType.FEED_BOARD;
            }
        }
    }
}

