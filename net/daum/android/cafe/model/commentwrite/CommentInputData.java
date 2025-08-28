package net.daum.android.cafe.model.commentwrite;

import Pb.d;
import androidx.compose.ui.contentcapture.a;
import java.net.URLEncoder;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.article.CommentEntityMeta;
import net.daum.android.cafe.model.article.CommentEntityMetaType;

public class CommentInputData {
    private String attachUrl;
    private CommentEntityMeta commentEntityMeta;
    private String content;
    private Comment originalComment;
    private boolean secret;

    public CommentInputData(CommentEntityMeta commentEntityMeta0) {
        super();
        this.commentEntityMeta = commentEntityMeta0;
    }

    public CommentInputData(CommentEntityMeta commentEntityMeta0, Comment comment0) {
        super();
        this.commentEntityMeta = commentEntityMeta0;
        this.originalComment = comment0;
        this.content = comment0.getContent();
        this.attachUrl = this.getAttachUrl(comment0);
    }

    // 去混淆评级： 低(20)
    private String getAttachUrl(Comment comment0) {
        return d.isEmoticonUrl(comment0.getFileKey()) ? comment0.getFileKey() : comment0.getDownUrl();
    }

    public String getAttachUrl() {
        return this.attachUrl;
    }

    public CommentEntityMetaType getCommentType() {
        return this.commentEntityMeta.getType();
    }

    public String getContent() {
        return this.content;
    }

    public String getDataid() {
        return this.commentEntityMeta.getDataidString();
    }

    public String getEncodedContent() {
        return URLEncoder.encode(this.content);
    }

    public String getFeatureId() {
        return a.D("DaumCafe.", this.commentEntityMeta.getGrpid());
    }

    // 去混淆评级： 低(20)
    public String getFeedbackseq() {
        return this.originalComment == null || !this.hasParentComment() || this.isNickcoverComment() ? "" : String.valueOf(this.originalComment.seq);
    }

    public String getFldid() {
        return this.commentEntityMeta.getFldid();
    }

    public String getGrpId() {
        return this.commentEntityMeta.getGrpid();
    }

    public String getGrpcode() {
        return this.commentEntityMeta.getGrpcode();
    }

    // 去混淆评级： 低(20)
    public String getMentionName() {
        return !this.isReply() || this.isNickcoverComment() ? "" : this.originalComment.username;
    }

    public String getParseq() {
        if(this.originalComment == null) {
            return "";
        }
        return this.hasParentComment() ? String.valueOf(this.originalComment.parseq) : String.valueOf(this.originalComment.seq);
    }

    public int getSeq() {
        return this.originalComment == null ? 0 : this.originalComment.seq;
    }

    public String getSeqString() {
        return this.originalComment == null ? "" : String.valueOf(this.originalComment.seq);
    }

    private boolean hasParentComment() {
        return this.originalComment.parseq > 0;
    }

    public boolean isEdit() {
        return this.commentEntityMeta.getType() == CommentEntityMetaType.EDIT;
    }

    // 去混淆评级： 低(20)
    public String isHiddenyn() {
        return this.secret ? "Y" : "N";
    }

    public boolean isNickcoverComment() {
        return this.originalComment != null && this.originalComment.getNickcover();
    }

    // 去混淆评级： 低(20)
    public boolean isOnlyMovieAttachedComment() {
        return this.originalComment.addfiles.isHasMovie() && !this.originalComment.addfiles.isHasImage();
    }

    public boolean isReply() {
        return this.commentEntityMeta.getType() == CommentEntityMetaType.REPLY;
    }

    public boolean isSecret() {
        return this.secret;
    }

    public boolean isSecretComment() {
        return this.originalComment != null && this.originalComment.getHidden();
    }

    public boolean isWrite() {
        return this.commentEntityMeta.getType() == CommentEntityMetaType.WRITE;
    }

    public void setAttachUrl(String s) {
        this.attachUrl = s;
    }

    public void setContent(String s) {
        this.content = s;
    }

    public void setSecret(boolean z) {
        this.secret = z;
    }
}

