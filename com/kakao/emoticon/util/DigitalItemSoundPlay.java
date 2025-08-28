package com.kakao.emoticon.util;

import android.media.AudioManager;
import android.media.MediaPlayer;
import com.kakao.digitalitem.image.lib.D;
import com.kakao.emoticon.KakaoEmoticon;
import java.io.File;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DigitalItemSoundPlay extends Enum implements D {
    private static final DigitalItemSoundPlay[] $VALUES;
    public static final enum DigitalItemSoundPlay INSTANCE;

    static {
        DigitalItemSoundPlay.INSTANCE = new DigitalItemSoundPlay("INSTANCE", 0);
        DigitalItemSoundPlay.$VALUES = new DigitalItemSoundPlay[]{DigitalItemSoundPlay.INSTANCE};
    }

    private DigitalItemSoundPlay(String s, int v) {
        super(s, v);
    }

    @Override  // com.kakao.digitalitem.image.lib.D
    public boolean canPlay() {
        return true;
    }

    public void pauseEmoticonSound() {
        d.getInstance().getClass();
        MediaPlayer mediaPlayer0 = d.a();
        mediaPlayer0.stop();
        mediaPlayer0.pause();
    }

    @Override  // com.kakao.digitalitem.image.lib.D
    public void play(String s) {
        if(j.a(s)) {
            return;
        }
        this.playEmoticonSound(s);
    }

    public void playEmoticonSound(String s) {
        d.getInstance().getClass();
        if(!j.a(s)) {
            File file0 = new File(s);
            if(file0.exists() && ((AudioManager)KakaoEmoticon.getApplication().getSystemService("audio")).getRingerMode() == 2) {
                MediaPlayer mediaPlayer0 = d.a();
                try {
                    if(mediaPlayer0.isPlaying()) {
                        mediaPlayer0.stop();
                        mediaPlayer0.reset();
                    }
                    mediaPlayer0.setDataSource(file0.getAbsolutePath());
                    mediaPlayer0.setOnPreparedListener(new a());  // 初始化器: Ljava/lang/Object;-><init>()V
                    mediaPlayer0.setOnCompletionListener(new b());  // 初始化器: Ljava/lang/Object;-><init>()V
                    mediaPlayer0.setOnErrorListener(new c());  // 初始化器: Ljava/lang/Object;-><init>()V
                    mediaPlayer0.prepare();
                    return;
                }
                catch(Exception exception0) {
                }
                exception0.printStackTrace();
            }
        }
    }

    @Override  // com.kakao.digitalitem.image.lib.D
    public void stop() {
        this.stopEmoticonSound();
    }

    public void stopEmoticonSound() {
        d.getInstance().getClass();
        MediaPlayer mediaPlayer0 = d.a();
        mediaPlayer0.stop();
        mediaPlayer0.reset();
    }

    public static DigitalItemSoundPlay valueOf(String s) {
        return (DigitalItemSoundPlay)Enum.valueOf(DigitalItemSoundPlay.class, s);
    }

    public static DigitalItemSoundPlay[] values() {
        return (DigitalItemSoundPlay[])DigitalItemSoundPlay.$VALUES.clone();
    }
}

