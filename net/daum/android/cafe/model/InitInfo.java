package net.daum.android.cafe.model;

import java.io.Serializable;

public class InitInfo extends RequestResult implements Serializable {
    private AndroidVersionInfo androidVersionInfo;
    private EffectSettings effectSettings;
    private Event event;
    private InitNotice notice;
    private String ossNoticeUrl;
    private Resource resource;

    public InitInfo() {
        super();
        this.androidVersionInfo = new AndroidVersionInfo();
        this.event = new Event();
        this.resource = new Resource();
        this.notice = new InitNotice();
        this.effectSettings = new EffectSettings();
    }

    public AndroidVersionInfo getAndroidVersionInfo() {
        return this.androidVersionInfo;
    }

    public EffectSettings getEffectSettings() {
        return this.effectSettings;
    }

    public Event getEvent() {
        return this.event;
    }

    public InitNotice getNotice() {
        return this.notice;
    }

    public String getOssNoticeUrl() {
        return this.ossNoticeUrl;
    }

    public Resource getResource() {
        return this.resource;
    }

    public void setEvent(Event event0) {
        this.event = event0;
    }

    public void setNotice(InitNotice initNotice0) {
        this.notice = initNotice0;
    }

    public void setOssNoticeUrl(String s) {
        this.ossNoticeUrl = s;
    }

    public void setResource(Resource resource0) {
        this.resource = resource0;
    }
}

