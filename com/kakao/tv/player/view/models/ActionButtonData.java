package com.kakao.tv.player.view.models;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\b¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/view/models/ActionButtonData;", "", "buttonText", "", "buttonClickThroughUrl", "buttonClickTrackingUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getButtonClickThroughUrl", "()Ljava/lang/String;", "getButtonClickTrackingUrl", "getButtonText", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ActionButtonData {
    private final String buttonClickThroughUrl;
    private final String buttonClickTrackingUrl;
    private final String buttonText;

    public ActionButtonData(String s, String s1, String s2) {
        super();
        this.buttonText = s;
        this.buttonClickThroughUrl = s1;
        this.buttonClickTrackingUrl = s2;
    }

    public final String getButtonClickThroughUrl() {
        return this.buttonClickThroughUrl;
    }

    public final String getButtonClickTrackingUrl() {
        return this.buttonClickTrackingUrl;
    }

    public final String getButtonText() {
        return this.buttonText;
    }
}

