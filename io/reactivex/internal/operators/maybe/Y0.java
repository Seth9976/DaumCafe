package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.util.AtomicThrowable;
import oe.c;
import v7.j;
import v7.q;
import v7.w;

public final class y0 extends j {
    public final w[] c;

    public y0(w[] arr_w) {
        super();
        this.c = arr_w;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        w[] arr_w = this.c;
        MaybeMergeArray.MpscFillOnceSimpleQueue maybeMergeArray$MpscFillOnceSimpleQueue0 = arr_w.length <= j.bufferSize() ? new MaybeMergeArray.MpscFillOnceSimpleQueue(arr_w.length) : new MaybeMergeArray.ClqSimpleQueue();
        MaybeMergeArray.MergeMaybeObserver maybeMergeArray$MergeMaybeObserver0 = new MaybeMergeArray.MergeMaybeObserver(c0, arr_w.length, maybeMergeArray$MpscFillOnceSimpleQueue0);
        c0.onSubscribe(maybeMergeArray$MergeMaybeObserver0);
        AtomicThrowable atomicThrowable0 = maybeMergeArray$MergeMaybeObserver0.error;
        for(int v = 0; v < arr_w.length; ++v) {
            w w0 = arr_w[v];
            if(maybeMergeArray$MergeMaybeObserver0.isCancelled() || atomicThrowable0.get() != null) {
                break;
            }
            ((q)w0).subscribe(maybeMergeArray$MergeMaybeObserver0);
        }
    }
}

