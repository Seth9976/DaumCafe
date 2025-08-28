package com.google.common.util.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock;

class CycleDetectingLockFactory.CycleDetectingReentrantWriteLock extends ReentrantReadWriteLock.WriteLock {
    final CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock readWriteLock;

    public CycleDetectingLockFactory.CycleDetectingReentrantWriteLock(G0 g00, CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock cycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock0) {
        G0.this = g00;
        super(cycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock0);
        this.readWriteLock = cycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock0;
    }

    @Override
    public void lock() {
        G0.a(G0.this, this.readWriteLock);
        try {
            super.lock();
        }
        catch(Throwable throwable0) {
            G0.b(this.readWriteLock);
            throw throwable0;
        }
        G0.b(this.readWriteLock);
    }

    @Override
    public void lockInterruptibly() {
        G0.a(G0.this, this.readWriteLock);
        try {
            super.lockInterruptibly();
        }
        catch(Throwable throwable0) {
            G0.b(this.readWriteLock);
            throw throwable0;
        }
        G0.b(this.readWriteLock);
    }

    @Override
    public boolean tryLock() {
        boolean z;
        G0.a(G0.this, this.readWriteLock);
        try {
            z = super.tryLock();
        }
        catch(Throwable throwable0) {
            G0.b(this.readWriteLock);
            throw throwable0;
        }
        G0.b(this.readWriteLock);
        return z;
    }

    @Override
    public boolean tryLock(long v, TimeUnit timeUnit0) {
        boolean z;
        G0.a(G0.this, this.readWriteLock);
        try {
            z = super.tryLock(v, timeUnit0);
        }
        catch(Throwable throwable0) {
            G0.b(this.readWriteLock);
            throw throwable0;
        }
        G0.b(this.readWriteLock);
        return z;
    }

    @Override
    public void unlock() {
        try {
            super.unlock();
        }
        catch(Throwable throwable0) {
            G0.b(this.readWriteLock);
            throw throwable0;
        }
        G0.b(this.readWriteLock);
    }
}

