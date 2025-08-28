package net.daum.android.cafe.model.bookmark;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Bookmark implements Serializable {
    private String cafeName;
    private boolean deleted;
    private Long id;
    private String nickname;
    private String permLink;
    private long regDttm;
    private List tags;
    private String thumbnail;
    private String title;

    public Bookmark() {
        super();
        this.id = 0L;
        this.tags = new ArrayList();
        this.deleted = false;
    }

    public void addTagBookmark(TagBookmark tagBookmark0) {
        this.tags.add(tagBookmark0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Bookmark && this.id.equals(((Bookmark)object0).id) && ((Bookmark)object0).tags == this.tags && ((Bookmark)object0).regDttm == this.regDttm;
    }

    public String getCafeName() {
        return this.cafeName;
    }

    public Long getId() {
        return this.id;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getPermLink() {
        return this.permLink;
    }

    public long getRegDttm() {
        return this.regDttm;
    }

    public List getTags() {
        return this.tags;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isDeleted() {
        return this.deleted;
    }

    public boolean isExistTag(TagBookmark tagBookmark0) {
        boolean z = false;
        for(Object object0: this.tags) {
            z = tagBookmark0.getTagString().equals(((TagBookmark)object0).getTagString());
            if(z) {
                break;
            }
        }
        return z;
    }

    public void removeTagBookmark(TagBookmark tagBookmark0) {
        if(tagBookmark0 == null) {
            return;
        }
        for(Object object0: this.tags) {
            TagBookmark tagBookmark1 = (TagBookmark)object0;
            if(tagBookmark0.getTagString().equals(tagBookmark1.getTagString())) {
                this.tags.remove(tagBookmark1);
                return;
            }
            if(false) {
                break;
            }
        }
    }

    public void setTags(List list0) {
        this.tags = list0;
    }
}

