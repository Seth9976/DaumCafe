package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import Jd.l;
import com.kakao.emoticon.model.EmoticonViewParam;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

public interface c extends l {
    void foldKeyboard();

    void onClickAttachImage(OtablePostComment arg1);

    @Override  // Jd.l
    void onClickBlock(OtablePostComment arg1);

    @Override  // Jd.l
    void onClickDelete(OtablePostComment arg1);

    @Override  // Jd.l
    void onClickEdit(OtablePostComment arg1);

    void onClickProfile(OtablePostComment arg1);

    void onClickRecommend(OtablePostComment arg1);

    void onClickReply(OtablePostComment arg1);

    @Override  // Jd.l
    void onClickReport(OtablePostComment arg1);

    void onClickUnblock(String arg1);

    @Override  // Jd.l
    void onSuspendProfile(OtablePostComment arg1);

    @Override  // Jd.l
    void onUnsuspendProfile(OtablePostComment arg1);

    void showEmoticonInfo(EmoticonViewParam arg1);
}

