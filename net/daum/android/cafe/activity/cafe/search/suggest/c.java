package net.daum.android.cafe.activity.cafe.search.suggest;

import java.util.List;

public interface c {
    void displayHistoryLayout(boolean arg1);

    void displayHistoryResetButton(boolean arg1);

    boolean historyLayoutIsShowing();

    void initHistoryView(boolean arg1);

    void removeHistoryItem(String arg1);

    void resetHistory();

    void setHistories(List arg1);

    void setPresenter(b arg1);

    void setlayoutTopMargin(int arg1);

    void showSearchHistoryOff();

    void showToast(String arg1);

    void startSearch(String arg1);
}

