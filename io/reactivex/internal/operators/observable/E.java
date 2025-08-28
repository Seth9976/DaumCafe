package io.reactivex.internal.operators.observable;

import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.h;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class e implements Iterator {
    public Object b;
    public final f c;

    public e(f f0) {
        super();
        this.c = f0;
    }

    @Override
    public boolean hasNext() {
        this.b = this.c.c;
        return !NotificationLite.isComplete(this.c.c);
    }

    @Override
    public Object next() {
        try {
            if(this.b == null) {
                this.b = this.c.c;
            }
            if(NotificationLite.isComplete(this.b)) {
                throw new NoSuchElementException();
            }
            if(NotificationLite.isError(this.b)) {
                throw h.wrapOrThrow(NotificationLite.getError(this.b));
            }
            Object object0 = this.b;
            this.b = null;
            return object0;
        }
        catch(Throwable throwable0) {
        }
        this.b = null;
        throw throwable0;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Read only iterator");
    }
}

