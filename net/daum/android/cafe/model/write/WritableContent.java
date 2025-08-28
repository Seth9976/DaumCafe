package net.daum.android.cafe.model.write;

import Ab.w;
import java.io.Serializable;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.util.z;

public class WritableContent implements Serializable, WritableData {
    private String content;

    public WritableContent() {
        super();
        this.content = "";
    }

    public WritableContent(String s) {
        super();
        this.content = s;
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public void convertDataForTempWrite() {
        this.content = z.escapeHtmlForOnlyLTGT(this.content);
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public String getArticleContent() {
        String s = w.replaceNewLineCharToTag(z.escapeHtmlForOnlyLTGT(this.content));
        this.content = s;
        return s.length() == 0 ? "" : "<p class=\"cafe-editor-text\">" + z.convertAllUrlToLink(this.content) + "</p>";
    }

    public String getContent() {
        return this.content;
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public WriteContentType getType() {
        return WriteContentType.TEXT;
    }

    public void setContent(String s) {
        this.content = s;
    }
}

