package com.kakao.tv.player.utils.timer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001B2\u00020\u0001:\u0001\u001BB)\b\u0000\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0001¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0016¢\u0006\u0004\b\u000B\u0010\fJ\r\u0010\r\u001A\u00020\n¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u000F\u001A\u00020\u000E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0012\u001A\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001A\u00020\u00028\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001A\u00020\u00168\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u0014\u0010\u0006\u001A\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0014\u0010\u0007\u001A\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001A¨\u0006\u001C"}, d2 = {"Lcom/kakao/tv/player/utils/timer/TimerTask;", "Ljava/lang/Runnable;", "", "delay", "period", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "tick", "<init>", "(JJLjava/util/concurrent/TimeUnit;Ljava/lang/Runnable;)V", "Lkotlin/L;", "run", "()V", "cancel", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "exceptEventMillis", "J", "", "isCanceled", "Z", "Ljava/util/concurrent/TimeUnit;", "Ljava/lang/Runnable;", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class TimerTask implements Runnable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\b2\u0006\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\rH\u0007J*\u0010\u000E\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\r¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/player/utils/timer/TimerTask$Companion;", "", "()V", "interval", "Lcom/kakao/tv/player/utils/timer/TimerTask;", "run", "Ljava/lang/Runnable;", "delay", "", "period", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "handler", "Landroid/os/Handler;", "once", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final TimerTask interval(Runnable runnable0, long v, long v1) {
            return Companion.interval$default(this, runnable0, v, v1, null, null, 24, null);
        }

        public final TimerTask interval(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
            return Companion.interval$default(this, runnable0, v, v1, timeUnit0, null, 16, null);
        }

        public final TimerTask interval(Runnable runnable0, long v, long v1, TimeUnit timeUnit0, Handler handler0) {
            A.checkNotNullParameter(runnable0, "run");
            A.checkNotNullParameter(timeUnit0, "timeUnit");
            A.checkNotNullParameter(handler0, "handler");
            return new TimerTask(v, v1, timeUnit0, new Runnable(runnable0) {
                final Handler $handler;
                final Runnable $run;

                {
                    this.$handler = handler0;
                    this.$run = runnable0;
                    super();
                }

                @Override
                public final void run() {
                    this.$handler.post(this.$run);
                }
            });
        }

        public static TimerTask interval$default(Companion timerTask$Companion0, Runnable runnable0, long v, long v1, TimeUnit timeUnit0, Handler handler0, int v2, Object object0) {
            TimeUnit timeUnit1 = (v2 & 8) == 0 ? timeUnit0 : TimeUnit.MILLISECONDS;
            return (v2 & 16) == 0 ? timerTask$Companion0.interval(runnable0, v, v1, timeUnit1, handler0) : timerTask$Companion0.interval(runnable0, v, v1, timeUnit1, new Handler(Looper.getMainLooper()));
        }

        public final TimerTask once(Runnable runnable0, long v, TimeUnit timeUnit0, Handler handler0) {
            A.checkNotNullParameter(runnable0, "run");
            A.checkNotNullParameter(timeUnit0, "timeUnit");
            A.checkNotNullParameter(handler0, "handler");
            return new TimerTask(v, -1L, timeUnit0, new Runnable(runnable0) {
                final Handler $handler;
                final Runnable $run;

                {
                    this.$handler = handler0;
                    this.$run = runnable0;
                    super();
                }

                @Override
                public final void run() {
                    this.$handler.post(this.$run);
                }
            });
        }

        public static TimerTask once$default(Companion timerTask$Companion0, Runnable runnable0, long v, TimeUnit timeUnit0, Handler handler0, int v1, Object object0) {
            if((v1 & 4) != 0) {
                timeUnit0 = TimeUnit.MILLISECONDS;
            }
            if((v1 & 8) != 0) {
                handler0 = new Handler(Looper.getMainLooper());
            }
            return timerTask$Companion0.once(runnable0, v, timeUnit0, handler0);
        }
    }

    public static final Companion Companion;
    private long exceptEventMillis;
    private final Handler handler;
    private final HandlerThread handlerThread;
    private boolean isCanceled;
    private final long period;
    private final Runnable tick;
    private final TimeUnit timeUnit;

    static {
        TimerTask.Companion = new Companion(null);
    }

    public TimerTask(long v, long v1, TimeUnit timeUnit0, Runnable runnable0) {
        A.checkNotNullParameter(timeUnit0, "timeUnit");
        A.checkNotNullParameter(runnable0, "tick");
        super();
        this.period = v1;
        this.timeUnit = timeUnit0;
        this.tick = runnable0;
        HandlerThread handlerThread0 = new HandlerThread("Interval");
        this.handlerThread = handlerThread0;
        long v2 = SystemClock.elapsedRealtime();
        TimeUnit timeUnit1 = TimeUnit.MILLISECONDS;
        this.exceptEventMillis = timeUnit1.convert(v, timeUnit0) + v2;
        handlerThread0.start();
        Handler handler0 = new Handler(handlerThread0.getLooper());
        this.handler = handler0;
        handler0.postDelayed(this, timeUnit1.convert(v, timeUnit0));
    }

    public final void cancel() {
        Class class0 = TimerTask.class;
        __monitor_enter(class0);
        if(this.isCanceled) {
            __monitor_exit(class0);
            return;
        }
        this.isCanceled = true;
        __monitor_exit(class0);
        this.handler.removeCallbacks(this);
        this.handlerThread.quitSafely();
    }

    public static final TimerTask interval(Runnable runnable0, long v, long v1) {
        return Companion.interval$default(TimerTask.Companion, runnable0, v, v1, null, null, 24, null);
    }

    public static final TimerTask interval(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        return Companion.interval$default(TimerTask.Companion, runnable0, v, v1, timeUnit0, null, 16, null);
    }

    public static final TimerTask interval(Runnable runnable0, long v, long v1, TimeUnit timeUnit0, Handler handler0) {
        return TimerTask.Companion.interval(runnable0, v, v1, timeUnit0, handler0);
    }

    @Override
    public void run() {
        Class class0 = TimerTask.class;
        __monitor_enter(class0);
        if(this.isCanceled) {
            __monitor_exit(class0);
            return;
        }
        __monitor_exit(class0);
        long v = this.period;
        if(v >= 0L) {
            long v1 = this.exceptEventMillis;
            this.exceptEventMillis = TimeUnit.MILLISECONDS.convert(v, this.timeUnit) + v1;
        }
        this.tick.run();
        if(this.period >= 0L) {
            long v2 = this.exceptEventMillis;
            long v3 = SystemClock.elapsedRealtime();
            this.handler.postDelayed(this, v2 - v3);
        }
    }
}

