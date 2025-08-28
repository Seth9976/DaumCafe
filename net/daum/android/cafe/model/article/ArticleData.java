package net.daum.android.cafe.model.article;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Comments;

public class ArticleData {
    private Article article;
    private Stack articleMetaStack;
    private ArticlePageInfo articlePageInfo;
    private int commentCount;
    private List comments;
    private Comments memoComments;

    public ArticleData(ArticlePageInfo articlePageInfo0) {
        super();
        this.articleMetaStack = new Stack();
        this.articlePageInfo = articlePageInfo0;
    }

    private void createArticlePageInfo() {
        this.articlePageInfo.init();
        int v = this.articlePageInfo.getCurrentArticleMeta().getRownum();
        this.articlePageInfo.setCurrentArticleMeta(new ArticleMeta(this.article).setSearchCtx(v, this.article.getSearchCtx()));
        int v1 = 19;
        if(this.article.getNextArticle() != null) {
            this.articlePageInfo.setNextArticleMeta(new ArticleMeta(this.article.getNextArticle()).setSearchCtx((v == 19 ? 0 : v + 1), this.article.getNextArticle().getSearchCtx()));
        }
        if(this.article.getPreviousArticle() != null) {
            ArticlePageInfo articlePageInfo0 = this.articlePageInfo;
            ArticleMeta articleMeta0 = new ArticleMeta(this.article.getPreviousArticle());
            if(v != 0) {
                v1 = v - 1;
            }
            articlePageInfo0.setPrevArticleMeta(articleMeta0.setSearchCtx(v1, this.article.getPreviousArticle().getSearchCtx()));
        }
    }

    private void createMemoArticlePageInfo(String s, String s1, String s2, String s3, String s4) {
        this.articlePageInfo = new ArticlePageInfo(new ArticleMeta(s, s1, s2).setCurrentBoardType("C"));
        if(this.article.isExistNextArticle()) {
            this.articlePageInfo.setNextArticleMeta(new ArticleMeta(s, s1, s3).setCurrentBoardType("C"));
        }
        if(this.article.isExistPreArticle()) {
            this.articlePageInfo.setPrevArticleMeta(new ArticleMeta(s, s1, s4).setCurrentBoardType("C"));
        }
    }

    private void deleteComment(int v) {
        int v1 = this.getTargetIndex(v);
        if(v1 > -1) {
            this.comments.remove(v1);
        }
    }

    public void deleteComment(Comment comment0) {
        if(comment0.parseq == 0 && this.hasChild(comment0.seq)) {
            this.replaceComment(comment0);
            return;
        }
        int v = this.getParSeq(comment0.seq);
        this.deleteComment(comment0.seq);
        --this.commentCount;
        this.deleteIfRemovedParentAndNoChild(v);
    }

    private void deleteIfRemovedParentAndNoChild(int v) {
        Comment comment0 = this.getCommentAt(v);
        if(comment0 != null && comment0.isDeleted() && !this.hasChild(v)) {
            this.deleteComment(v);
            --this.commentCount;
        }
        if(this.commentCount < 0) {
            this.commentCount = 0;
        }
    }

    public Article getArticle() {
        return this.article;
    }

    public ArticlePageInfo getArticlePageInfo() {
        return this.articlePageInfo;
    }

    // 去混淆评级： 低(20)
    public Comment getComment(int v) {
        return this.isInvalidComment(v) ? null : ((Comment)this.comments.get(v));
    }

    public Comment getComment(String s) {
        if(this.comments != null && !s.isEmpty()) {
            int v = Integer.parseInt(s);
            for(Object object0: this.comments) {
                Comment comment0 = (Comment)object0;
                if(comment0.seq == v) {
                    return comment0;
                }
                if(false) {
                    break;
                }
            }
        }
        return null;
    }

    private Comment getCommentAt(int v) {
        int v1 = this.getTargetIndex(v);
        return v1 >= 0 ? ((Comment)this.comments.get(v1)) : null;
    }

    public int getCommentCount() {
        return this.commentCount;
    }

    public String getCommentDataString() {
        return this.article == null ? "" : new CommentData(this.commentCount, this.comments, this.article.getMember().getUserid(), this.article.getBoard().isAnonymous()).getJsonString();
    }

    public CommentEntityMeta getCommentEntityMeta() {
        return new CommentEntityMeta(this.article.getCafeInfo().getGrpid(), this.article.getGrpcode(), this.article.getFldid(), this.article.getDataid(), this.article.getBoard().getBoardType(), this.article.getBbsdepth());
    }

    public List getComments() {
        List list0 = this.comments;
        return list0 == null ? new ArrayList() : list0;
    }

    public String getHtmlArticleContent() {
        return this.article.getHtmlArticleContent();
    }

    public Comments getMemoComments() {
        Comments comments0 = this.memoComments;
        int v = this.commentCount;
        if(comments0.totalSize != v) {
            comments0.totalSize = v;
        }
        return comments0;
    }

    private int getParSeq(int v) {
        Comment comment0 = this.getCommentAt(v);
        return comment0 == null ? -1 : comment0.parseq;
    }

    private int getTargetIndex(int v) {
        for(int v1 = 0; v1 < this.comments.size(); ++v1) {
            if(((Comment)this.comments.get(v1)).seq == v) {
                return v1;
            }
        }
        return -1;
    }

    private boolean hasChild(int v) {
        for(int v1 = 0; v1 < this.comments.size(); ++v1) {
            if(((Comment)this.comments.get(v1)).parseq == v) {
                return true;
            }
        }
        return false;
    }

    private boolean isInvalidComment(int v) {
        return this.comments == null || this.comments.size() <= v;
    }

    public boolean isNotEmptyStack() {
        return !this.articleMetaStack.empty();
    }

    public ArticleMeta popArticleMeta() {
        return (ArticleMeta)this.articleMetaStack.pop();
    }

    public void pushArticleMeta() {
        this.articleMetaStack.push(this.getArticlePageInfo().getCurrentArticleMeta());
    }

    private void replaceComment(Comment comment0) {
        int v = this.getTargetIndex(comment0.seq);
        Comment comment1 = (Comment)this.comments.get(v);
        comment1.setContent(comment0.getContent());
        comment1.username = comment0.username;
        comment1.userid = comment0.userid;
        comment1.userProfileImg = comment0.userProfileImg;
        comment1.setDownUrl(comment0.getDownUrl());
        comment1.seq = comment0.seq;
        comment1.parseq = comment0.parseq;
        comment1.setVldstatus("1");
        this.comments.set(v, comment1);
    }

    public void setArticle(Article article0) {
        this.article = article0;
        this.comments = article0.getComment();
        this.commentCount = article0.getCommentCount();
        this.createArticlePageInfo();
    }

    public void setComments(List list0, int v) {
        this.comments = list0;
        this.commentCount = v;
    }

    public void setMemoComments(Comments comments0) {
        this.article = ArticleModelBuilder.createArticle(comments0);
        this.commentCount = comments0.totalSize;
        this.comments = comments0.getComment();
        this.memoComments = comments0;
        this.createMemoArticlePageInfo(comments0.getCafeInfo().getGrpcode(), this.article.getFldid(), this.article.getDataidToString(), this.article.getNextDataidToString(), this.article.getPreDataidToString());
    }
}

