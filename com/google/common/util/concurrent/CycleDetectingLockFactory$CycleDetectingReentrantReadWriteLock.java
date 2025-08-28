package com.google.common.util.concurrent;

import com.google.common.base.j0;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

final class CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock extends ReentrantReadWriteLock implements C0 {
    private final D0 lockGraphNode;
    private final CycleDetectingLockFactory.CycleDetectingReentrantReadLock readLock;
    private final CycleDetectingLockFactory.CycleDetectingReentrantWriteLock writeLock;

    private CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock(G0 g00, D0 d00, boolean z) {
        super(z);
        this.readLock = new CycleDetectingLockFactory.CycleDetectingReentrantReadLock(g00, this);
        this.writeLock = new CycleDetectingLockFactory.CycleDetectingReentrantWriteLock(g00, this);
        this.lockGraphNode = (D0)j0.checkNotNull(d00);
    }

    public CycleDetectingLockFactory.CycleDetectingReentrantReadWriteLock(G0 g00, D0 d00, boolean z, B0 b00) {
        this(g00, d00, z);
    }

    @Override  // com.google.common.util.concurrent.C0
    public D0 getLockGraphNode() {
        return this.lockGraphNode;
    }

    @Override  // com.google.common.util.concurrent.C0
    public boolean isAcquiredByCurrentThread() {
        return this.isWriteLockedByCurrentThread() || this.getReadHoldCount() > 0;
    }

    @Override
    public Lock readLock() {
        return this.readLock();
    }

    @Override
    public ReentrantReadWriteLock.ReadLock readLock() {
        return this.readLock;
    }

    @Override
    public Lock writeLock() {
        return this.writeLock();
    }

    @Override
    public ReentrantReadWriteLock.WriteLock writeLock() {
        return this.writeLock;
    }
}

