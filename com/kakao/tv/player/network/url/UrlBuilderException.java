package com.kakao.tv.player.network.url;

public class UrlBuilderException extends RuntimeException {
    private static final long serialVersionUID = 0x3E6D92A2B56F3ACAL;

    public UrlBuilderException(Exception exception0) {
        super(exception0);
    }

    public UrlBuilderException(String s) {
        super(s);
    }
}

