package androidx.compose.foundation.gestures;

import O.l;
import Z7.q;
import androidx.compose.runtime.collection.e;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.r;

public final class BringIntoViewRequestPriorityQueue {
    public static final int $stable;
    public final e a;

    static {
        BringIntoViewRequestPriorityQueue.$stable = e.$stable;
    }

    public BringIntoViewRequestPriorityQueue() {
        super();
        this.a = new e(new j[16], 0);
    }

    public final void cancelAndRemoveAll(Throwable throwable0) {
        e e0 = this.a;
        int v = e0.getSize();
        r[] arr_r = new r[v];
        for(int v2 = 0; v2 < v; ++v2) {
            arr_r[v2] = ((j)e0.getContent()[v2]).getContinuation();
        }
        for(int v1 = 0; v1 < v; ++v1) {
            arr_r[v1].cancel(throwable0);
        }
        if(!e0.isEmpty()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    public final boolean enqueue(j j0) {
        l l0 = (l)j0.getCurrentBounds().invoke();
        if(l0 == null) {
            j0.getContinuation().resumeWith(L.INSTANCE);
            return false;
        }
        j0.getContinuation().invokeOnCancellation(new U7.l(j0) {
            final j $request;

            {
                BringIntoViewRequestPriorityQueue.this = bringIntoViewRequestPriorityQueue0;
                this.$request = j0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                BringIntoViewRequestPriorityQueue.this.a.remove(this.$request);
            }
        });
        e e0 = this.a;
        q q0 = new q(0, e0.getSize() - 1);
        int v = q0.getFirst();
        int v1 = q0.getLast();
        if(v <= v1) {
            while(true) {
                l l1 = (l)((j)e0.getContent()[v1]).getCurrentBounds().invoke();
                if(l1 != null) {
                    l l2 = l0.intersect(l1);
                    if(A.areEqual(l2, l0)) {
                        e0.add(v1 + 1, j0);
                        return true;
                    }
                    if(!A.areEqual(l2, l1)) {
                        CancellationException cancellationException0 = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                        int v2 = e0.getSize() - 1;
                        if(v2 <= v1) {
                            while(true) {
                                ((j)e0.getContent()[v1]).getContinuation().cancel(cancellationException0);
                                if(v2 == v1) {
                                    break;
                                }
                                ++v2;
                            }
                        }
                    }
                }
                if(v1 == v) {
                    break;
                }
                --v1;
            }
        }
        e0.add(0, j0);
        return true;
    }

    public final void forEachFromSmallest(U7.l l0) {
        e e0 = this.a;
        int v = e0.getSize();
        if(v > 0) {
            int v1 = v - 1;
            Object[] arr_object = e0.getContent();
            while(true) {
                l0.invoke(((j)arr_object[v1]).getCurrentBounds().invoke());
                --v1;
                if(v1 < 0) {
                    break;
                }
            }
        }
    }

    public final int getSize() {
        return this.a.getSize();
    }

    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    public final void resumeAndRemoveAll() {
        e e0 = this.a;
        q q0 = new q(0, e0.getSize() - 1);
        int v = q0.getFirst();
        int v1 = q0.getLast();
        if(v <= v1) {
            while(true) {
                ((j)e0.getContent()[v]).getContinuation().resumeWith(L.INSTANCE);
                if(v == v1) {
                    break;
                }
                ++v;
            }
        }
        e0.clear();
    }

    public final void resumeAndRemoveWhile(U7.l l0) {
        while(this.a.isNotEmpty() && ((Boolean)l0.invoke(((j)this.a.last()).getCurrentBounds().invoke())).booleanValue()) {
            ((j)this.a.removeAt(this.a.getSize() - 1)).getContinuation().resumeWith(L.INSTANCE);
        }
    }
}

