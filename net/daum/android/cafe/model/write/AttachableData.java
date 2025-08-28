package net.daum.android.cafe.model.write;

import java.io.Serializable;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.util.z;

public abstract class AttachableData implements Serializable, WritableData {
    protected final String originalUri;
    String uploadedName;
    long uploadedSize;
    protected String uploadedUri;

    public AttachableData(String s) {
        super();
        this.originalUri = s;
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public void convertDataForTempWrite() {
    }

    public String getOriginalUri() {
        return this.originalUri;
    }

    public String getUploadedName() {
        return this.uploadedName;
    }

    public long getUploadedSize() {
        return this.uploadedSize;
    }

    public String getUploadedUri() {
        return this.uploadedUri;
    }

    // 去混淆评级： 低(20)
    public boolean isAlreadyUpload() {
        return z.isNotEmpty(this.originalUri) && (this.uploadedUri != null && z.isMatchFind("https?://", this.uploadedUri.toLowerCase()).booleanValue());
    }

    public boolean isFile() {
        return this.getType() == WriteContentType.FILE;
    }

    public boolean isImage() {
        return this.getType() == WriteContentType.IMAGE;
    }

    public boolean isVideo() {
        return this.getType() == WriteContentType.MOVIE;
    }

    public void setUploadedName(String s) {
        this.uploadedName = s;
    }

    public void setUploadedSize(long v) {
        this.uploadedSize = v;
    }

    public void setUploadedUri(String s) {
        this.uploadedUri = s;
    }
}

