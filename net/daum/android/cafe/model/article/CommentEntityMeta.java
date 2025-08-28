package net.daum.android.cafe.model.article;

import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.util.p;

public class CommentEntityMeta {
    private String bbsDepth;
    private String boardType;
    private int dataid;
    private String fldid;
    private String grpcode;
    private String grpid;
    private CommentEntityMetaType type;

    public CommentEntityMeta(String s, String s1, String s2, int v, String s3, String s4) {
        super();
        this.type = CommentEntityMetaType.WRITE;
        this.grpid = s;
        this.grpcode = s1;
        this.fldid = s2;
        this.dataid = v;
        this.boardType = s3;
        this.bbsDepth = s4;
    }

    public static CommentEntityMeta fromComments(Comments comments0, CommentEntityMetaType commentEntityMetaType0) {
        return new CommentEntityMeta(comments0.getCafeInfo().getGrpid(), comments0.getCafeInfo().getGrpcode(), comments0.article.getFldid(), comments0.article.getDataid(), comments0.getBoard().getBoardType(), comments0.article.getBbsdepth()).setType(commentEntityMetaType0);
    }

    public String getBbsDepth() {
        return this.bbsDepth;
    }

    public String getBoardType() {
        return this.boardType;
    }

    public int getDataid() {
        return this.dataid;
    }

    public String getDataidString() {
        return String.valueOf(this.dataid);
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getGrpid() {
        return this.grpid;
    }

    public CommentEntityMetaType getType() {
        return this.type;
    }

    public boolean isMemo() {
        return p.isMemo(this.boardType);
    }

    public CommentEntityMeta setType(CommentEntityMetaType commentEntityMetaType0) {
        this.type = commentEntityMetaType0;
        return this;
    }
}

