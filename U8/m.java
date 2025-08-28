package U8;

import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.SpamReportInfo;

public interface m {
    void clickCommentEditForm(Comment arg1);

    void clickCommentReplyForm(Comment arg1);

    Article getArticle();

    SpamReportInfo getSpamInfo();

    void goUserProfile(Comment arg1);

    void onClickBlockMember(Comment arg1);

    void onClickDelete(Comment arg1);

    void onClickSpam(Comment arg1);
}

