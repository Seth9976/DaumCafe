package k9;

import net.daum.android.cafe.activity.cafe.articlelist.C;

public interface d {
    String getHeadcont();

    boolean hasHeadConts();

    void onUpdateData(C arg1, String arg2, String arg3);

    void restoreHeadContentState(String arg1, String arg2);

    void setNoticeHidden(boolean arg1);

    void toggleDisplay(int arg1);
}

