package net.daum.android.cafe.model.write;

import com.google.gson.JsonSyntaxException;
import com.google.gson.d;
import java.io.Serializable;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.model.LinkInfo;

public class WritableLink implements Serializable, WritableData {
    private LinkInfo linkInfo;

    public WritableLink(String s) {
        super();
        try {
            this.linkInfo = (LinkInfo)new d().fromJson(s, LinkInfo.class);
        }
        catch(JsonSyntaxException unused_ex) {
            this.linkInfo = new LinkInfo();
        }
    }

    public WritableLink(LinkInfo linkInfo0) {
        super();
        this.linkInfo = linkInfo0;
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public void convertDataForTempWrite() {
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public String getArticleContent() {
        return "<p class=\"cafe-editor-link\"><a href=\"" + this.getUrl() + "\" data-title=\"" + this.getTitle() + "\" data-description=\"" + this.getDescription() + "\" data-siteName=\"" + this.getSiteName() + "\" data-imageUrl=\"" + this.getImageUrl() + "\" data-videoUrl=\"" + this.getVideoUrl() + "\">" + this.getUrl() + "</a></p>";
    }

    public String getDescription() {
        return this.linkInfo.getDescription();
    }

    private String getImageUrl() {
        return this.linkInfo.getImageUrl();
    }

    private String getSiteName() {
        return this.linkInfo.getSiteName();
    }

    public String getThumbUrl() {
        return this.linkInfo.getThumbUrl();
    }

    public String getTitle() {
        return this.linkInfo.getTitle();
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public WriteContentType getType() {
        return WriteContentType.LINK;
    }

    public String getUrl() {
        return this.linkInfo.getUrl();
    }

    private String getVideoUrl() {
        return this.linkInfo.getVideoUrl();
    }
}

