package net.daum.android.cafe.model.write;

import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;

public interface WritableData {
    void convertDataForTempWrite();

    String getArticleContent();

    WriteContentType getType();
}

