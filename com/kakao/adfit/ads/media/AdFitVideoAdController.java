package com.kakao.adfit.ads.media;

import U7.l;
import com.kakao.adfit.n.r;
import kotlin.Metadata;

@r
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\bg\u0018\u00002\u00020\u0001:\u0001*J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000F\u0010\u0006\u001A\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000F\u0010\u0007\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000F\u0010\b\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000F\u0010\t\u001A\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0004R\u0014\u0010\r\u001A\u00020\n8&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u000B\u0010\fR\u0014\u0010\u000F\u001A\u00020\u000E8&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0011\u001A\u00020\u000E8&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0015\u001A\u00020\u00128&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001A\u00020\u00128&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0016\u0010\u0014R\u001C\u0010\u001D\u001A\u00020\u00188&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR*\u0010#\u001A\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001E8&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R*\u0010&\u001A\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001E8&@&X¦\u000E¢\u0006\f\u001A\u0004\b$\u0010 \"\u0004\b%\u0010\"R*\u0010)\u001A\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001E8&@&X¦\u000E¢\u0006\f\u001A\u0004\b\'\u0010 \"\u0004\b(\u0010\"¨\u0006+"}, d2 = {"Lcom/kakao/adfit/ads/media/AdFitVideoAdController;", "", "Lkotlin/L;", "prepare", "()V", "play", "pause", "mute", "unmute", "resetPosition", "Lcom/kakao/adfit/ads/media/AdFitVideoAdController$State;", "getState", "()Lcom/kakao/adfit/ads/media/AdFitVideoAdController$State;", "state", "", "isPrepared", "()Z", "isPlaying", "", "getDuration", "()I", "duration", "getCurrentPosition", "currentPosition", "", "getVolume", "()F", "setVolume", "(F)V", "volume", "Lkotlin/Function1;", "getOnStateChangedListener", "()LU7/l;", "setOnStateChangedListener", "(LU7/l;)V", "onStateChangedListener", "getOnProgressChangedListener", "setOnProgressChangedListener", "onProgressChangedListener", "getOnVolumeChangedListener", "setOnVolumeChangedListener", "onVolumeChangedListener", "State", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public interface AdFitVideoAdController {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @r
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/kakao/adfit/ads/media/AdFitVideoAdController$State;", "", "(Ljava/lang/String;I)V", "IDLE", "INITIALIZED", "LOADING", "PLAYING", "PAUSED", "COMPLETED", "ERROR", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public static final class State extends Enum {
        public static final enum State COMPLETED;
        public static final enum State ERROR;
        public static final enum State IDLE;
        public static final enum State INITIALIZED;
        public static final enum State LOADING;
        public static final enum State PAUSED;
        public static final enum State PLAYING;
        private static final State[] a;

        static {
            State.IDLE = new State("IDLE", 0);
            State.INITIALIZED = new State("INITIALIZED", 1);
            State.LOADING = new State("LOADING", 2);
            State.PLAYING = new State("PLAYING", 3);
            State.PAUSED = new State("PAUSED", 4);
            State.COMPLETED = new State("COMPLETED", 5);
            State.ERROR = new State("ERROR", 6);
            State.a = new State[]{State.IDLE, State.INITIALIZED, State.LOADING, State.PLAYING, State.PAUSED, State.COMPLETED, State.ERROR};
        }

        private State(String s, int v) {
            super(s, v);
        }

        private static final State[] a() [...] // Inlined contents

        public static State valueOf(String s) {
            return (State)Enum.valueOf(State.class, s);
        }

        public static State[] values() {
            return (State[])State.a.clone();
        }
    }

    public static abstract class a {
        public static void a(AdFitVideoAdController adFitVideoAdController0) {
            adFitVideoAdController0.setVolume(0.0f);
        }

        public static void b(AdFitVideoAdController adFitVideoAdController0) {
            adFitVideoAdController0.setVolume(1.0f);
        }
    }

    int getCurrentPosition();

    int getDuration();

    l getOnProgressChangedListener();

    l getOnStateChangedListener();

    l getOnVolumeChangedListener();

    State getState();

    float getVolume();

    boolean isPlaying();

    boolean isPrepared();

    void mute();

    void pause();

    void play();

    void prepare();

    void resetPosition();

    void setOnProgressChangedListener(l arg1);

    void setOnStateChangedListener(l arg1);

    void setOnVolumeChangedListener(l arg1);

    void setVolume(float arg1);

    void unmute();
}

