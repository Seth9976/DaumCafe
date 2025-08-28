package kotlin.io.path;

import U7.p;
import U7.q;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.g;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.z;

public class PathsKt__PathRecursiveFunctionsKt extends m {
    public PathsKt__PathRecursiveFunctionsKt() {
        super();
    }

    public static final void a(Path path0, Path path1) {
        if(!Files.isSymbolicLink(path0) && Files.isSameFile(path0, path1)) {
            throw new FileSystemLoopException(path0.toString());
        }
    }

    public static final FileVisitResult access$copyToRecursively$copy(ArrayList arrayList0, q q0, Path path0, Path path1, Path path2, q q1, Path path3, BasicFileAttributes basicFileAttributes0) {
        return PathsKt__PathRecursiveFunctionsKt.b(arrayList0, q0, path0, path1, path2, q1, path3);
    }

    public static final FileVisitResult b(ArrayList arrayList0, q q0, Path path0, Path path1, Path path2, q q1, Path path3) {
        try {
            if(!arrayList0.isEmpty()) {
                PathsKt__PathRecursiveFunctionsKt.checkFileName(path3);
                Object object0 = s0.last(arrayList0);
                A.checkNotNullExpressionValue(object0, "last(...)");
                PathsKt__PathRecursiveFunctionsKt.a(path3, ((Path)object0));
            }
            Path path4 = PathsKt__PathRecursiveFunctionsKt.c(path0, path1, path2, path3);
            switch(kotlin.io.path.q.$EnumSwitchMapping$0[((CopyActionResult)q0.invoke(b.INSTANCE, path3, path4)).ordinal()]) {
                case 1: {
                    return FileVisitResult.CONTINUE;
                }
                case 2: {
                    return FileVisitResult.TERMINATE;
                }
                case 3: {
                    return FileVisitResult.SKIP_SUBTREE;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        catch(Exception exception0) {
            return PathsKt__PathRecursiveFunctionsKt.d(q1, path0, path1, path2, path3, exception0);
        }
    }

    public static final Path c(Path path0, Path path1, Path path2, Path path3) {
        Path path4 = path1.resolve(t.relativeTo(path3, path0).toString());
        if(!path4.normalize().startsWith(path2)) {
            throw new IllegalFileNameException(path3, path4, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
        }
        A.checkNotNull(path4);
        return path4;
    }

    public static final void checkFileName(Path path0) {
        A.checkNotNullParameter(path0, "<this>");
        switch(t.getName(path0)) {
            case ".": 
            case "..": 
            case "../": 
            case "..\": 
            case "./": 
            case ".\": {
                throw new IllegalFileNameException(path0);
            }
        }
    }

    public static final Path copyToRecursively(Path path0, Path path1, q q0, boolean z, q q1) {
        boolean z1 = false;
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(path1, "target");
        A.checkNotNullParameter(q0, "onError");
        A.checkNotNullParameter(q1, "copyAction");
        LinkOption[] arr_linkOption = h.INSTANCE.toLinkOptions(z);
        LinkOption[] arr_linkOption1 = (LinkOption[])Arrays.copyOf(arr_linkOption, arr_linkOption.length);
        if(!Files.exists(path0, ((LinkOption[])Arrays.copyOf(arr_linkOption1, arr_linkOption1.length)))) {
            throw new NoSuchFileException(path0.toString(), path1.toString(), "The source file doesn\'t exist.");
        }
        if(Files.exists(path0, ((LinkOption[])Arrays.copyOf(new LinkOption[0], 0))) && (z || !Files.isSymbolicLink(path0))) {
            boolean z2 = Files.exists(path1, ((LinkOption[])Arrays.copyOf(new LinkOption[0], 0))) && !Files.isSymbolicLink(path1);
            if(!z2 || !Files.isSameFile(path0, path1)) {
                if(A.areEqual(path0.getFileSystem(), path1.getFileSystem())) {
                    if(z2) {
                        z1 = path1.toRealPath(new LinkOption[0]).startsWith(path0.toRealPath(new LinkOption[0]));
                    }
                    else {
                        Path path2 = path1.getParent();
                        if(path2 != null && Files.exists(path2, ((LinkOption[])Arrays.copyOf(new LinkOption[0], 0))) && path2.toRealPath(new LinkOption[0]).startsWith(path0.toRealPath(new LinkOption[0]))) {
                            z1 = true;
                        }
                    }
                }
                if(z1) {
                    throw new FileSystemException(path0.toString(), path1.toString(), "Recursively copying a directory into its subdirectory is prohibited.");
                }
            }
        }
        Path path3 = path1.normalize();
        t.visitFileTree$default(path0, 0, z, new o(new ArrayList(), q1, path0, path1, path3, q0), 1, null);
        return path1;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.5.2 extends FunctionReferenceImpl implements p {
            final q $copyAction;
            final Path $normalizedTarget;
            final q $onError;
            final ArrayList $stack;
            final Path $target;
            final Path $this_copyToRecursively;

            public kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.5.2(ArrayList arrayList0, q q0, Path path0, Path path1, Path path2, q q1) {
                this.$stack = arrayList0;
                this.$copyAction = q0;
                this.$this_copyToRecursively = path0;
                this.$target = path1;
                this.$normalizedTarget = path2;
                this.$onError = q1;
                super(2, z.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Path)object0), ((BasicFileAttributes)object1));
            }

            public final FileVisitResult invoke(Path path0, BasicFileAttributes basicFileAttributes0) {
                A.checkNotNullParameter(path0, "p0");
                A.checkNotNullParameter(basicFileAttributes0, "p1");
                return PathsKt__PathRecursiveFunctionsKt.access$copyToRecursively$copy(this.$stack, this.$copyAction, this.$this_copyToRecursively, this.$target, this.$normalizedTarget, this.$onError, path0, basicFileAttributes0);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.5.3 extends FunctionReferenceImpl implements p {
            final Path $normalizedTarget;
            final q $onError;
            final Path $target;
            final Path $this_copyToRecursively;

            public kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.5.3(q q0, Path path0, Path path1, Path path2) {
                this.$onError = q0;
                this.$this_copyToRecursively = path0;
                this.$target = path1;
                this.$normalizedTarget = path2;
                super(2, z.class, "error", "copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;", 0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Path)object0), ((Exception)object1));
            }

            public final FileVisitResult invoke(Path path0, Exception exception0) {
                A.checkNotNullParameter(path0, "p0");
                A.checkNotNullParameter(exception0, "p1");
                return PathsKt__PathRecursiveFunctionsKt.d(this.$onError, this.$this_copyToRecursively, this.$target, this.$normalizedTarget, path0, exception0);
            }
        }

    }

    public static final Path copyToRecursively(Path path0, Path path1, q q0, boolean z, boolean z1) {
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(path1, "target");
        A.checkNotNullParameter(q0, "onError");
        return z1 ? PathsKt__PathRecursiveFunctionsKt.copyToRecursively(path0, path1, q0, z, new n(z, 1)) : PathsKt__PathRecursiveFunctionsKt.copyToRecursively$default(path0, path1, q0, z, null, 8, null);
    }

    public static Path copyToRecursively$default(Path path0, Path path1, q q0, boolean z, q q1, int v, Object object0) {
        if((v & 2) != 0) {
            q0 = s.INSTANCE;
        }
        if((v & 8) != 0) {
            q1 = new n(z, 0);
        }
        return PathsKt__PathRecursiveFunctionsKt.copyToRecursively(path0, path1, q0, z, q1);
    }

    public static Path copyToRecursively$default(Path path0, Path path1, q q0, boolean z, boolean z1, int v, Object object0) {
        if((v & 2) != 0) {
            q0 = r.INSTANCE;
        }
        return PathsKt__PathRecursiveFunctionsKt.copyToRecursively(path0, path1, q0, z, z1);
    }

    public static final FileVisitResult d(q q0, Path path0, Path path1, Path path2, Path path3, Exception exception0) {
        switch(kotlin.io.path.q.$EnumSwitchMapping$1[((OnErrorResult)q0.invoke(path3, PathsKt__PathRecursiveFunctionsKt.c(path0, path1, path2, path3), exception0)).ordinal()]) {
            case 1: {
                return FileVisitResult.TERMINATE;
            }
            case 2: {
                return FileVisitResult.SKIP_SUBTREE;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final void deleteRecursively(Path path0) {
        DirectoryStream directoryStream0;
        A.checkNotNullParameter(path0, "<this>");
        int v = 0;
        int v1 = 1;
        d d0 = new d(0, 1, null);
        Path path1 = path0.getFileName();
        if(path1 != null) {
            Path path2 = path0.getParent();
            if(path2 == null) {
                path2 = path0.getFileSystem().getPath("", new String[0]);
            }
            try {
                directoryStream0 = null;
                directoryStream0 = Files.newDirectoryStream(path2);
            }
            catch(Throwable unused_ex) {
            }
            if(directoryStream0 != null) {
                try {
                    if(directoryStream0 instanceof SecureDirectoryStream) {
                        d0.setPath(path2);
                        PathsKt__PathRecursiveFunctionsKt.f(((SecureDirectoryStream)directoryStream0), path1, null, d0);
                    }
                    else {
                        v = 1;
                    }
                }
                catch(Throwable throwable0) {
                    c.closeFinally(directoryStream0, throwable0);
                    throw throwable0;
                }
                c.closeFinally(directoryStream0, null);
                v1 = v;
            }
        }
        if(v1 != 0) {
            PathsKt__PathRecursiveFunctionsKt.g(path0, null, d0);
        }
        List list0 = d0.getCollectedExceptions();
        if(!list0.isEmpty()) {
            FileSystemException fileSystemException0 = new FileSystemException("Failed to delete one or more files. See suppressed exceptions for details.");
            for(Object object0: list0) {
                g.addSuppressed(fileSystemException0, ((Exception)object0));
            }
            throw fileSystemException0;
        }
    }

    public static final void e(SecureDirectoryStream secureDirectoryStream0, Path path0, d d0) {
        SecureDirectoryStream secureDirectoryStream1;
        try {
            try {
                secureDirectoryStream1 = null;
                secureDirectoryStream1 = secureDirectoryStream0.newDirectoryStream(path0, new LinkOption[]{LinkOption.NOFOLLOW_LINKS});
            }
            catch(NoSuchFileException unused_ex) {
            }
            if(secureDirectoryStream1 != null) {
                try {
                    Iterator iterator0 = secureDirectoryStream1.iterator();
                    A.checkNotNullExpressionValue(iterator0, "iterator(...)");
                    while(iterator0.hasNext()) {
                        Object object0 = iterator0.next();
                        Path path1 = ((Path)object0).getFileName();
                        A.checkNotNullExpressionValue(path1, "getFileName(...)");
                        PathsKt__PathRecursiveFunctionsKt.f(secureDirectoryStream1, path1, d0.getPath(), d0);
                    }
                }
                catch(Throwable throwable0) {
                    c.closeFinally(secureDirectoryStream1, throwable0);
                    throw throwable0;
                }
                c.closeFinally(secureDirectoryStream1, null);
            }
        }
        catch(Exception exception0) {
            d0.collect(exception0);
        }
    }

    public static final void f(SecureDirectoryStream secureDirectoryStream0, Path path0, Path path1, d d0) {
        d0.enterEntry(path0);
        if(path1 == null) {
            goto label_6;
        }
        else {
            try {
                Path path2 = d0.getPath();
                A.checkNotNull(path2);
                PathsKt__PathRecursiveFunctionsKt.checkFileName(path2);
                PathsKt__PathRecursiveFunctionsKt.a(path2, path1);
                try {
                label_6:
                    LinkOption[] arr_linkOption = (LinkOption[])Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1);
                    Boolean boolean0 = null;
                    boolean0 = Boolean.valueOf(((BasicFileAttributeView)secureDirectoryStream0.getFileAttributeView(path0, BasicFileAttributeView.class, arr_linkOption)).readAttributes().isDirectory());
                }
                catch(NoSuchFileException unused_ex) {
                }
                if((boolean0 == null ? false : boolean0.booleanValue())) {
                    PathsKt__PathRecursiveFunctionsKt.e(secureDirectoryStream0, path0, d0);
                    try {
                        secureDirectoryStream0.deleteDirectory(path0);
                        goto label_17;
                    label_13:
                        secureDirectoryStream0.deleteFile(path0);
                    }
                    catch(NoSuchFileException unused_ex) {
                    }
                }
                else {
                    goto label_13;
                }
                goto label_17;
            }
            catch(Exception exception0) {
            }
        }
        d0.collect(exception0);
    label_17:
        d0.exitEntry(path0);
    }

    public static final void g(Path path0, Path path1, d d0) {
        DirectoryStream directoryStream0;
        try {
            if(path1 != null) {
                PathsKt__PathRecursiveFunctionsKt.checkFileName(path0);
                PathsKt__PathRecursiveFunctionsKt.a(path0, path1);
            }
            if(!Files.isDirectory(path0, ((LinkOption[])Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1)))) {
                Files.deleteIfExists(path0);
                return;
            }
            int v = d0.getTotalExceptions();
        }
        catch(Exception exception0) {
            d0.collect(exception0);
            return;
        }
        try {
            directoryStream0 = null;
            directoryStream0 = Files.newDirectoryStream(path0);
            goto label_9;
        }
        catch(NoSuchFileException unused_ex) {
        label_9:
            if(directoryStream0 != null) {
                try {
                    Iterator iterator0 = directoryStream0.iterator();
                    A.checkNotNullExpressionValue(iterator0, "iterator(...)");
                    while(true) {
                        if(!iterator0.hasNext()) {
                            goto label_20;
                        }
                        Object object0 = iterator0.next();
                        A.checkNotNull(((Path)object0));
                        PathsKt__PathRecursiveFunctionsKt.g(((Path)object0), path0, d0);
                    }
                }
                catch(Throwable throwable0) {
                    try {
                        c.closeFinally(directoryStream0, throwable0);
                        throw throwable0;
                    label_20:
                        c.closeFinally(directoryStream0, null);
                        goto label_24;
                    }
                    catch(Exception exception1) {
                    }
                    goto label_23;
                }
            }
            goto label_24;
        }
        catch(Exception exception1) {
            try {
            label_23:
                d0.collect(exception1);
            label_24:
                if(v == d0.getTotalExceptions()) {
                    Files.deleteIfExists(path0);
                    return;
                }
                return;
            }
            catch(Exception exception0) {
            }
        }
        d0.collect(exception0);
    }
}

