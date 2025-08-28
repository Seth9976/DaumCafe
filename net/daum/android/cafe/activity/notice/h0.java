package net.daum.android.cafe.activity.notice;

public interface h0 {
    static void access$onSelect$jd(h0 h00) {
        h00.super.onSelect();
    }

    void closeListEditMode();

    void forceLoading(boolean arg1, MyNoticeTab arg2);

    boolean isEditButtonEnable();

    void onClickDelete();

    void onClickEdit(boolean arg1);

    void onClickSelectAll();

    void onRefresh();

    default void onSelect() {
    }
}

