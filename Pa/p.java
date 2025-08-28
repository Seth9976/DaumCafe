package pa;

import net.daum.android.cafe.activity.myfeed.subscribe.entity.FeedItemType;
import qa.g;

public interface p {
    void onBoardNameClick(String arg1, String arg2);

    void onCafeInfoClick(String arg1);

    void onClick(boolean arg1, String arg2, String arg3, String arg4, String arg5, FeedItemType arg6, String arg7);

    void onDeleteFromMyFeedClicked(g arg1);

    void onUnsubscribeBoardClicked(String arg1, String arg2);

    void onUnsubscribeFriendClicked(String arg1, String arg2);

    void onUnsubscribeHotpleClicked(String arg1, String arg2);

    void onUnsubscribeKeywordClicked(String arg1, String arg2, String arg3);

    void onUserInfoClick(String arg1, String arg2);
}

