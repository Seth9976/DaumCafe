package com.google.common.cache;

import com.google.common.base.j0;
import java.util.AbstractMap.SimpleImmutableEntry;

public final class RemovalNotification extends AbstractMap.SimpleImmutableEntry {
    private final RemovalCause cause;
    private static final long serialVersionUID;

    private RemovalNotification(Object object0, Object object1, RemovalCause removalCause0) {
        super(object0, object1);
        this.cause = (RemovalCause)j0.checkNotNull(removalCause0);
    }

    public static RemovalNotification create(Object object0, Object object1, RemovalCause removalCause0) {
        return new RemovalNotification(object0, object1, removalCause0);
    }

    public RemovalCause getCause() {
        return this.cause;
    }

    public boolean wasEvicted() {
        return this.cause.wasEvicted();
    }
}

