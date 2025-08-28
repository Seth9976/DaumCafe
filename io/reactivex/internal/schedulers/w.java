package io.reactivex.internal.schedulers;

import java.util.ArrayList;
import java.util.concurrent.ScheduledThreadPoolExecutor;

public final class w implements Runnable {
    @Override
    public void run() {
        for(Object object0: new ArrayList(y.b.keySet())) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor0 = (ScheduledThreadPoolExecutor)object0;
            if(scheduledThreadPoolExecutor0.isShutdown()) {
                y.b.remove(scheduledThreadPoolExecutor0);
            }
            else {
                scheduledThreadPoolExecutor0.purge();
            }
        }
    }
}

