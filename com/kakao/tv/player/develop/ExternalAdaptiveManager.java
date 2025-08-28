package com.kakao.tv.player.develop;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.Format;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u000B\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001A\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000F\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u000F\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/player/develop/ExternalAdaptiveManager;", "", "<init>", "()V", "", "type", "Lcom/google/android/exoplayer2/Format;", "format", "Lkotlin/L;", "send$kakaotv_player_release", "(ILcom/google/android/exoplayer2/Format;)V", "send", "obj", "Ljava/lang/Object;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ExternalAdaptiveManager {
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\t2\b\u0010\f\u001A\u0004\u0018\u00010\u000BH\u0007¢\u0006\u0004\b\r\u0010\u000ER!\u0010\u0015\u001A\u00020\u000F8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0003\u001A\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/kakao/tv/player/develop/ExternalAdaptiveManager$Companion;", "", "<init>", "()V", "Landroid/os/Handler;", "handler", "Lkotlin/L;", "setup", "(Landroid/os/Handler;)V", "", "type", "Lcom/google/android/exoplayer2/Format;", "format", "send", "(ILcom/google/android/exoplayer2/Format;)V", "Lcom/kakao/tv/player/develop/ExternalAdaptiveManager;", "instance$delegate", "Lkotlin/l;", "getInstance", "()Lcom/kakao/tv/player/develop/ExternalAdaptiveManager;", "getInstance$annotations", "instance", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final ExternalAdaptiveManager getInstance() {
            return (ExternalAdaptiveManager)ExternalAdaptiveManager.instance$delegate.getValue();
        }

        public static void getInstance$annotations() {
        }

        public final void send(int v, Format format0) {
            this.getInstance().send$kakaotv_player_release(v, format0);
        }

        public final void setup(Handler handler0) {
            this.getInstance().handler = handler0;
        }
    }

    public static final Companion Companion;
    private Handler handler;
    private static final l instance$delegate;
    private final Object obj;

    static {
        ExternalAdaptiveManager.Companion = new Companion(null);
        ExternalAdaptiveManager.instance$delegate = n.lazy(ExternalAdaptiveManager.Companion.instance.2.INSTANCE);
    }

    private ExternalAdaptiveManager() {
        super();
        this.obj = new Object();
    }

    public ExternalAdaptiveManager(s s0) {
        this();
    }

    public static final Handler access$getHandler$p(ExternalAdaptiveManager externalAdaptiveManager0) {
        return externalAdaptiveManager0.handler;
    }

    public static final ExternalAdaptiveManager getInstance() {
        return ExternalAdaptiveManager.Companion.getInstance();
    }

    public static final void send(int v, Format format0) {
        ExternalAdaptiveManager.Companion.send(v, format0);
    }

    public final void send$kakaotv_player_release(int v, Format format0) {
        Message message0;
        Object object0 = this.obj;
        __monitor_enter(object0);
        try {
            Handler handler0 = this.handler;
            if(handler0 == null) {
                message0 = null;
            }
            else {
                int v1 = -1;
                Builder adaptiveData$Builder0 = AdaptiveData.Companion.builder().bitrate((format0 == null ? -1 : format0.bitrate));
                if(format0 != null) {
                    v1 = format0.sampleRate;
                }
                message0 = handler0.obtainMessage(v, adaptiveData$Builder0.sampleRate(v1).build());
            }
            if(message0 != null) {
                Handler handler1 = this.handler;
                if(handler1 != null) {
                    handler1.sendMessage(message0);
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public static final void setup(Handler handler0) {
        ExternalAdaptiveManager.Companion.setup(handler0);
    }
}

