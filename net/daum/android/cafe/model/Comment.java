package net.daum.android.cafe.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.block.Block;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.z;
import r6.c;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u000F\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\b\u0017\u0018\u0000 O2\u00020\u0001:\u0001OB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u00107\u001A\u00020\u001AJ\u0006\u00108\u001A\u00020\u001AJ\u0006\u00109\u001A\u00020\u001AJ\u0006\u0010:\u001A\u00020\u001AJ\u0006\u0010;\u001A\u00020\u001AJ\u000E\u0010J\u001A\u00020\u001A2\u0006\u0010K\u001A\u00020\u001AJ\u000E\u0010L\u001A\u00020\u001A2\u0006\u0010K\u001A\u00020\u001AJ\u0006\u0010M\u001A\u00020\u0005R\u0012\u0010\u0004\u001A\u00020\u00058\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001A\u00020\u00058\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0002\n\u0000R\u001C\u0010\u0007\u001A\u0004\u0018\u00010\bX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\t\u0010\n\"\u0004\b\u000B\u0010\fR\u0014\u0010\r\u001A\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u000E\u001A\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u000F\u001A\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001A\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0002\n\u0000R\u001A\u0010\u0011\u001A\u00020\bX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\n\"\u0004\b\u0013\u0010\fR\u001C\u0010\u0014\u001A\u0004\u0018\u00010\bX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\fR\u0012\u0010\u0017\u001A\u00020\u00188\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u0019\u001A\u00020\u001A8\u0006@\u0006X\u0087\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001B\u0010\u001C\"\u0004\b\u001D\u0010\u001ER\u001A\u0010\u001F\u001A\u00020\u001AX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b \u0010\u001C\"\u0004\b!\u0010\u001ER$\u0010#\u001A\u00020\u001A2\u0006\u0010\"\u001A\u00020\u001A@DX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b$\u0010\u001C\"\u0004\b%\u0010\u001ER\u0014\u0010&\u001A\u00020\u001AX\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\u001CR\u0012\u0010(\u001A\u00020)8\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0002\n\u0000R\u0013\u0010*\u001A\u0004\u0018\u00010+\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0013\u0010.\u001A\u0004\u0018\u00010/8F\u00A2\u0006\u0006\u001A\u0004\b0\u00101R\u0011\u00102\u001A\u00020\u001A8F\u00A2\u0006\u0006\u001A\u0004\b2\u0010\u001CR\u0011\u00103\u001A\u00020\b8F\u00A2\u0006\u0006\u001A\u0004\b4\u0010\nR\u0011\u00105\u001A\u00020\u001A8F\u00A2\u0006\u0006\u001A\u0004\b5\u0010\u001CR\u0011\u00106\u001A\u00020\u001A8F\u00A2\u0006\u0006\u001A\u0004\b6\u0010\u001CR\u0013\u0010<\u001A\u0004\u0018\u00010\b8F\u00A2\u0006\u0006\u001A\u0004\b=\u0010\nR\u0011\u0010>\u001A\u00020\b8F\u00A2\u0006\u0006\u001A\u0004\b?\u0010\nR\u0011\u0010@\u001A\u00020\b8F\u00A2\u0006\u0006\u001A\u0004\bA\u0010\nR(\u0010C\u001A\u0004\u0018\u00010\b2\b\u0010B\u001A\u0004\u0018\u00010\b8F@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\bD\u0010\n\"\u0004\bE\u0010\fR\u0014\u0010F\u001A\u00020\u001A8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bF\u0010\u001CR\u001A\u0010G\u001A\u00020\u001AX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bH\u0010\u001C\"\u0004\bI\u0010\u001ER\u0011\u0010N\u001A\u00020\u001A8F\u00A2\u0006\u0006\u001A\u0004\bN\u0010\u001C\u00A8\u0006P"}, d2 = {"Lnet/daum/android/cafe/model/Comment;", "Ljava/io/Serializable;", "<init>", "()V", "seq", "", "parseq", "cmtdepth", "", "getCmtdepth", "()Ljava/lang/String;", "setCmtdepth", "(Ljava/lang/String;)V", "userid", "username", "userProfileImg", "mentionNickname", "content", "getContent", "setContent", "vldstatus", "getVldstatus", "setVldstatus", "regDateTime", "", "new", "", "getNew", "()Z", "setNew", "(Z)V", "hidden", "getHidden", "setHidden", "value", "readable", "getReadable", "setReadable", "articleOwner", "getArticleOwner", "addfiles", "Lnet/daum/android/cafe/model/Addfiles;", "block", "Lnet/daum/android/cafe/model/block/Block;", "getBlock", "()Lnet/daum/android/cafe/model/block/Block;", "attachedItem", "Lnet/daum/android/cafe/model/Addfiles$Addfile;", "getAttachedItem", "()Lnet/daum/android/cafe/model/Addfiles$Addfile;", "isReply", "formattedDate", "getFormattedDate", "isDeleted", "isInvalidated", "hasImage", "hasGifImage", "hasMovie", "hasSticker", "hasEmoticon", "fetchKey", "getFetchKey", "fileKey", "getFileKey", "movieType", "getMovieType", "url", "downUrl", "getDownUrl", "setDownUrl", "isAnonymous", "nickcover", "getNickcover", "setNickcover", "isBlocked", "isAnonymousBoard", "isBlockable", "getRelatedParentCommentId", "isMine", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public class Comment implements Serializable {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/model/Comment$Companion;", "", "<init>", "()V", "createRemovedComment", "Lnet/daum/android/cafe/model/Comment;", "seq", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Comment createRemovedComment(int v) {
            Comment comment0 = new Comment();
            comment0.setContent("삭제된 댓글입니다.");
            comment0.userProfileImg = "";
            comment0.username = "-";
            comment0.setDownUrl("");
            comment0.seq = v;
            comment0.parseq = 0;
            comment0.userid = "";
            return comment0;
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    public Addfiles addfiles;
    private final boolean articleOwner;
    private final Block block;
    private String cmtdepth;
    private String content;
    private boolean hidden;
    public String mentionNickname;
    @c(alternate = {"recent"}, value = "new")
    private boolean new;
    private boolean nickcover;
    public int parseq;
    private boolean readable;
    public long regDateTime;
    @c(alternate = {"cmtdataid"}, value = "seq")
    public int seq;
    public String userProfileImg;
    public String userid;
    public String username;
    private String vldstatus;

    static {
        Comment.Companion = new Companion(null);
        Comment.$stable = 8;
    }

    public Comment() {
        super();
        this.content = "";
        this.addfiles = new Addfiles();
    }

    public final boolean getArticleOwner() {
        return this.articleOwner;
    }

    public final Addfile getAttachedItem() {
        List list0 = this.addfiles.getAddfile();
        if(list0 == null) {
            return null;
        }
        return list0.isEmpty() ? null : ((Addfile)list0.get(0));
    }

    public final Block getBlock() {
        return this.block;
    }

    public final String getCmtdepth() {
        return this.cmtdepth;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDownUrl() {
        Addfile addfiles$Addfile0 = this.getAttachedItem();
        return addfiles$Addfile0 == null || !this.addfiles.isHasImage() && !this.addfiles.isHasMovie() ? "" : addfiles$Addfile0.getDownurl();
    }

    public final String getFetchKey() {
        return this.cmtdepth;
    }

    public final String getFileKey() {
        Addfile addfiles$Addfile0 = this.getAttachedItem();
        if(addfiles$Addfile0 != null && (this.addfiles.isHasMovie() || addfiles$Addfile0.isEmoticon())) {
            String s = addfiles$Addfile0.getFilekey();
            A.checkNotNullExpressionValue(s, "getFilekey(...)");
            return s;
        }
        return "";
    }

    public final String getFormattedDate() {
        String s = K.formatArticleList(this.regDateTime);
        A.checkNotNullExpressionValue(s, "formatArticleList(...)");
        return s;
    }

    public final boolean getHidden() {
        return this.hidden;
    }

    public final String getMovieType() {
        Addfile addfiles$Addfile0 = this.getAttachedItem();
        if(addfiles$Addfile0 != null && this.addfiles.isHasMovie()) {
            String s = addfiles$Addfile0.getMovieType();
            A.checkNotNullExpressionValue(s, "getMovieType(...)");
            return s;
        }
        return "";
    }

    public final boolean getNew() {
        return this.new;
    }

    public final boolean getNickcover() {
        return this.nickcover;
    }

    public final boolean getReadable() {
        return this.readable;
    }

    // 去混淆评级： 低(20)
    public final int getRelatedParentCommentId() {
        return this.isReply() ? this.parseq : this.seq;
    }

    public final String getVldstatus() {
        return this.vldstatus;
    }

    public final boolean hasEmoticon() {
        Addfile addfiles$Addfile0 = this.getAttachedItem();
        return addfiles$Addfile0 != null && addfiles$Addfile0.isEmoticon();
    }

    public final boolean hasGifImage() {
        Addfile addfiles$Addfile0 = this.getAttachedItem();
        return addfiles$Addfile0 != null && addfiles$Addfile0.isGifImage();
    }

    public final boolean hasImage() {
        return this.getAttachedItem() != null && this.addfiles.isHasImage();
    }

    public final boolean hasMovie() {
        return this.getAttachedItem() != null && this.addfiles.isHasMovie();
    }

    public final boolean hasSticker() {
        Addfile addfiles$Addfile0 = this.getAttachedItem();
        return addfiles$Addfile0 != null && addfiles$Addfile0.isSticker();
    }

    private final boolean isAnonymous() {
        return z.isEmpty(this.username);
    }

    // 去混淆评级： 低(20)
    public final boolean isBlockable(boolean z) {
        return !z && !this.isAnonymous() && this.block == null;
    }

    // 去混淆评级： 低(20)
    public final boolean isBlocked(boolean z) {
        return !z && !this.isAnonymous() && this.block != null;
    }

    public final boolean isDeleted() {
        return A.areEqual("1", this.vldstatus);
    }

    public final boolean isInvalidated() {
        return z.isNotEmpty(this.vldstatus);
    }

    public final boolean isMine() {
        return this.userid != null && this.userid.length() != 0 && A.areEqual(LoginFacade.INSTANCE.getUserId(), this.userid);
    }

    public final boolean isReply() {
        return this.parseq > 0;
    }

    public final void setCmtdepth(String s) {
        this.cmtdepth = s;
    }

    public final void setContent(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.content = s;
    }

    public final void setDownUrl(String s) {
        Addfiles addfiles0 = new Addfiles();
        if(z.isEmpty(s)) {
            addfiles0.setHasImage(false);
        }
        else {
            addfiles0.setHasImage(true);
            Addfile addfiles$Addfile0 = new Addfile();
            addfiles$Addfile0.setDownurl(s);
            addfiles0.getAddfile().add(addfiles$Addfile0);
        }
        this.addfiles = addfiles0;
    }

    public final void setHidden(boolean z) {
        this.hidden = z;
    }

    public final void setNew(boolean z) {
        this.new = z;
    }

    public final void setNickcover(boolean z) {
        this.nickcover = z;
    }

    public final void setReadable(boolean z) {
        this.readable = z;
    }

    public final void setVldstatus(String s) {
        this.vldstatus = s;
    }
}

