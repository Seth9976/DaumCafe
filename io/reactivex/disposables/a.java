package io.reactivex.disposables;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.h;
import io.reactivex.internal.util.l;
import java.util.ArrayList;
import java.util.List;

public final class a implements B7.a, b {
    public l b;
    public volatile boolean c;

    public a() {
        super();
    }

    public a(Iterable iterable0) {
        super();
        N.requireNonNull(iterable0, "disposables is null");
        this.b = new l();
        for(Object object0: iterable0) {
            N.requireNonNull(((b)object0), "A Disposable item in the disposables sequence is null");
            this.b.add(((b)object0));
        }
    }

    public a(b[] arr_b) {
        super();
        N.requireNonNull(arr_b, "disposables is null");
        this.b = new l(arr_b.length + 1);
        for(int v = 0; v < arr_b.length; ++v) {
            b b0 = arr_b[v];
            N.requireNonNull(b0, "A Disposable in the disposables array is null");
            this.b.add(b0);
        }
    }

    public static void a(l l0) {
        if(l0 == null) {
            return;
        }
        Object[] arr_object = l0.keys();
        List list0 = null;
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(object0 instanceof b) {
                try {
                    ((b)object0).dispose();
                }
                catch(Throwable throwable0) {
                    c.throwIfFatal(throwable0);
                    if(list0 == null) {
                        list0 = new ArrayList();
                    }
                    list0.add(throwable0);
                }
            }
        }
        if(list0 != null) {
            if(list0.size() == 1) {
                throw h.wrapOrThrow(((Throwable)list0.get(0)));
            }
            throw new CompositeException(list0);
        }
        return;
    }

    @Override  // B7.a
    public boolean add(b b0) {
        N.requireNonNull(b0, "disposable is null");
        if(!this.c) {
            __monitor_enter(this);
            try {
                if(!this.c) {
                    l l0 = this.b;
                    if(l0 == null) {
                        l0 = new l();
                        this.b = l0;
                    }
                    l0.add(b0);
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

    public boolean addAll(b[] arr_b) {
        N.requireNonNull(arr_b, "disposables is null");
        int v = 0;
        if(!this.c) {
            __monitor_enter(this);
            try {
                if(!this.c) {
                    l l0 = this.b;
                    if(l0 == null) {
                        l0 = new l(arr_b.length + 1);
                        this.b = l0;
                    }
                    while(true) {
                        if(v >= arr_b.length) {
                            goto label_18;
                        }
                        b b0 = arr_b[v];
                        N.requireNonNull(b0, "A Disposable in the disposables array is null");
                        l0.add(b0);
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
        l l0 = this.b;
        this.b = null;
        __monitor_exit(this);
        a.a(l0);
    }

    @Override  // B7.a
    public boolean delete(b b0) {
        N.requireNonNull(b0, "disposables is null");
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
        l l0 = this.b;
        this.b = null;
        __monitor_exit(this);
        a.a(l0);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c;
    }

    @Override  // B7.a
    public boolean remove(b b0) {
        if(this.delete(b0)) {
            b0.dispose();
            return true;
        }
        return false;
    }

    public int size() {
        int v = 0;
        if(this.c) {
            return 0;
        }
        __monitor_enter(this);
        if(!this.c) {
            l l0 = this.b;
            if(l0 != null) {
                try {
                    v = l0.size();
                }
                catch(Throwable throwable0) {
                    __monitor_exit(this);
                    throw throwable0;
                }
            }
            __monitor_exit(this);
            return v;
        }
        __monitor_exit(this);
        return 0;
    }
}

