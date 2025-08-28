package net.daum.android.cafe.model;

import java.io.Serializable;
import net.daum.android.cafe.model.sticker.StickerItem;
import net.daum.android.cafe.util.z;

public class WriteCommentEntity implements Serializable {
    private String content;
    private String dataid;
    private int feedbackseq;
    private String fldid;
    private String grpcode;
    private boolean hiddenyn;
    private String imgurl;
    private boolean isGifImage;
    private boolean isSticker;
    private String mentionNickname;
    private int parseq;
    private int seq;
    private StickerItem stickerItem;

    public WriteCommentEntity() {
        super();
    }

    public static WriteCommentEntity createEmpty(String s, String s1, String s2, int v) {
        WriteCommentEntity writeCommentEntity0 = new WriteCommentEntity();
        writeCommentEntity0.grpcode = s;
        writeCommentEntity0.fldid = s1;
        writeCommentEntity0.dataid = s2;
        writeCommentEntity0.setHiddenyn(false);
        writeCommentEntity0.imgurl = "";
        writeCommentEntity0.setSeq(v);
        return writeCommentEntity0;
    }

    public String getContent() {
        return this.content;
    }

    public String getDataid() {
        return this.dataid;
    }

    public String getEntityLog() {
        String s = this.grpcode;
        String s1 = this.fldid;
        String s2 = this.dataid;
        Integer integer0 = this.parseq;
        Integer integer1 = this.seq;
        String s3 = this.content;
        Boolean boolean0 = Boolean.valueOf(this.hiddenyn);
        String s4 = this.imgurl;
        Integer integer2 = this.feedbackseq;
        Boolean boolean1 = Boolean.valueOf(this.isSticker);
        Boolean boolean2 = Boolean.valueOf(this.isGifImage);
        return z.isEmpty(this.mentionNickname) ? String.format("WriteCommentEntity(%s|%s|%s|%d|%d|%s|%b|%s|%d|%b|%b|%s)", s, s1, s2, integer0, integer1, s3, boolean0, s4, integer2, boolean1, boolean2, "") : String.format("WriteCommentEntity(%s|%s|%s|%d|%d|%s|%b|%s|%d|%b|%b|%s)", s, s1, s2, integer0, integer1, s3, boolean0, s4, integer2, boolean1, boolean2, this.mentionNickname);
    }

    public int getFeedbackseq() {
        return this.feedbackseq;
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getImgurl() {
        return this.imgurl;
    }

    public String getMentionNickname() {
        return this.mentionNickname;
    }

    public int getParseq() {
        return this.parseq;
    }

    public int getSeq() {
        return this.seq;
    }

    public StickerItem getStickerItem() {
        return this.stickerItem;
    }

    public boolean isGifImage() {
        return this.isGifImage;
    }

    public boolean isHiddenyn() {
        return this.hiddenyn;
    }

    public boolean isSticker() {
        return this.isSticker;
    }

    public void setContent(String s) {
        this.content = s;
    }

    public void setDataid(String s) {
        this.dataid = s;
    }

    public void setFeedbackseq(int v) {
        this.feedbackseq = v;
    }

    public void setFldid(String s) {
        this.fldid = s;
    }

    public void setGrpcode(String s) {
        this.grpcode = s;
    }

    public void setHiddenyn(boolean z) {
        this.hiddenyn = z;
    }

    public void setImgurl(String s) {
        this.imgurl = s;
    }

    public void setIsGifImage(boolean z) {
        this.isGifImage = z;
    }

    public void setMentionNickname(String s) {
        this.mentionNickname = s;
    }

    public void setParseq(int v) {
        this.parseq = v;
    }

    public void setSeq(int v) {
        this.seq = v;
    }

    public void setSticker(boolean z) {
        this.isSticker = z;
    }

    public void setStickerItem(StickerItem stickerItem0) {
        this.stickerItem = stickerItem0;
    }
}

