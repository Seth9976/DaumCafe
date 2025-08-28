package W9;

import com.kakao.emoticon.model.EmoticonViewParam;
import net.daum.android.cafe.model.Comment;

public interface a {
    void foldKeyboard();

    void onAttachImageClick(Comment arg1);

    void onCommentsItemClick(Comment arg1, int arg2);

    void onProfileClick(Comment arg1);

    void onUnblockClick(Comment arg1);

    void showEmoticonInfo(EmoticonViewParam arg1);
}

