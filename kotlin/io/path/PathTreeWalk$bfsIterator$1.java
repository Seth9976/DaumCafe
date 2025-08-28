package kotlin.io.path;

import O7.d;
import U7.p;
import java.nio.file.FileSystemLoopException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.r;
import kotlin.sequences.v;

@d(c = "kotlin.io.path.PathTreeWalk$bfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {0xBF, 0xC5}, m = "invokeSuspend", n = {"$this$iterator", "queue", "entriesReader", "pathNode", "this_$iv", "$this$yieldIfNeeded$iv", "path$iv", "$i$f$yieldIfNeeded", "$this$iterator", "queue", "entriesReader", "pathNode", "this_$iv", "$this$yieldIfNeeded$iv", "path$iv", "$i$f$yieldIfNeeded"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Ljava/nio/file/Path;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PathTreeWalk.bfsIterator.1 extends RestrictedSuspendLambda implements p {
    int I$0;
    private Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;

    public PathTreeWalk.bfsIterator.1(k k0, kotlin.coroutines.d d0) {
        k.this = k0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new PathTreeWalk.bfsIterator.1(k.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((v)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(v v0, kotlin.coroutines.d d0) {
        return ((PathTreeWalk.bfsIterator.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        kotlin.collections.v v4;
        c c1;
        i i0;
        k k0;
        Path path0;
        kotlin.collections.v v2;
        c c0;
        v v0 = (v)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                kotlin.collections.v v1 = new kotlin.collections.v();
                c0 = new c(k.access$getFollowLinks(k.this));
                v1.addLast(new i(k.access$getStart$p(k.this), l.access$keyOf(k.access$getStart$p(k.this), k.access$getLinkOptions(k.this)), null));
                v2 = v1;
                break;
            }
            case 1: {
                path0 = (Path)this.L$6;
                v v3 = (v)this.L$5;
                k0 = (k)this.L$4;
                i0 = (i)this.L$3;
                c1 = (c)this.L$2;
                v4 = (kotlin.collections.v)this.L$1;
                r.throwOnFailure(object0);
                goto label_51;
            }
            case 2: {
                Path path1 = (Path)this.L$6;
                v v5 = (v)this.L$5;
                k k1 = (k)this.L$4;
                i i1 = (i)this.L$3;
                c0 = (c)this.L$2;
                v2 = (kotlin.collections.v)this.L$1;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(!v2.isEmpty()) {
            i0 = (i)v2.removeFirst();
            k k2 = k.this;
            Path path2 = i0.getPath();
            if(i0.getParent() != null) {
                PathsKt__PathRecursiveFunctionsKt.checkFileName(path2);
            }
            LinkOption[] arr_linkOption = k.access$getLinkOptions(k2);
            LinkOption[] arr_linkOption1 = (LinkOption[])Arrays.copyOf(arr_linkOption, arr_linkOption.length);
            if(Files.isDirectory(path2, ((LinkOption[])Arrays.copyOf(arr_linkOption1, arr_linkOption1.length)))) {
                if(l.access$createsCycle(i0)) {
                    throw new FileSystemLoopException(path2.toString());
                }
                if(k.access$getIncludeDirectories(k2)) {
                    this.L$0 = v0;
                    this.L$1 = v2;
                    this.L$2 = c0;
                    this.L$3 = i0;
                    this.L$4 = k2;
                    this.L$5 = null;
                    this.L$6 = path2;
                    this.I$0 = 0;
                    this.label = 1;
                    if(v0.yield(path2, this) == object1) {
                        return object1;
                    }
                    v4 = v2;
                    k0 = k2;
                    c1 = c0;
                    path0 = path2;
                label_51:
                    k2 = k0;
                    v2 = v4;
                    path2 = path0;
                    c0 = c1;
                }
                LinkOption[] arr_linkOption2 = k.access$getLinkOptions(k2);
                LinkOption[] arr_linkOption3 = (LinkOption[])Arrays.copyOf(arr_linkOption2, arr_linkOption2.length);
                if(!Files.isDirectory(path2, ((LinkOption[])Arrays.copyOf(arr_linkOption3, arr_linkOption3.length)))) {
                    continue;
                }
                v2.addAll(c0.readEntries(i0));
                continue;
            }
            if(!Files.exists(path2, ((LinkOption[])Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1)))) {
                continue;
            }
            this.L$0 = v0;
            this.L$1 = v2;
            this.L$2 = c0;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.L$6 = null;
            this.I$0 = 0;
            this.label = 2;
            if(v0.yield(path2, this) != object1) {
                continue;
            }
            return object1;
        }
        return L.INSTANCE;
    }
}

