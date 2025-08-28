package androidx.work;

import X1.b;
import android.net.Network;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

public final class WorkerParameters {
    public final UUID a;
    public final m b;
    public final HashSet c;
    public final f0 d;
    public final int e;
    public final Executor f;
    public final b g;
    public final e0 h;
    public final M i;
    public final o j;
    public final int k;

    public WorkerParameters(UUID uUID0, m m0, Collection collection0, f0 f00, int v, int v1, Executor executor0, b b0, e0 e00, M m1, o o0) {
        super();
        this.a = uUID0;
        this.b = m0;
        this.c = new HashSet(collection0);
        this.d = f00;
        this.e = v;
        this.k = v1;
        this.f = executor0;
        this.g = b0;
        this.h = e00;
        this.i = m1;
        this.j = o0;
    }

    public Executor getBackgroundExecutor() {
        return this.f;
    }

    public o getForegroundUpdater() {
        return this.j;
    }

    public int getGeneration() {
        return this.k;
    }

    public UUID getId() {
        return this.a;
    }

    public m getInputData() {
        return this.b;
    }

    public Network getNetwork() {
        return this.d.network;
    }

    public M getProgressUpdater() {
        return this.i;
    }

    public int getRunAttemptCount() {
        return this.e;
    }

    public f0 getRuntimeExtras() {
        return this.d;
    }

    public Set getTags() {
        return this.c;
    }

    public b getTaskExecutor() {
        return this.g;
    }

    public List getTriggeredContentAuthorities() {
        return this.d.triggeredContentAuthorities;
    }

    public List getTriggeredContentUris() {
        return this.d.triggeredContentUris;
    }

    public e0 getWorkerFactory() {
        return this.h;
    }
}

