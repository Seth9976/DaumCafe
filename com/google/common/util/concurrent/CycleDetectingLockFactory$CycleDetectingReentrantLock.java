package com.google.common.util.concurrent;

import com.google.common.base.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

final class CycleDetectingLockFactory.CycleDetectingReentrantLock extends ReentrantLock implements C0 {
    private final D0 lockGraphNode;

    private CycleDetectingLockFactory.CycleDetectingReentrantLock(G0 g00, D0 d00, boolean z) {
        G0.this = g00;
        super(z);
        this.lockGraphNode = (D0)j0.checkNotNull(d00);
    }

    public CycleDetectingLockFactory.CycleDetectingReentrantLock(G0 g00, D0 d00, boolean z, B0 b00) {
        this(g00, d00, z);
    }

    @Override  // com.google.common.util.concurrent.C0
    public D0 getLockGraphNode() {
        return this.lockGraphNode;
    }

    @Override  // com.google.common.util.concurrent.C0
    public boolean isAcquiredByCurrentThread() {
        return this.isHeldByCurrentThread();
    }

    @Override
    public void lock() {
        G0.a(G0.this, this);
        try {
            super.lock();
        }
        catch(Throwable throwable0) {
            G0.b(this);
            throw throwable0;
        }
        G0.b(this);
    }

    @Override
    public void lockInterruptibly() {
        G0.a(G0.this, this);
        try {
            super.lockInterruptibly();
        }
        catch(Throwable throwable0) {
            G0.b(this);
            throw throwable0;
        }
        G0.b(this);
    }

    @Override
    public boolean tryLock() {
        boolean z;
        G0.a(G0.this, this);
        try {
            z = super.tryLock();
        }
        catch(Throwable throwable0) {
            G0.b(this);
            throw throwable0;
        }
        G0.b(this);
        return z;
    }

    @Override
    public boolean tryLock(long v, TimeUnit timeUnit0) {
        boolean z;
        G0.a(G0.this, this);
        try {
            z = super.tryLock(v, timeUnit0);
        }
        catch(Throwable throwable0) {
            G0.b(this);
            throw throwable0;
        }
        G0.b(this);
        return z;
    }

    @Override
    public void unlock() {
        try {
            super.unlock();
        }
        catch(Throwable throwable0) {
            G0.b(this);
            throw throwable0;
        }
        G0.b(this);
    }
}

