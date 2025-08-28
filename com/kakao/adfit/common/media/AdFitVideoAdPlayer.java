package com.kakao.adfit.common.media;

import U7.p;
import android.content.Context;
import android.view.Surface;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0003ABCJ\u000F\u0010\u0003\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u0005H&\u00A2\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\t\u0010\u0004J\u000F\u0010\n\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\n\u0010\u0004J\u000F\u0010\u000B\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\u000B\u0010\u0004J\u000F\u0010\f\u001A\u00020\u0002H&\u00A2\u0006\u0004\b\f\u0010\u0004R\u0014\u0010\u0010\u001A\u00020\r8&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b\u000E\u0010\u000FR\u0014\u0010\u0012\u001A\u00020\u00118VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001A\u00020\u00118VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001A\u00020\u00118&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0019\u001A\u00020\u00168&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001C\u001A\u00020\u00058&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001A\u0010\u001BR\u0014\u0010\u001E\u001A\u00020\u00058&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001D\u0010\u001BR\u001E\u0010$\u001A\u0004\u0018\u00010\u001F8&@&X\u00A6\u000E\u00A2\u0006\f\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010&\u001A\u00020\u00058&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b%\u0010\u001BR\u0014\u0010(\u001A\u00020\u00058&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b\'\u0010\u001BR\u0014\u0010*\u001A\u00020\u00118&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b)\u0010\u0013R\u001C\u00100\u001A\u00020+8&@&X\u00A6\u000E\u00A2\u0006\f\u001A\u0004\b,\u0010-\"\u0004\b.\u0010/R0\u00106\u001A\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0002\u0018\u0001018&@&X\u00A6\u000E\u00A2\u0006\f\u001A\u0004\b2\u00103\"\u0004\b4\u00105R0\u00109\u001A\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u0001018&@&X\u00A6\u000E\u00A2\u0006\f\u001A\u0004\b7\u00103\"\u0004\b8\u00105R0\u0010<\u001A\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0002\u0018\u0001018&@&X\u00A6\u000E\u00A2\u0006\f\u001A\u0004\b:\u00103\"\u0004\b;\u00105R0\u0010@\u001A\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u0002\u0018\u0001018&@&X\u00A6\u000E\u00A2\u0006\f\u001A\u0004\b>\u00103\"\u0004\b?\u00105\u00A8\u0006D"}, d2 = {"Lcom/kakao/adfit/common/media/AdFitVideoAdPlayer;", "", "Lkotlin/L;", "prepare", "()V", "", "ms", "seekTo", "(I)V", "play", "pause", "stop", "release", "Lcom/kakao/adfit/common/media/AdFitVideoAdPlayer$State;", "getState", "()Lcom/kakao/adfit/common/media/AdFitVideoAdPlayer$State;", "state", "", "isPrepared", "()Z", "isPlaying", "isBuffering", "", "getPath", "()Ljava/lang/String;", "path", "getVideoWidth", "()I", "videoWidth", "getVideoHeight", "videoHeight", "Landroid/view/Surface;", "getSurface", "()Landroid/view/Surface;", "setSurface", "(Landroid/view/Surface;)V", "surface", "getDuration", "duration", "getPosition", "position", "getHasAudioTrack", "hasAudioTrack", "", "getVolume", "()F", "setVolume", "(F)V", "volume", "Lkotlin/Function2;", "getOnStateChanged", "()LU7/p;", "setOnStateChanged", "(LU7/p;)V", "onStateChanged", "getOnBufferingStateChanged", "setOnBufferingStateChanged", "onBufferingStateChanged", "getOnProgressChanged", "setOnProgressChanged", "onProgressChanged", "Lcom/kakao/adfit/common/media/AdFitVideoAdPlayer$ErrorType;", "getOnErrorOccurred", "setOnErrorOccurred", "onErrorOccurred", "ErrorType", "Factory", "State", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public interface AdFitVideoAdPlayer {
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 0x30)
    public static final class DefaultImpls {
        public static boolean isPlaying(AdFitVideoAdPlayer adFitVideoAdPlayer0) {
            return adFitVideoAdPlayer0.getState() == State.STARTED;
        }

        public static boolean isPrepared(AdFitVideoAdPlayer adFitVideoAdPlayer0) {
            switch(WhenMappings.$EnumSwitchMapping$0[adFitVideoAdPlayer0.getState().ordinal()]) {
                case 1: 
                case 2: 
                case 3: 
                case 4: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/adfit/common/media/AdFitVideoAdPlayer$ErrorType;", "", "(Ljava/lang/String;I)V", "CONNECTION_ERROR", "TIMEOUT_ERROR", "UNKNOWN_INPUT_FORMAT_ERROR", "UNKNOWN_ERROR", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public static final class ErrorType extends Enum {
        private static final ErrorType[] $VALUES;
        public static final enum ErrorType CONNECTION_ERROR;
        public static final enum ErrorType TIMEOUT_ERROR;
        public static final enum ErrorType UNKNOWN_ERROR;
        public static final enum ErrorType UNKNOWN_INPUT_FORMAT_ERROR;

        private static final ErrorType[] $values() [...] // Inlined contents

        static {
            ErrorType.CONNECTION_ERROR = new ErrorType("CONNECTION_ERROR", 0);
            ErrorType.TIMEOUT_ERROR = new ErrorType("TIMEOUT_ERROR", 1);
            ErrorType.UNKNOWN_INPUT_FORMAT_ERROR = new ErrorType("UNKNOWN_INPUT_FORMAT_ERROR", 2);
            ErrorType.UNKNOWN_ERROR = new ErrorType("UNKNOWN_ERROR", 3);
            ErrorType.$VALUES = new ErrorType[]{ErrorType.CONNECTION_ERROR, ErrorType.TIMEOUT_ERROR, ErrorType.UNKNOWN_INPUT_FORMAT_ERROR, ErrorType.UNKNOWN_ERROR};
        }

        private ErrorType(String s, int v) {
            super(s, v);
        }

        public static ErrorType valueOf(String s) {
            return (ErrorType)Enum.valueOf(ErrorType.class, s);
        }

        public static ErrorType[] values() {
            return (ErrorType[])ErrorType.$VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/kakao/adfit/common/media/AdFitVideoAdPlayer$Factory;", "", "create", "Lcom/kakao/adfit/common/media/AdFitVideoAdPlayer;", "context", "Landroid/content/Context;", "path", "", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public interface Factory {
        AdFitVideoAdPlayer create(Context arg1, String arg2);
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/kakao/adfit/common/media/AdFitVideoAdPlayer$State;", "", "(Ljava/lang/String;I)V", "IDLE", "INITIALIZED", "PREPARING", "PREPARED", "STARTED", "PAUSED", "COMPLETED", "STOPPED", "RELEASED", "ERROR", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public static final class State extends Enum {
        private static final State[] $VALUES;
        public static final enum State COMPLETED;
        public static final enum State ERROR;
        public static final enum State IDLE;
        public static final enum State INITIALIZED;
        public static final enum State PAUSED;
        public static final enum State PREPARED;
        public static final enum State PREPARING;
        public static final enum State RELEASED;
        public static final enum State STARTED;
        public static final enum State STOPPED;

        private static final State[] $values() [...] // Inlined contents

        static {
            State.IDLE = new State("IDLE", 0);
            State.INITIALIZED = new State("INITIALIZED", 1);
            State.PREPARING = new State("PREPARING", 2);
            State.PREPARED = new State("PREPARED", 3);
            State.STARTED = new State("STARTED", 4);
            State.PAUSED = new State("PAUSED", 5);
            State.COMPLETED = new State("COMPLETED", 6);
            State.STOPPED = new State("STOPPED", 7);
            State.RELEASED = new State("RELEASED", 8);
            State.ERROR = new State("ERROR", 9);
            State.$VALUES = new State[]{State.IDLE, State.INITIALIZED, State.PREPARING, State.PREPARED, State.STARTED, State.PAUSED, State.COMPLETED, State.STOPPED, State.RELEASED, State.ERROR};
        }

        private State(String s, int v) {
            super(s, v);
        }

        public static State valueOf(String s) {
            return (State)Enum.valueOf(State.class, s);
        }

        public static State[] values() {
            return (State[])State.$VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[State.values().length];
            try {
                arr_v[State.PREPARED.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[State.STARTED.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[State.PAUSED.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[State.COMPLETED.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    int getDuration();

    boolean getHasAudioTrack();

    p getOnBufferingStateChanged();

    p getOnErrorOccurred();

    p getOnProgressChanged();

    p getOnStateChanged();

    String getPath();

    int getPosition();

    State getState();

    Surface getSurface();

    int getVideoHeight();

    int getVideoWidth();

    float getVolume();

    boolean isBuffering();

    boolean isPlaying();

    boolean isPrepared();

    void pause();

    void play();

    void prepare();

    void release();

    void seekTo(int arg1);

    void setOnBufferingStateChanged(p arg1);

    void setOnErrorOccurred(p arg1);

    void setOnProgressChanged(p arg1);

    void setOnStateChanged(p arg1);

    void setSurface(Surface arg1);

    void setVolume(float arg1);

    void stop();
}

