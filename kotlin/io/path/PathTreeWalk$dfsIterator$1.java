package kotlin.io.path;

import O7.d;
import U7.p;
import java.nio.file.FileSystemLoopException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.sequences.v;

@d(c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {0xBF, 0xC5, 210, 0xD8}, m = "invokeSuspend", n = {"$this$iterator", "stack", "entriesReader", "startNode", "this_$iv", "$this$yieldIfNeeded$iv", "path$iv", "$i$f$yieldIfNeeded", "$this$iterator", "stack", "entriesReader", "startNode", "this_$iv", "$this$yieldIfNeeded$iv", "path$iv", "$i$f$yieldIfNeeded", "$this$iterator", "stack", "entriesReader", "startNode", "topNode", "topIterator", "pathNode", "this_$iv", "$this$yieldIfNeeded$iv", "path$iv", "$i$f$yieldIfNeeded", "$this$iterator", "stack", "entriesReader", "startNode", "topNode", "topIterator", "pathNode", "this_$iv", "$this$yieldIfNeeded$iv", "path$iv", "$i$f$yieldIfNeeded"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0"})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Ljava/nio/file/Path;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PathTreeWalk.dfsIterator.1 extends RestrictedSuspendLambda implements p {
    int I$0;
    private Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    public PathTreeWalk.dfsIterator.1(k k0, kotlin.coroutines.d d0) {
        k.this = k0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new PathTreeWalk.dfsIterator.1(k.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((v)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(v v0, kotlin.coroutines.d d0) {
        return ((PathTreeWalk.dfsIterator.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        kotlin.collections.v v3;
        c c0;
        i i4;
        i i2;
        k k1;
        Path path1;
        kotlin.collections.v v5;
        c c1;
        i i5;
        kotlin.collections.v v7;
        c c2;
        i i6;
        k k3;
        Path path3;
        v v0 = (v)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                v5 = new kotlin.collections.v();
                c c3 = new c(k.access$getFollowLinks(k.this));
                LinkOption[] arr_linkOption = k.access$getLinkOptions(k.this);
                Object object2 = l.access$keyOf(k.access$getStart$p(k.this), arr_linkOption);
                i i7 = new i(k.access$getStart$p(k.this), object2, null);
                k k4 = k.this;
                Path path4 = i7.getPath();
                if(i7.getParent() != null) {
                    PathsKt__PathRecursiveFunctionsKt.checkFileName(path4);
                }
                LinkOption[] arr_linkOption1 = k.access$getLinkOptions(k4);
                LinkOption[] arr_linkOption2 = (LinkOption[])Arrays.copyOf(arr_linkOption1, arr_linkOption1.length);
                if(Files.isDirectory(path4, ((LinkOption[])Arrays.copyOf(arr_linkOption2, arr_linkOption2.length)))) {
                    if(l.access$createsCycle(i7)) {
                        throw new FileSystemLoopException(path4.toString());
                    }
                    if(k.access$getIncludeDirectories(k4)) {
                        this.L$0 = v0;
                        this.L$1 = v5;
                        this.L$2 = c3;
                        this.L$3 = i7;
                        this.L$4 = k4;
                        this.L$5 = null;
                        this.L$6 = path4;
                        this.I$0 = 0;
                        this.label = 1;
                        if(v0.yield(path4, this) == object1) {
                            return object1;
                        }
                        k3 = k4;
                        v7 = v5;
                        i6 = i7;
                        c2 = c3;
                        path3 = path4;
                    label_69:
                        path4 = path3;
                        c3 = c2;
                        i7 = i6;
                        v5 = v7;
                        k4 = k3;
                    }
                    LinkOption[] arr_linkOption3 = k.access$getLinkOptions(k4);
                    LinkOption[] arr_linkOption4 = (LinkOption[])Arrays.copyOf(arr_linkOption3, arr_linkOption3.length);
                    if(Files.isDirectory(path4, ((LinkOption[])Arrays.copyOf(arr_linkOption4, arr_linkOption4.length)))) {
                        i7.setContentIterator(c3.readEntries(i7).iterator());
                        v5.addLast(i7);
                    }
                }
                else if(Files.exists(path4, ((LinkOption[])Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1)))) {
                    this.L$0 = v0;
                    this.L$1 = v5;
                    this.L$2 = c3;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.I$0 = 0;
                    this.label = 2;
                    if(v0.yield(path4, this) == object1) {
                        return object1;
                    }
                }
                c1 = c3;
                i5 = i7;
                break;
            }
            case 1: {
                path3 = (Path)this.L$6;
                v v6 = (v)this.L$5;
                k3 = (k)this.L$4;
                i6 = (i)this.L$3;
                c2 = (c)this.L$2;
                v7 = (kotlin.collections.v)this.L$1;
                r.throwOnFailure(object0);
                goto label_69;
            }
            case 2: {
                Path path2 = (Path)this.L$6;
                v v4 = (v)this.L$5;
                k k2 = (k)this.L$4;
            label_25:
                i5 = (i)this.L$3;
                c1 = (c)this.L$2;
                v5 = (kotlin.collections.v)this.L$1;
                r.throwOnFailure(object0);
                break;
            }
            case 3: {
                path1 = (Path)this.L$9;
                v v2 = (v)this.L$8;
                k1 = (k)this.L$7;
                i2 = (i)this.L$6;
                Iterator iterator1 = (Iterator)this.L$5;
                i i3 = (i)this.L$4;
                i4 = (i)this.L$3;
                c0 = (c)this.L$2;
                v3 = (kotlin.collections.v)this.L$1;
                r.throwOnFailure(object0);
                goto label_130;
            }
            case 4: {
                Path path0 = (Path)this.L$9;
                v v1 = (v)this.L$8;
                k k0 = (k)this.L$7;
                i i0 = (i)this.L$6;
                Iterator iterator0 = (Iterator)this.L$5;
                i i1 = (i)this.L$4;
                goto label_25;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(!v5.isEmpty()) {
            Iterator iterator2 = ((i)v5.last()).getContentIterator();
            A.checkNotNull(iterator2);
            if(iterator2.hasNext()) {
                Object object3 = iterator2.next();
                i i8 = (i)object3;
                k k5 = k.this;
                Path path5 = i8.getPath();
                if(i8.getParent() != null) {
                    PathsKt__PathRecursiveFunctionsKt.checkFileName(path5);
                }
                LinkOption[] arr_linkOption5 = k.access$getLinkOptions(k5);
                LinkOption[] arr_linkOption6 = (LinkOption[])Arrays.copyOf(arr_linkOption5, arr_linkOption5.length);
                if(Files.isDirectory(path5, ((LinkOption[])Arrays.copyOf(arr_linkOption6, arr_linkOption6.length)))) {
                    if(l.access$createsCycle(i8)) {
                        throw new FileSystemLoopException(path5.toString());
                    }
                    if(k.access$getIncludeDirectories(k5)) {
                        this.L$0 = v0;
                        this.L$1 = v5;
                        this.L$2 = c1;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = i8;
                        this.L$7 = k5;
                        this.L$8 = null;
                        this.L$9 = path5;
                        this.I$0 = 0;
                        this.label = 3;
                        if(v0.yield(path5, this) == object1) {
                            return object1;
                        }
                        i4 = i5;
                        c0 = c1;
                        k1 = k5;
                        path1 = path5;
                        v3 = v5;
                        i2 = i8;
                    label_130:
                        path5 = path1;
                        k5 = k1;
                        i5 = i4;
                        c1 = c0;
                        i8 = i2;
                        v5 = v3;
                    }
                    LinkOption[] arr_linkOption7 = k.access$getLinkOptions(k5);
                    LinkOption[] arr_linkOption8 = (LinkOption[])Arrays.copyOf(arr_linkOption7, arr_linkOption7.length);
                    if(!Files.isDirectory(path5, ((LinkOption[])Arrays.copyOf(arr_linkOption8, arr_linkOption8.length)))) {
                        continue;
                    }
                    i8.setContentIterator(c1.readEntries(i8).iterator());
                    v5.addLast(i8);
                    continue;
                }
                else {
                    if(!Files.exists(path5, ((LinkOption[])Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1)))) {
                        continue;
                    }
                    this.L$0 = v0;
                    this.L$1 = v5;
                    this.L$2 = c1;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.L$7 = null;
                    this.L$8 = null;
                    this.L$9 = null;
                    this.I$0 = 0;
                    this.label = 4;
                    if(v0.yield(path5, this) != object1) {
                        continue;
                    }
                    return object1;
                }
            }
            v5.removeLast();
        }
        return L.INSTANCE;
    }
}

