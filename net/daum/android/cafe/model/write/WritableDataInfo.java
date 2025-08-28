package net.daum.android.cafe.model.write;

import android.content.Context;
import android.text.Html;
import com.google.gson.d;
import java.io.Serializable;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.model.map.AttachMapModel;
import net.daum.android.cafe.util.Z;
import net.daum.android.cafe.util.z;

public class WritableDataInfo implements Serializable, OrderChangeable {
    private final WritableData writableData;

    private WritableDataInfo(WritableData writableData0) {
        super();
        this.writableData = writableData0;
    }

    public void convertDataForTempWrite() {
        this.writableData.convertDataForTempWrite();
    }

    public static WritableDataInfo createWritableData(WritableData writableData0) {
        return new WritableDataInfo(writableData0);
    }

    public String getArticleContent() {
        return this.writableData.getArticleContent();
    }

    public String getAttachType() {
        return this.writableData.getType().getAttachType();
    }

    public String getContent() {
        return ((WritableContent)this.writableData).getContent();
    }

    public long getFileSize() {
        return ((AttachableFile)this.writableData).getFileSize();
    }

    public long getImageSize() {
        return ((AttachableImage)this.writableData).getImageSize();
    }

    public String getJsonString() {
        return new d().toJson(this.writableData);
    }

    private String getLinkThumbUri() {
        return ((WritableLink)this.writableData).getThumbUrl();
    }

    private String getSnapshot() {
        return ((AttachMapModel)this.writableData).getSnapshot();
    }

    private String getStickerUri() {
        return ((WritableSticker)this.writableData).getStickerUri();
    }

    @Override  // net.daum.android.cafe.model.write.OrderChangeable
    public String getThumbUri() {
        if(this.isImage()) {
            return Z.getDisplayableImageUri(this.getWorkedPath());
        }
        if(this.isVideo()) {
            return Z.getDisplayableImageUri(this.getThumbnailPath());
        }
        if(this.isMap()) {
            return Z.getDisplayableImageUri(this.getSnapshot());
        }
        if(this.isLink()) {
            return Z.getDisplayableImageUri(this.getLinkThumbUri());
        }
        return this.isSticker() ? Z.getDisplayableImageUri(this.getStickerUri()) : Z.getDisplayableImageUri(null);
    }

    private String getThumbnailPath() {
        return ((AttachableVideo)this.writableData).getThumbnailPath();
    }

    @Override  // net.daum.android.cafe.model.write.OrderChangeable
    public CharSequence getTitle(Context context0) {
        if(this.isImage()) {
            return context0.getString(Z0.WriteContentOrderChange_title_image);
        }
        if(this.isVideo()) {
            return context0.getString(Z0.WriteContentOrderChange_title_video);
        }
        if(this.isMap()) {
            return context0.getString(Z0.WriteContentOrderChange_title_map);
        }
        if(this.isLink()) {
            return context0.getString(Z0.WriteContentOrderChange_title_link);
        }
        if(this.isSticker()) {
            return context0.getString(Z0.WriteContentOrderChange_title_sticker);
        }
        if(this.isText()) {
            String s = this.getContent();
            return z.isEmpty(s) ? context0.getString(Z0.WriteContentOrderChange_title_text) : Html.fromHtml(s);
        }
        return null;
    }

    public WriteContentType getType() {
        return this.writableData.getType();
    }

    public String getVid() {
        return ((AttachableVideo)this.writableData).getVid();
    }

    public long getVideoSize() {
        return ((AttachableVideo)this.writableData).getFileSize();
    }

    private String getWorkedPath() {
        return ((AttachableImage)this.writableData).getWorkedPath();
    }

    public WritableData getWritableData() {
        return this.writableData;
    }

    // 去混淆评级： 低(20)
    public boolean hasValidImage() {
        return this.isImage() && !"noimage".equals(((AttachableImage)this.writableData).getWorkedPath());
    }

    // 去混淆评级： 低(30)
    public boolean isAttachableData() {
        return this.isImage() || this.isVideo() || this.isFile();
    }

    public boolean isFile() {
        return this.writableData.getType() == WriteContentType.FILE;
    }

    public boolean isImage() {
        return this.writableData.getType() == WriteContentType.IMAGE;
    }

    public boolean isLink() {
        return this.writableData.getType() == WriteContentType.LINK;
    }

    public boolean isMap() {
        return this.writableData.getType() == WriteContentType.MAP;
    }

    public boolean isSticker() {
        return this.writableData.getType() == WriteContentType.STICKER;
    }

    public boolean isText() {
        return this.writableData.getType() == WriteContentType.TEXT;
    }

    public boolean isVideo() {
        return this.writableData.getType() == WriteContentType.MOVIE;
    }
}

