package Fd;

import Dd.b;
import Dd.c;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.commentwrite.CommentInputData;

public interface e {
    void cancelAttachImage();

    void clear();

    void destroy();

    void display(boolean arg1);

    void emoticonAttachLog(String arg1);

    void fold();

    void hideKeyboard();

    boolean isContentNotEmpty();

    boolean isSameReplyTargetComment(CommentInputData arg1);

    boolean isShowing();

    void openBrowser(String arg1);

    void removeTempFiles(String arg1);

    void setActionListener(c arg1);

    void setAttachImage(String arg1);

    void setBoard(Board arg1);

    void setCommentWriteViewStateListener(b arg1);

    void setDefaultState(CommentInputData arg1, boolean arg2);

    void setSubmitProgress(boolean arg1);

    void showAlertMessage(int arg1);

    void showKeyboard(boolean arg1);

    void showToast(int arg1);

    void showToast(String arg1);
}

