package t3;

import java.nio.ByteBuffer;
import r3.L;

public interface p {
    public static final long CURRENT_POSITION_NOT_SET = 0x8000000000000000L;

    void configure(int arg1, int arg2, int arg3, int arg4, int[] arg5, int arg6, int arg7);

    void disableTunneling();

    void enableTunnelingV21(int arg1);

    void flush();

    long getCurrentPositionUs(boolean arg1);

    L getPlaybackParameters();

    boolean handleBuffer(ByteBuffer arg1, long arg2);

    void handleDiscontinuity();

    boolean hasPendingData();

    boolean isEnded();

    void pause();

    void play();

    void playToEndOfStream();

    void reset();

    void setAudioAttributes(f arg1);

    void setAudioSessionId(int arg1);

    void setAuxEffectInfo(u arg1);

    void setListener(o arg1);

    void setPlaybackParameters(L arg1);

    void setVolume(float arg1);

    boolean supportsOutput(int arg1, int arg2);
}

