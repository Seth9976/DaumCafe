package net.daum.android.cafe.model.article;

import net.daum.android.cafe.model.Comment;

public class CommentRenderModel {
    static class AttachedImage {
        private String filekey;
        private String mimetype;
        private boolean sticker;
        private String url;

        public AttachedImage(String s, boolean z, String s1, String s2) {
            super();
            this.mimetype = s;
            this.sticker = z;
            this.url = s1;
            this.filekey = s2;
        }
    }

    static class AttachedMovie {
        private String serviceType;
        private String thumbnailUrl;
        private String videoKey;

        public AttachedMovie(String s, String s1, String s2) {
            super();
            this.serviceType = s;
            this.videoKey = s1;
            this.thumbnailUrl = s2;
        }
    }

    static class MentionedUser {
        private String nickname;

        public MentionedUser(String s) {
            super();
            this.nickname = s;
        }
    }

    private boolean anonymous;
    private boolean articleOwner;
    private AttachedImage attachedImage;
    private AttachedMovie attachedMovie;
    private String content;
    private boolean hidden;
    private boolean isBlocking;
    private MentionedUser mentionedUser;
    private boolean mine;
    private boolean newly;
    private int parSeq;
    private boolean readable;
    private String regdttm;
    private int seq;
    private String viewRegdttm;
    private String writerNickname;
    private String writerProfileImg;

    public CommentRenderModel(Comment comment0, String s, boolean z) {
        super();
        this.seq = comment0.seq;
        this.parSeq = comment0.parseq;
        this.writerProfileImg = comment0.userProfileImg;
        this.regdttm = String.valueOf(comment0.regDateTime);
        this.content = comment0.getContent();
        this.viewRegdttm = comment0.getFormattedDate();
        this.writerNickname = comment0.username;
        this.hidden = comment0.getHidden();
        this.newly = comment0.getNew();
        this.mine = s.equals(comment0.userid);
        this.articleOwner = comment0.getArticleOwner();
        this.readable = comment0.getReadable();
        this.anonymous = z;
        this.isBlocking = comment0.isBlocked(z);
        this.mentionedUser = new MentionedUser(comment0.mentionNickname);
        if(comment0.hasImage()) {
            this.attachedImage = new AttachedImage(comment0.getAttachedItem().getMimetype(), comment0.getAttachedItem().isSticker(), comment0.getAttachedItem().getDownurl(), comment0.getAttachedItem().getFilekey());
            return;
        }
        if(comment0.hasMovie()) {
            this.attachedMovie = new AttachedMovie(comment0.getAttachedItem().getMovieType(), comment0.getAttachedItem().getFilekey(), comment0.getAttachedItem().getDownurl());
        }
    }
}

