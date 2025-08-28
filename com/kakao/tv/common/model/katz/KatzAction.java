package com.kakao.tv.common.model.katz;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzAction;", "", "id", "", "contentType", "", "actionButton", "Lcom/kakao/tv/common/model/katz/KatzActionButton;", "(JLjava/lang/String;Lcom/kakao/tv/common/model/katz/KatzActionButton;)V", "getActionButton", "()Lcom/kakao/tv/common/model/katz/KatzActionButton;", "getContentType", "()Ljava/lang/String;", "getId", "()J", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KatzAction {
    private final KatzActionButton actionButton;
    private final String contentType;
    private final long id;

    public KatzAction(long v, String s, KatzActionButton katzActionButton0) {
        super();
        this.id = v;
        this.contentType = s;
        this.actionButton = katzActionButton0;
    }

    public KatzAction(long v, String s, KatzActionButton katzActionButton0, int v1, s s1) {
        if((v1 & 1) != 0) {
            v = 0L;
        }
        if((v1 & 2) != 0) {
            s = "";
        }
        this(v, s, katzActionButton0);
    }

    public final KatzActionButton getActionButton() {
        return this.actionButton;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final long getId() {
        return this.id;
    }
}

