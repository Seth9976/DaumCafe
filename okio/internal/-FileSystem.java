package okio.internal;

import U7.p;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.sequences.t;
import kotlin.sequences.v;
import okio.N;
import okio.V;
import okio.g0;
import okio.m;
import okio.x;

public abstract class -FileSystem {
    public static final Object collectRecursively(v v0, x x0, kotlin.collections.v v1, V v2, boolean z, boolean z1, d d0) {
        Iterator iterator0;
        boolean z6;
        boolean z5;
        V v11;
        kotlin.collections.v v10;
        boolean z2;
        v v6;
        x x1;
        kotlin.collections.v v5;
        okio.internal.-FileSystem.collectRecursively.1 -FileSystem$collectRecursively$10;
        if(d0 instanceof okio.internal.-FileSystem.collectRecursively.1) {
            -FileSystem$collectRecursively$10 = (okio.internal.-FileSystem.collectRecursively.1)d0;
            int v3 = -FileSystem$collectRecursively$10.label;
            if((v3 & 0x80000000) == 0) {
                -FileSystem$collectRecursively$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    boolean Z$0;
                    boolean Z$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return -FileSystem.collectRecursively(null, null, null, null, false, false, this);
                    }
                };
            }
            else {
                -FileSystem$collectRecursively$10.label = v3 ^ 0x80000000;
            }
        }
        else {
            -FileSystem$collectRecursively$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                boolean Z$0;
                boolean Z$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return -FileSystem.collectRecursively(null, null, null, null, false, false, this);
                }
            };
        }
        Object object0 = -FileSystem$collectRecursively$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        int v4 = 0;
        switch(-FileSystem$collectRecursively$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(z1) {
                    v5 = v1;
                }
                else {
                    -FileSystem$collectRecursively$10.L$0 = v0;
                    -FileSystem$collectRecursively$10.L$1 = x0;
                    v5 = v1;
                    -FileSystem$collectRecursively$10.L$2 = v5;
                    -FileSystem$collectRecursively$10.L$3 = v2;
                    -FileSystem$collectRecursively$10.Z$0 = z;
                    -FileSystem$collectRecursively$10.Z$1 = false;
                    -FileSystem$collectRecursively$10.label = 1;
                    if(v0.yield(v2, -FileSystem$collectRecursively$10) == object1) {
                        return object1;
                    }
                }
                x1 = x0;
                v6 = v0;
                z2 = z;
                goto label_43;
            }
            case 1: {
                boolean z3 = -FileSystem$collectRecursively$10.Z$1;
                boolean z4 = -FileSystem$collectRecursively$10.Z$0;
                V v7 = (V)-FileSystem$collectRecursively$10.L$3;
                v5 = (kotlin.collections.v)-FileSystem$collectRecursively$10.L$2;
                x1 = (x)-FileSystem$collectRecursively$10.L$1;
                v6 = (v)-FileSystem$collectRecursively$10.L$0;
                r.throwOnFailure(object0);
                z1 = z3;
                z2 = z4;
                v2 = v7;
            label_43:
                List list0 = x1.listOrNull(v2);
                if(list0 == null) {
                    list0 = h0.emptyList();
                }
                if(!list0.isEmpty()) {
                    V v8 = v2;
                    while(true) {
                        if(z2 && v5.contains(v8)) {
                            throw new IOException("symlink cycle at " + v2);
                        }
                        V v9 = -FileSystem.symlinkTarget(x1, v8);
                        if(v9 == null) {
                            if(!z2 && v4 != 0) {
                                break;
                            }
                            v5.addLast(v8);
                            try {
                                v10 = v5;
                                v11 = v2;
                                z5 = z2;
                                z6 = z1;
                                iterator0 = list0.iterator();
                                goto label_71;
                            }
                            catch(Throwable throwable0) {
                                v10.removeLast();
                                throw throwable0;
                            }
                        }
                        ++v4;
                        v8 = v9;
                    }
                }
                goto label_91;
            }
            case 2: {
                break;
            }
            case 3: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        z6 = -FileSystem$collectRecursively$10.Z$1;
        z5 = -FileSystem$collectRecursively$10.Z$0;
        iterator0 = (Iterator)-FileSystem$collectRecursively$10.L$4;
        v11 = (V)-FileSystem$collectRecursively$10.L$3;
        v10 = (kotlin.collections.v)-FileSystem$collectRecursively$10.L$2;
        x1 = (x)-FileSystem$collectRecursively$10.L$1;
        v6 = (v)-FileSystem$collectRecursively$10.L$0;
        try {
            r.throwOnFailure(object0);
            while(true) {
            label_71:
                if(!iterator0.hasNext()) {
                    goto label_88;
                }
                Object object2 = iterator0.next();
                -FileSystem$collectRecursively$10.L$0 = v6;
                -FileSystem$collectRecursively$10.L$1 = x1;
                -FileSystem$collectRecursively$10.L$2 = v10;
                -FileSystem$collectRecursively$10.L$3 = v11;
                -FileSystem$collectRecursively$10.L$4 = iterator0;
                -FileSystem$collectRecursively$10.Z$0 = z5;
                -FileSystem$collectRecursively$10.Z$1 = z6;
                -FileSystem$collectRecursively$10.label = 2;
                if(-FileSystem.collectRecursively(v6, x1, v10, ((V)object2), z5, z6, -FileSystem$collectRecursively$10) == object1) {
                    break;
                }
            }
            return object1;
        }
        catch(Throwable throwable0) {
            v10.removeLast();
            throw throwable0;
        }
    label_88:
        v10.removeLast();
        z1 = z6;
        v2 = v11;
    label_91:
        if(z1) {
            -FileSystem$collectRecursively$10.L$0 = null;
            -FileSystem$collectRecursively$10.L$1 = null;
            -FileSystem$collectRecursively$10.L$2 = null;
            -FileSystem$collectRecursively$10.L$3 = null;
            -FileSystem$collectRecursively$10.L$4 = null;
            -FileSystem$collectRecursively$10.label = 3;
            return v6.yield(v2, -FileSystem$collectRecursively$10) == object1 ? object1 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    public static final void commonCopy(x x0, V v0, V v1) {
        Long long1;
        Throwable throwable4;
        Long long0;
        m m0;
        A.checkNotNullParameter(x0, "<this>");
        A.checkNotNullParameter(v0, "source");
        A.checkNotNullParameter(v1, "target");
        g0 g00 = x0.source(v0);
        Throwable throwable0 = null;
        try {
            m0 = N.buffer(x0.sink(v1));
        }
        catch(Throwable throwable1) {
            goto label_27;
        }
        try {
            long0 = m0.writeAll(g00);
        }
        catch(Throwable throwable2) {
            if(m0 != null) {
                try {
                    m0.close();
                }
                catch(Throwable throwable3) {
                    try {
                        g.addSuppressed(throwable2, throwable3);
                        throwable4 = throwable2;
                        long0 = null;
                        goto label_21;
                    }
                    catch(Throwable throwable1) {
                        goto label_27;
                    }
                }
            }
            throwable4 = throwable2;
            long0 = null;
            goto label_21;
        }
        try {
            m0.close();
            throwable4 = null;
        }
        catch(Throwable throwable4) {
        }
        try {
        label_21:
            if(throwable4 != null) {
                throw throwable4;
            }
            A.checkNotNull(long0);
            long1 = long0.longValue();
            goto label_35;
        label_27:
            if(g00 != null) {
                goto label_28;
            }
            throwable0 = throwable1;
            long1 = null;
            goto label_39;
        }
        catch(Throwable throwable1) {
            goto label_27;
        }
        try {
        label_28:
            g00.close();
        }
        catch(Throwable throwable5) {
            g.addSuppressed(throwable1, throwable5);
        }
        throwable0 = throwable1;
        long1 = null;
        goto label_39;
    label_35:
        if(g00 != null) {
            try {
                g00.close();
            }
            catch(Throwable throwable0) {
            }
        }
    label_39:
        if(throwable0 != null) {
            throw throwable0;
        }
        A.checkNotNull(long1);
    }

    public static final void commonCreateDirectories(x x0, V v0, boolean z) {
        A.checkNotNullParameter(x0, "<this>");
        A.checkNotNullParameter(v0, "dir");
        kotlin.collections.v v1 = new kotlin.collections.v();
        for(V v2 = v0; v2 != null && !x0.exists(v2); v2 = v2.parent()) {
            v1.addFirst(v2);
        }
        if(z && v1.isEmpty()) {
            throw new IOException(v0 + " already exists.");
        }
        for(Object object0: v1) {
            x0.createDirectory(((V)object0));
        }
    }

    public static final void commonDeleteRecursively(x x0, V v0, boolean z) {
        A.checkNotNullParameter(x0, "<this>");
        A.checkNotNullParameter(v0, "fileOrDirectory");
        Iterator iterator0 = kotlin.sequences.x.sequence(new p(x0, v0, null) {
            final V $fileOrDirectory;
            final x $this_commonDeleteRecursively;
            private Object L$0;
            int label;

            {
                this.$this_commonDeleteRecursively = x0;
                this.$fileOrDirectory = v0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new okio.internal.-FileSystem.commonDeleteRecursively.sequence.1(this.$this_commonDeleteRecursively, this.$fileOrDirectory, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((okio.internal.-FileSystem.commonDeleteRecursively.sequence.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v v0 = (v)this.L$0;
                        kotlin.collections.v v1 = new kotlin.collections.v();
                        this.label = 1;
                        return -FileSystem.collectRecursively(v0, this.$this_commonDeleteRecursively, v1, this.$fileOrDirectory, false, true, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }).iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            x0.delete(((V)object0), z && !iterator0.hasNext());
        }
    }

    public static final boolean commonExists(x x0, V v0) {
        A.checkNotNullParameter(x0, "<this>");
        A.checkNotNullParameter(v0, "path");
        return x0.metadataOrNull(v0) != null;
    }

    public static final t commonListRecursively(x x0, V v0, boolean z) {
        A.checkNotNullParameter(x0, "<this>");
        A.checkNotNullParameter(v0, "dir");
        return kotlin.sequences.x.sequence(new p(v0, x0, z, null) {
            final V $dir;
            final boolean $followSymlinks;
            final x $this_commonListRecursively;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$dir = v0;
                this.$this_commonListRecursively = x0;
                this.$followSymlinks = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new okio.internal.-FileSystem.commonListRecursively.1(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((okio.internal.-FileSystem.commonListRecursively.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Iterator iterator0;
                kotlin.collections.v v3;
                v v2;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v v0 = (v)this.L$0;
                        kotlin.collections.v v1 = new kotlin.collections.v();
                        v1.addLast(this.$dir);
                        v2 = v0;
                        v3 = v1;
                        iterator0 = this.$this_commonListRecursively.list(this.$dir).iterator();
                        break;
                    }
                    case 1: {
                        iterator0 = (Iterator)this.L$2;
                        kotlin.collections.v v4 = (kotlin.collections.v)this.L$1;
                        v v5 = (v)this.L$0;
                        r.throwOnFailure(object0);
                        v3 = v4;
                        v2 = v5;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(iterator0.hasNext()) {
                    Object object2 = iterator0.next();
                    this.L$0 = v2;
                    this.L$1 = v3;
                    this.L$2 = iterator0;
                    this.label = 1;
                    if(-FileSystem.collectRecursively(v2, this.$this_commonListRecursively, v3, ((V)object2), this.$followSymlinks, false, this) == object1) {
                        return object1;
                    }
                    if(false) {
                        break;
                    }
                }
                return L.INSTANCE;
            }
        });
    }

    public static final okio.v commonMetadata(x x0, V v0) {
        A.checkNotNullParameter(x0, "<this>");
        A.checkNotNullParameter(v0, "path");
        okio.v v1 = x0.metadataOrNull(v0);
        if(v1 == null) {
            throw new FileNotFoundException("no such file: " + v0);
        }
        return v1;
    }

    public static final V symlinkTarget(x x0, V v0) {
        A.checkNotNullParameter(x0, "<this>");
        A.checkNotNullParameter(v0, "path");
        V v1 = x0.metadata(v0).getSymlinkTarget();
        if(v1 == null) {
            return null;
        }
        V v2 = v0.parent();
        A.checkNotNull(v2);
        return v2.resolve(v1);
    }
}

