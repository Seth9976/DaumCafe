package com.kakao.tv.common.model.katz;

import androidx.annotation.Keep;
import com.kakao.tv.common.model.ContentType;
import com.kakao.tv.common.model.VideoLocation;
import com.kakao.tv.common.model.VideoProfile;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u000BR\u0013\u0010\n\u001A\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0013\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzAbrVideoLocation;", "Lcom/kakao/tv/common/model/VideoLocation;", "Ljava/io/Serializable;", "url", "", "profile", "Lcom/kakao/tv/common/model/VideoProfile;", "token", "type", "Lcom/kakao/tv/common/model/ContentType;", "params", "(Ljava/lang/String;Lcom/kakao/tv/common/model/VideoProfile;Ljava/lang/String;Lcom/kakao/tv/common/model/ContentType;Ljava/lang/String;)V", "getParams", "()Ljava/lang/String;", "getType", "()Lcom/kakao/tv/common/model/ContentType;", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KatzAbrVideoLocation extends VideoLocation implements Serializable {
    private final String params;
    private final ContentType type;

    public KatzAbrVideoLocation(String s, VideoProfile videoProfile0, String s1, ContentType contentType0, String s2) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(videoProfile0, "profile");
        super(s, videoProfile0, s1);
        this.type = contentType0;
        this.params = s2;
    }

    public final String getParams() {
        return this.params;
    }

    public final ContentType getType() {
        return this.type;
    }
}

