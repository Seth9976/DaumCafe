package B7;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.h;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public final class b implements a, io.reactivex.disposables.b {
    public LinkedList b;
    public volatile boolean c;

    public b() {
        super();
    }

    public b(Iterable iterable0) {
        super();
        N.requireNonNull(iterable0, "resources is null");
        this.b = new LinkedList();
        for(Object object0: iterable0) {
            N.requireNonNull(((io.reactivex.disposables.b)object0), "Disposable item is null");
            this.b.add(((io.reactivex.disposables.b)object0));
        }
    }

    public b(io.reactivex.disposables.b[] arr_b) {
        super();
        N.requireNonNull(arr_b, "resources is null");
        this.b = new LinkedList();
        for(int v = 0; v < arr_b.length; ++v) {
            io.reactivex.disposables.b b0 = arr_b[v];
            N.requireNonNull(b0, "Disposable item is null");
            this.b.add(b0);
        }
    }

    public static void a(LinkedList linkedList0) {
        if(linkedList0 == null) {
            return;
        }
        List list0 = null;
        for(Object object0: linkedList0) {
            io.reactivex.disposables.b b0 = (io.reactivex.disposables.b)object0;
            try {
                b0.dispose();
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                if(list0 == null) {
                    list0 = new ArrayList();
                }
                list0.add(throwable0);
            }
        }
        if(list0 != null) {
            if(list0.size() != 1) {
                throw new CompositeException(list0);
            }
            throw h.wrapOrThrow(((Throwable)list0.get(0)));
        }
        return;
    }

    @Override  // B7.a
    public boolean add(io.reactivex.disposables.b b0) {
        N.requireNonNull(b0, "d is null");
        if(!this.c) {
            __monitor_enter(this);
            try {
                if(!this.c) {
                    LinkedList linkedList0 = this.b;
                    if(linkedList0 == null) {
                        linkedList0 = new LinkedList();
                        this.b = linkedList0;
                    }
                    linkedList0.add(b0);
                    goto label_13;
                }
                goto label_15;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        label_13:
            __monitor_exit(this);
            return true;
        label_15:
            __monitor_exit(this);
        }
        b0.dispose();
        return false;
    }

    public boolean addAll(io.reactivex.disposables.b[] arr_b) {
        N.requireNonNull(arr_b, "ds is null");
        int v = 0;
        if(!this.c) {
            __monitor_enter(this);
            try {
                if(!this.c) {
                    LinkedList linkedList0 = this.b;
                    if(linkedList0 == null) {
                        linkedList0 = new LinkedList();
                        this.b = linkedList0;
                    }
                    while(true) {
                        if(v >= arr_b.length) {
                            goto label_18;
                        }
                        io.reactivex.disposables.b b0 = arr_b[v];
                        N.requireNonNull(b0, "d is null");
                        linkedList0.add(b0);
                        ++v;
                    }
                }
                goto label_20;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        label_18:
            __monitor_exit(this);
            return true;
        label_20:
            __monitor_exit(this);
        }
        for(int v1 = 0; v1 < arr_b.length; ++v1) {
            arr_b[v1].dispose();
        }
        return false;
    }

    public void clear() {
        if(this.c) {
            return;
        }
        __monitor_enter(this);
        if(this.c) {
            __monitor_exit(this);
            return;
        }
        LinkedList linkedList0 = this.b;
        this.b = null;
        __monitor_exit(this);
        b.a(linkedList0);
    }

    @Override  // B7.a
    public boolean delete(io.reactivex.disposables.b b0) {
        N.requireNonNull(b0, "Disposable item is null");
        if(this.c) {
            return false;
        }
        __monitor_enter(this);
        try {
            if(!this.c) {
                if(this.b != null && this.b.remove(b0)) {
                    goto label_10;
                }
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return true;
    label_12:
        __monitor_exit(this);
        return false;
    label_14:
        __monitor_exit(this);
        return false;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.c) {
            return;
        }
        __monitor_enter(this);
        if(this.c) {
            __monitor_exit(this);
            return;
        }
        this.c = true;
        LinkedList linkedList0 = this.b;
        this.b = null;
        __monitor_exit(this);
        b.a(linkedList0);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c;
    }

    @Override  // B7.a
    public boolean remove(io.reactivex.disposables.b b0) {
        if(this.delete(b0)) {
            b0.dispose();
            return true;
        }
        return false;
    }
}

