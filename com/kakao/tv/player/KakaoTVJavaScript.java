package com.kakao.tv.player;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;

public class KakaoTVJavaScript {
    public interface Callback {
        void hideBackBtn();

        void hideCloseBtn();

        void onBack();

        void onClose();

        void showBackBtn();

        void showCloseBtn();
    }

    public static final String NAME = "kakaoTVWeb";
    private final Callback callback;
    private final Handler mainHandler;

    public KakaoTVJavaScript(Callback kakaoTVJavaScript$Callback0) {
        super();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.callback = kakaoTVJavaScript$Callback0;
    }

    @JavascriptInterface
    public void hideBackBtn() {
        com.kakao.tv.player.KakaoTVJavaScript.4 kakaoTVJavaScript$40 = new Runnable() {
            {
                KakaoTVJavaScript.this = kakaoTVJavaScript0;
                super();
            }

            @Override
            public void run() {
                KakaoTVJavaScript.this.callback.hideBackBtn();
            }
        };
        this.mainHandler.post(kakaoTVJavaScript$40);
    }

    @JavascriptInterface
    public void hideCloseBtn() {
        com.kakao.tv.player.KakaoTVJavaScript.6 kakaoTVJavaScript$60 = new Runnable() {
            {
                KakaoTVJavaScript.this = kakaoTVJavaScript0;
                super();
            }

            @Override
            public void run() {
                KakaoTVJavaScript.this.callback.hideCloseBtn();
            }
        };
        this.mainHandler.post(kakaoTVJavaScript$60);
    }

    @JavascriptInterface
    public void onBack() {
        com.kakao.tv.player.KakaoTVJavaScript.1 kakaoTVJavaScript$10 = new Runnable() {
            {
                KakaoTVJavaScript.this = kakaoTVJavaScript0;
                super();
            }

            @Override
            public void run() {
                KakaoTVJavaScript.this.callback.onBack();
            }
        };
        this.mainHandler.post(kakaoTVJavaScript$10);
    }

    @JavascriptInterface
    public void onClose() {
        com.kakao.tv.player.KakaoTVJavaScript.2 kakaoTVJavaScript$20 = new Runnable() {
            {
                KakaoTVJavaScript.this = kakaoTVJavaScript0;
                super();
            }

            @Override
            public void run() {
                KakaoTVJavaScript.this.callback.onClose();
            }
        };
        this.mainHandler.post(kakaoTVJavaScript$20);
    }

    @JavascriptInterface
    public void showBackBtn() {
        com.kakao.tv.player.KakaoTVJavaScript.3 kakaoTVJavaScript$30 = new Runnable() {
            {
                KakaoTVJavaScript.this = kakaoTVJavaScript0;
                super();
            }

            @Override
            public void run() {
                KakaoTVJavaScript.this.callback.showBackBtn();
            }
        };
        this.mainHandler.post(kakaoTVJavaScript$30);
    }

    @JavascriptInterface
    public void showCloseBtn() {
        com.kakao.tv.player.KakaoTVJavaScript.5 kakaoTVJavaScript$50 = new Runnable() {
            {
                KakaoTVJavaScript.this = kakaoTVJavaScript0;
                super();
            }

            @Override
            public void run() {
                KakaoTVJavaScript.this.callback.showCloseBtn();
            }
        };
        this.mainHandler.post(kakaoTVJavaScript$50);
    }
}

