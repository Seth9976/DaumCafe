package net.daum.android.cafe.model.write;

import androidx.compose.animation.j0;
import java.io.Serializable;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;

public class WritableSticker implements Serializable, WritableData {
    private String stickerUri;

    public WritableSticker(String s) {
        super();
        this.stickerUri = s;
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public void convertDataForTempWrite() {
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public String getArticleContent() {
        return j0.r(new StringBuilder("<p><img src=\'"), this.stickerUri, "\' /></p>");
    }

    public String getStickerUri() {
        return this.stickerUri;
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public WriteContentType getType() {
        return WriteContentType.STICKER;
    }
}

