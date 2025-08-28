package com.kakao.tv.player.develop;

import android.os.Handler;
import android.os.Message;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.utils.PlayerLog;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\t\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\u00042\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0012\u001A\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001A\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001A\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001A"}, d2 = {"Lcom/kakao/tv/player/develop/ExternalLoggerManager;", "", "<init>", "()V", "", "currentId", "Lkotlin/L;", "setCurrentId$kakaotv_player_release", "(Ljava/lang/String;)V", "setCurrentId", "type", "tag", "msg", "", "throwable", "logging$kakaotv_player_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "logging", "obj", "Ljava/lang/Object;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "currentPlayerId", "Ljava/lang/String;", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ExternalLoggerManager {
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001A\u00020\u00062\b\u0010\n\u001A\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\n\u0010\u000BJ\u000F\u0010\r\u001A\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000EJ)\u0010\u0012\u001A\u00020\u00062\u0006\u0010\u000F\u001A\u00020\t2\u0006\u0010\u0010\u001A\u00020\t2\b\b\u0002\u0010\u0011\u001A\u00020\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013R!\u0010\u001A\u001A\u00020\u00148FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0019\u0010\u0003\u001A\u0004\b\u0017\u0010\u0018¨\u0006\u001B"}, d2 = {"Lcom/kakao/tv/player/develop/ExternalLoggerManager$Companion;", "", "<init>", "()V", "Landroid/os/Handler;", "handler", "Lkotlin/L;", "setup", "(Landroid/os/Handler;)V", "", "currentPlayerId", "(Ljava/lang/String;)V", "", "hasDebugLogger", "()Z", "type", "msg", "tag", "logging", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kakao/tv/player/develop/ExternalLoggerManager;", "instance$delegate", "Lkotlin/l;", "getInstance", "()Lcom/kakao/tv/player/develop/ExternalLoggerManager;", "getInstance$annotations", "instance", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final void currentPlayerId(String s) {
            this.getInstance().setCurrentId$kakaotv_player_release(s);
        }

        public final ExternalLoggerManager getInstance() {
            return (ExternalLoggerManager)ExternalLoggerManager.instance$delegate.getValue();
        }

        public static void getInstance$annotations() {
        }

        // 去混淆评级： 低(20)
        public final boolean hasDebugLogger() {
            return PlayerLog.isDebug() && KotlinUtils.isNotNull(this.getInstance().handler);
        }

        public final void logging(String s, String s1) {
            Companion.logging$default(this, s, s1, null, 4, null);
        }

        public final void logging(String s, String s1, String s2) {
            A.checkNotNullParameter(s, "type");
            A.checkNotNullParameter(s1, "msg");
            A.checkNotNullParameter(s2, "tag");
            if(PlayerLog.isDebug()) {
                ExternalLoggerManager.logging$kakaotv_player_release$default(this.getInstance(), s, s2, s1, null, 8, null);
            }
        }

        public static void logging$default(Companion externalLoggerManager$Companion0, String s, String s1, String s2, int v, Object object0) {
            if((v & 4) != 0) {
                A.checkNotNullExpressionValue("ExternalLoggerManager", "ExternalLoggerManager::class.java.simpleName");
                s2 = "ExternalLoggerManager";
            }
            externalLoggerManager$Companion0.logging(s, s1, s2);
        }

        public final void setup(Handler handler0) {
            this.getInstance().handler = handler0;
        }
    }

    public static final Companion Companion;
    private String currentPlayerId;
    private Handler handler;
    private static final l instance$delegate;
    private final Object obj;

    static {
        ExternalLoggerManager.Companion = new Companion(null);
        ExternalLoggerManager.instance$delegate = n.lazy(ExternalLoggerManager.Companion.instance.2.INSTANCE);
    }

    private ExternalLoggerManager() {
        super();
        this.obj = new Object();
    }

    public ExternalLoggerManager(s s0) {
        this();
    }

    public static final void currentPlayerId(String s) {
        ExternalLoggerManager.Companion.currentPlayerId(s);
    }

    public static final ExternalLoggerManager getInstance() {
        return ExternalLoggerManager.Companion.getInstance();
    }

    public static final boolean hasDebugLogger() {
        return ExternalLoggerManager.Companion.hasDebugLogger();
    }

    public static final void logging(String s, String s1) {
        Companion.logging$default(ExternalLoggerManager.Companion, s, s1, null, 4, null);
    }

    public static final void logging(String s, String s1, String s2) {
        ExternalLoggerManager.Companion.logging(s, s1, s2);
    }

    public final void logging$kakaotv_player_release(String s, String s1, String s2, Throwable throwable0) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(s1, "tag");
        A.checkNotNullParameter(s2, "msg");
        Object object0 = this.obj;
        __monitor_enter(object0);
        try {
            Message message0 = this.handler == null ? null : this.handler.obtainMessage(0, LoggerData.Companion.builder().id(this.currentPlayerId).tag(s1).msg(s2).throwable(throwable0).type(s).build());
            if(message0 != null) {
                Handler handler0 = this.handler;
                if(handler0 != null) {
                    handler0.sendMessage(message0);
                }
            }
        }
        catch(Throwable throwable1) {
            __monitor_exit(object0);
            throw throwable1;
        }
        __monitor_exit(object0);
    }

    public static void logging$kakaotv_player_release$default(ExternalLoggerManager externalLoggerManager0, String s, String s1, String s2, Throwable throwable0, int v, Object object0) {
        if((v & 8) != 0) {
            throwable0 = null;
        }
        externalLoggerManager0.logging$kakaotv_player_release(s, s1, s2, throwable0);
    }

    public final void setCurrentId$kakaotv_player_release(String s) {
        __monitor_enter(this.obj);
        this.currentPlayerId = s;
        __monitor_exit(this.obj);
    }

    public static final void setup(Handler handler0) {
        ExternalLoggerManager.Companion.setup(handler0);
    }
}

