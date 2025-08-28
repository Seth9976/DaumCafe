package net.daum.android.cafe.model.write;

import B.e;
import android.net.Uri;
import androidx.compose.animation.j0;
import java.io.Serializable;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.model.Addfiles.Moviedata;
import net.daum.android.cafe.util.z;

public class AttachableVideo extends AttachableData implements Serializable {
    private static final String VIDEO_FARM_PATTERN = "https://videofarm.daum.net/controller/video/viewer/Video.html?vid=%s&play_loc=daum_cafe";
    private boolean allowShare;
    private final long duration;
    private long fileSize;
    private String thumbnailPath;
    private String uploadHost;
    private String uploadedThumbPath;
    private String vid;

    public AttachableVideo(String s, String s1, long v, long v1) {
        super(s);
        this.uploadHost = "";
        this.thumbnailPath = s1;
        this.fileSize = v;
        this.duration = v1;
    }

    public AttachableVideo(Moviedata addfiles$Moviedata0) {
        super(e.o("https://videofarm.daum.net/controller/video/viewer/Video.html?vid=", addfiles$Moviedata0.getMoviekey(), "&play_loc=daum_cafe"));
        this.fileSize = -1L;
        this.uploadHost = "";
        this.uploadedUri = this.originalUri;
        this.uploadedThumbPath = addfiles$Moviedata0.getImgurl();
        this.thumbnailPath = addfiles$Moviedata0.getImgurl();
        this.duration = Long.parseLong(addfiles$Moviedata0.getPlaytime());
        this.vid = addfiles$Moviedata0.getMoviekey();
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public String getArticleContent() {
        StringBuilder stringBuilder0 = new StringBuilder("<p><img class=\"txc-movie\" src=\"");
        stringBuilder0.append(this.makeKakaoTvThumbnail());
        stringBuilder0.append("&scode=kakaotv&mode=watermark&wm_id=kakaotv_7\" moviekey=\"");
        return j0.r(stringBuilder0, this.vid, "\" type=\"vi\" /></p>");
    }

    public long getDuration() {
        return this.duration;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public String getThumbnailPath() {
        return this.thumbnailPath;
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public WriteContentType getType() {
        return WriteContentType.MOVIE;
    }

    public String getUploadHost() {
        return this.uploadHost;
    }

    public String getUploadedOrgThumbPath() {
        return c.getOrgImagePath(this.uploadedThumbPath);
    }

    public String getVid() {
        return this.vid;
    }

    public boolean isAllowShare() {
        return this.allowShare;
    }

    private String makeKakaoTvThumbnail() {
        if(z.isMatchFind("https?://t1.daumcdn.net/thumb/", this.uploadedThumbPath).booleanValue()) {
            return this.uploadedThumbPath;
        }
        return z.isMatchFind("https?://i1.daumcdn.net/svc/image/U03/tvpot_thumb/", this.uploadedThumbPath).booleanValue() ? this.uploadedThumbPath : "https://t1.daumcdn.net/thumb/S640x360/?fname=" + Uri.encode(this.uploadedThumbPath);
    }

    public void setAllowShare(boolean z) {
        this.allowShare = z;
    }

    public void setUploadHost(String s) {
        this.uploadHost = s;
    }

    public void setUploadedThumbPath(String s) {
        this.uploadedThumbPath = s;
    }

    public void setVid(String s) {
        this.vid = s;
    }
}

