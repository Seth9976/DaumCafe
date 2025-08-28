package net.daum.android.cafe.model.write;

import androidx.compose.animation.j0;
import java.io.Serializable;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.util.Z;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;

public class AttachableImage extends AttachableData implements Serializable {
    public static class AttachImageInfo implements Serializable {
        final int imageHeight;
        final int imageWidth;
        final int scaledHeight;
        final int scaledWidth;

        public AttachImageInfo(int v, int v1, int v2, int v3) {
            super();
            this.imageWidth = v;
            this.imageHeight = v1;
            this.scaledWidth = v2;
            this.scaledHeight = v3;
        }
    }

    private AttachImageInfo attachImageInfo;
    private long imageSize;
    private boolean isArticleTemplateImage;
    private final boolean isGifImage;
    private String link;
    private int resizeType;
    private String workedPath;

    public AttachableImage(String s, long v, String s1) {
        this(s, v, s1, "");
    }

    public AttachableImage(String s, long v, String s1, String s2) {
        super(s);
        this.resizeType = -1;
        this.uploadedUri = this.getUploadedUriWhenWorkedPathHasHttp(s);
        this.workedPath = s;
        this.imageSize = v;
        this.isGifImage = this.isGifImage(s1);
        this.attachImageInfo = null;
        this.link = s2;
    }

    public AttachableImage(String s, String s1, long v) {
        this(s, s1, v, null);
    }

    public AttachableImage(String s, String s1, long v, String s2) {
        super(s);
        this.resizeType = -1;
        this.workedPath = s1;
        this.imageSize = v;
        this.isGifImage = this.isGifImage(s2);
        this.attachImageInfo = AttachableImage.createInfo(s1);
    }

    public AttachableImage(String s, String s1, long v, boolean z) {
        super(s);
        this.resizeType = -1;
        this.workedPath = s1;
        this.imageSize = v;
        this.isGifImage = z;
        this.attachImageInfo = AttachableImage.createInfo(s);
    }

    public AttachableImage(ImageInfo imageInfo0) {
        this(imageInfo0.getImageUrl(), 0L, null, imageInfo0.getLink());
    }

    public AttachableImage(ImageInfo imageInfo0, int v, String s) {
        this(imageInfo0.getImageUrl(), ((long)v), s, imageInfo0.getLink());
    }

    public AttachableImage(ImageInfo imageInfo0, boolean z) {
        this(imageInfo0.getImageUrl(), 0L, null, imageInfo0.getLink());
        this.isArticleTemplateImage = z;
    }

    @Override  // net.daum.android.cafe.model.write.AttachableData
    public void convertDataForTempWrite() {
        if(z.isEmpty(this.workedPath)) {
            return;
        }
        if(V.isCacheDir(this.workedPath)) {
            this.workedPath = V.copyToPrivatePath(this.workedPath);
        }
    }

    public static AttachImageInfo createInfo(int v, int v1) {
        int v2 = z0.getScreenWidth() - z0.getPx(15) * 2;
        return v == 0 ? new AttachImageInfo(0, v1, v2, 0) : new AttachImageInfo(v, v1, v2, v2 * v1 / v);
    }

    public static AttachImageInfo createInfo(String s) {
        if(s != null && !s.isEmpty()) {
            int[] arr_v = Z.getSize(s);
            return arr_v == null ? null : AttachableImage.createInfo(arr_v[0], arr_v[1]);
        }
        return null;
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public String getArticleContent() {
        if(z.isNotEmpty(this.link)) {
            StringBuilder stringBuilder0 = new StringBuilder("<p><a href=\'");
            stringBuilder0.append(this.link);
            stringBuilder0.append("\'><img src=\'");
            return j0.r(stringBuilder0, this.uploadedUri, "\' class=\"txc-image\" /></a></p>");
        }
        return j0.r(new StringBuilder("<p><img src=\'"), this.uploadedUri, "\' class=\"txc-image\" /></p>");
    }

    public AttachImageInfo getAttachImageInfo() {
        return this.attachImageInfo;
    }

    public String getImageInfo() {
        return this.attachImageInfo == null ? "" : this.attachImageInfo.imageWidth + " x " + this.attachImageInfo.imageHeight;
    }

    public long getImageSize() {
        return this.imageSize;
    }

    public int getResizeType() {
        return this.resizeType;
    }

    public int getScaledHeight() {
        return this.attachImageInfo == null ? 0 : this.attachImageInfo.scaledHeight;
    }

    public int getScaledWidth() {
        return this.attachImageInfo == null ? 0 : this.attachImageInfo.scaledWidth;
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public WriteContentType getType() {
        return WriteContentType.IMAGE;
    }

    // 去混淆评级： 低(20)
    private String getUploadedUriWhenWorkedPathHasHttp(String s) {
        return z.isMatchFind("https?://", s).booleanValue() ? s : "";
    }

    public String getWorkedPath() {
        return this.workedPath;
    }

    public boolean hasLink() {
        return z.isNotEmpty(this.link);
    }

    @Override  // net.daum.android.cafe.model.write.AttachableData
    public boolean isAlreadyUpload() {
        return super.isAlreadyUpload() || this.workedPath.indexOf("noimage") > -1;
    }

    public boolean isArticleTemplateImage() {
        return this.isArticleTemplateImage;
    }

    private boolean isGifImage(String s) {
        return s != null && s.contains("gif");
    }

    public boolean isGifImage() {
        return this.isGifImage;
    }

    public void setAttachImageInfo(AttachImageInfo attachableImage$AttachImageInfo0) {
        this.attachImageInfo = attachableImage$AttachImageInfo0;
    }

    public void setLink(String s) {
        this.link = s;
    }

    public void setResizeType(int v) {
        this.resizeType = v;
    }

    public void setWorkedPathAndSize(String s, long v) {
        this.workedPath = s;
        this.imageSize = v;
        this.attachImageInfo = AttachableImage.createInfo(s);
    }
}

