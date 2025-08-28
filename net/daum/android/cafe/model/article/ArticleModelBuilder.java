package net.daum.android.cafe.model.article;

import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleInfo;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Comments;

public class ArticleModelBuilder {
    public ArticleModelBuilder() {
        super();
    }

    public static Article createArticle(Comments comments0) {
        int v = comments0.getResultCode();
        comments0.article.setResultCode(v);
        comments0.article.setResultMessage(comments0.getResultMessage());
        comments0.article.setMode("C");
        comments0.article.setBoard(comments0.getBoard());
        comments0.article.setCafeInfo(comments0.getCafeInfo());
        comments0.article.setMember(comments0.getMember());
        comments0.article.setPreFldid(comments0.article.getFldid());
        comments0.article.setNextFldid(comments0.article.getFldid());
        comments0.article.setComment(comments0.getComment());
        comments0.article.setCommentCount(comments0.totalSize);
        Long long0 = comments0.getFirstCmtDepthLong();
        comments0.article.setLatestCmtdataid(long0);
        return comments0.article;
    }

    public static Article createMemoArticle(String s, String s1, String s2) {
        CafeInfo cafeInfo0 = new CafeInfo();
        cafeInfo0.setGrpcode(s);
        Board board0 = new Board();
        board0.setBoardType("C");
        Article article0 = new Article();
        article0.setCafeInfo(cafeInfo0);
        article0.setBoard(board0);
        article0.setFldid(s1);
        article0.setDataid(Integer.parseInt(s2));
        article0.setMode("C");
        return article0;
    }

    public static Article createMemoArticle(ArticleInfo articleInfo0) {
        return ArticleModelBuilder.createMemoArticle(articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid());
    }
}

