package com.kakao.tv.player.utils.timer;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001D\u0010\r\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\r\u0010\u000EJ\r\u0010\u000F\u001A\u00020\u0006¢\u0006\u0004\b\u000F\u0010\bJ\r\u0010\u0010\u001A\u00020\u0006¢\u0006\u0004\b\u0010\u0010\bR\u0018\u0010\u0012\u001A\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/player/utils/timer/DynamicTimerTask;", "", "Ljava/lang/Runnable;", "task", "<init>", "(Ljava/lang/Runnable;)V", "Lkotlin/L;", "runNow", "()V", "", "delay", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "runDelayed", "(JLjava/util/concurrent/TimeUnit;)V", "reset", "release", "Lcom/kakao/tv/player/utils/timer/TimerTask;", "currentTimerTask", "Lcom/kakao/tv/player/utils/timer/TimerTask;", "Ljava/lang/Runnable;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class DynamicTimerTask {
    private TimerTask currentTimerTask;
    private final Runnable task;

    public DynamicTimerTask(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "task");
        super();
        this.task = runnable0;
    }

    public final void release() {
        TimerTask timerTask0 = this.currentTimerTask;
        if(timerTask0 != null) {
            timerTask0.cancel();
            this.currentTimerTask = null;
        }
    }

    public final void reset() {
        TimerTask timerTask0 = this.currentTimerTask;
        if(timerTask0 != null) {
            timerTask0.cancel();
        }
    }

    public final void runDelayed(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "timeUnit");
        TimerTask timerTask0 = this.currentTimerTask;
        if(timerTask0 != null) {
            timerTask0.cancel();
        }
        this.currentTimerTask = Companion.once$default(TimerTask.Companion, this.task, v, timeUnit0, null, 8, null);
    }

    public final void runNow() {
        this.runDelayed(0L, TimeUnit.MILLISECONDS);
    }
}

