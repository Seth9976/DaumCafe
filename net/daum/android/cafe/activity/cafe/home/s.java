package net.daum.android.cafe.activity.cafe.home;

import net.daum.android.cafe.model.CafeBizInfo;
import net.daum.android.cafe.model.CafeDataModel;

public interface s {
    void createShortcut(String arg1, String arg2, String arg3);

    void finishActivity();

    void hideProgress();

    boolean isNotValidate();

    void noDataFinish();

    void setBackgroundImage(String arg1);

    void setCafeCategory(String arg1, String arg2);

    void setCafeCompanyInfo(CafeBizInfo arg1);

    void setCafeEmblemArea(boolean arg1, int arg2, int arg3);

    void setCafeFavorite(boolean arg1);

    void setCafeMemberCount(int arg1);

    void setCafeName(String arg1);

    void setCafeOwner(String arg1);

    void setCafeRanking(String arg1, int arg2, boolean arg3);

    void setCafeShortcutCount(int arg1);

    void setCafeUrl(String arg1);

    void setCafeVisitCount(int arg1);

    void setGradation(boolean arg1);

    void setIconImage(String arg1);

    void setIntroduction(String arg1);

    void setQualification(String arg1);

    void setQualificationHide();

    void showDialogSelectAlarmType(CafeDataModel arg1);

    void showDialogSelectInviteType(String arg1, String arg2, String arg3, String arg4);

    void showExit(boolean arg1);

    void showFavErrorToast();

    void showFavErrorToastBecauseNotMember();

    void showFavToast(boolean arg1);

    void showJoinDialog(String arg1);

    void showJoinException(Exception arg1);

    void showProgress();
}

