package net.daum.android.cafe.model.write;

import java.io.Serializable;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.util.z;

public class AttachableFile extends AttachableData implements Serializable {
    private final String extension;
    private final String fileName;
    private final long fileSize;
    private final String mimeType;

    public AttachableFile(String s, String s1, String s2, String s3, long v) {
        super(s);
        this.fileName = this.ellipsizeFileName(s1);
        this.mimeType = s2;
        this.extension = s3;
        this.fileSize = v;
    }

    public AttachableFile(Addfile addfiles$Addfile0) {
        super(addfiles$Addfile0.getDownurl());
        this.uploadedUri = this.originalUri;
        this.fileName = this.ellipsizeFileName(addfiles$Addfile0.getName());
        this.mimeType = addfiles$Addfile0.getMimetype();
        this.extension = V.getFileExtension(addfiles$Addfile0.getName());
        this.fileSize = (long)addfiles$Addfile0.getFilesize();
    }

    public AttachableFile(UploadFarmData uploadFarmData0) {
        super(uploadFarmData0.getAttachurl());
        this.uploadedUri = this.originalUri;
        this.fileName = this.ellipsizeFileName(uploadFarmData0.getFilename());
        this.mimeType = uploadFarmData0.getFilemime();
        this.extension = V.getFileExtension(uploadFarmData0.getFilename());
        this.fileSize = uploadFarmData0.getFilesize();
    }

    private String ellipsizeFileName(String s) {
        return z.getLengthUpperCase2Byte(s) <= 26 ? s : z.cutStringWithMiddleCustomEllipse(s, 16, 8);
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public String getArticleContent() {
        return "";
    }

    public String getExtension() {
        return this.extension;
    }

    public String getFileName() {
        return this.fileName;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public WriteContentType getType() {
        return WriteContentType.FILE;
    }
}

