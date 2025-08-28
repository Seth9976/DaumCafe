package com.kakao.emoticon.util;

import android.media.MediaPlayer;

public final class d {
    public static d a;
    public static MediaPlayer b;

    public static MediaPlayer a() {
        if(d.b == null) {
            Class class0 = d.class;
            __monitor_enter(class0);
            try {
                if(d.b == null) {
                    d.b = new MediaPlayer();
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return d.b;
    }

    public static d getInstance() {
        if(d.a == null) {
            Class class0 = d.class;
            __monitor_enter(class0);
            try {
                d.a = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
            return d.a;
        }
        return d.a;
    }
}

