package Q9;

import com.kakao.emoticon.model.EmoticonViewParam;
import net.daum.android.cafe.model.Comment;

public interface a {
    void foldKeyboard();

    void onClickAttachImage(Comment arg1);

    void onClickAttachMovie(Comment arg1);

    void onClickMenu(Comment arg1);

    void onClickProfile(Comment arg1);

    void showEmoticonInfo(EmoticonViewParam arg1);
}

