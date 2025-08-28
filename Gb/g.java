package gb;

import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Cafe;

public interface g {
    void initLoad();

    void loadData();

    void onUnsubscribePressed(String arg1, String arg2);

    void retryRequestBoards();

    void selectCount(int arg1, int arg2);

    void setAddable(boolean arg1);

    void subscribe(Cafe arg1, Board arg2);

    void unSubscribe(String arg1, String arg2);

    void updateCount(int arg1, Integer arg2);
}

