package com.kakao.kandinsky.utils;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000E\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
final class Logger.ANDROID_CLASS.2 extends Lambda implements a {
    public static final Logger.ANDROID_CLASS.2 INSTANCE;

    static {
        Logger.ANDROID_CLASS.2.INSTANCE = new Logger.ANDROID_CLASS.2();
    }

    public Logger.ANDROID_CLASS.2() {
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return "^android\\.app\\..+|^android\\.os\\..+|^com\\.android\\..+|^java\\..+|^android\\.view\\.BWebView\\$BWebViewClient";
    }

    public final String invoke() [...] // Inlined contents
}

