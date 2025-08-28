package kotlin.io.path;

import U7.l;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.S0;
import kotlin.collections.T0;
import kotlin.collections.s0;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;

public class t extends PathsKt__PathRecursiveFunctionsKt {
    public t() {
        super();
    }

    public static final Path createParentDirectories(Path path0, FileAttribute[] arr_fileAttribute) {
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(arr_fileAttribute, "attributes");
        Path path1 = path0.getParent();
        if(path1 != null && !Files.isDirectory(path1, ((LinkOption[])Arrays.copyOf(new LinkOption[0], 0)))) {
            try {
                FileAttribute[] arr_fileAttribute1 = (FileAttribute[])Arrays.copyOf(arr_fileAttribute, arr_fileAttribute.length);
                A.checkNotNullExpressionValue(Files.createDirectories(path1, ((FileAttribute[])Arrays.copyOf(arr_fileAttribute1, arr_fileAttribute1.length))), "createDirectories(...)");
                return path0;
            }
            catch(FileAlreadyExistsException fileAlreadyExistsException0) {
                if(!Files.isDirectory(path1, ((LinkOption[])Arrays.copyOf(new LinkOption[0], 0)))) {
                    throw fileAlreadyExistsException0;
                }
            }
        }
        return path0;
    }

    public static final Path createTempDirectory(Path path0, String s, FileAttribute[] arr_fileAttribute) {
        Path path1;
        A.checkNotNullParameter(arr_fileAttribute, "attributes");
        if(path0 != null) {
            path1 = Files.createTempDirectory(path0, s, ((FileAttribute[])Arrays.copyOf(arr_fileAttribute, arr_fileAttribute.length)));
            A.checkNotNullExpressionValue(path1, "createTempDirectory(...)");
            return path1;
        }
        path1 = Files.createTempDirectory(s, ((FileAttribute[])Arrays.copyOf(arr_fileAttribute, arr_fileAttribute.length)));
        A.checkNotNullExpressionValue(path1, "createTempDirectory(...)");
        return path1;
    }

    public static Path createTempDirectory$default(Path path0, String s, FileAttribute[] arr_fileAttribute, int v, Object object0) {
        if((v & 2) != 0) {
            s = null;
        }
        return t.createTempDirectory(path0, s, arr_fileAttribute);
    }

    public static final Path createTempFile(Path path0, String s, String s1, FileAttribute[] arr_fileAttribute) {
        Path path1;
        A.checkNotNullParameter(arr_fileAttribute, "attributes");
        if(path0 != null) {
            path1 = Files.createTempFile(path0, s, s1, ((FileAttribute[])Arrays.copyOf(arr_fileAttribute, arr_fileAttribute.length)));
            A.checkNotNullExpressionValue(path1, "createTempFile(...)");
            return path1;
        }
        path1 = Files.createTempFile(s, s1, ((FileAttribute[])Arrays.copyOf(arr_fileAttribute, arr_fileAttribute.length)));
        A.checkNotNullExpressionValue(path1, "createTempFile(...)");
        return path1;
    }

    public static Path createTempFile$default(Path path0, String s, String s1, FileAttribute[] arr_fileAttribute, int v, Object object0) {
        if((v & 2) != 0) {
            s = null;
        }
        if((v & 4) != 0) {
            s1 = null;
        }
        return t.createTempFile(path0, s, s1, arr_fileAttribute);
    }

    public static final Void fileAttributeViewNotAvailable(Path path0, Class class0) {
        A.checkNotNullParameter(path0, "path");
        A.checkNotNullParameter(class0, "attributeViewClass");
        throw new UnsupportedOperationException("The desired attribute view type " + class0 + " is not available for the file " + path0 + '.');
    }

    public static final FileVisitor fileVisitor(l l0) {
        A.checkNotNullParameter(l0, "builderAction");
        f f0 = new f();
        l0.invoke(f0);
        return f0.build();
    }

    public static final String getExtension(Path path0) {
        A.checkNotNullParameter(path0, "<this>");
        Path path1 = path0.getFileName();
        if(path1 != null) {
            String s = path1.toString();
            if(s != null) {
                String s1 = T.substringAfterLast(s, '.', "");
                return s1 == null ? "" : s1;
            }
        }
        return "";
    }

    public static void getExtension$annotations(Path path0) {
    }

    @kotlin.f
    public static void getInvariantSeparatorsPath$annotations(Path path0) {
    }

    public static final String getInvariantSeparatorsPathString(Path path0) {
        A.checkNotNullParameter(path0, "<this>");
        String s = path0.getFileSystem().getSeparator();
        if(!A.areEqual(s, "/")) {
            A.checkNotNull(s);
            return N.replace$default(path0.toString(), s, "/", false, 4, null);
        }
        return path0.toString();
    }

    public static void getInvariantSeparatorsPathString$annotations(Path path0) {
    }

    public static final String getName(Path path0) {
        A.checkNotNullParameter(path0, "<this>");
        Path path1 = path0.getFileName();
        String s = path1 == null ? null : path1.toString();
        return s == null ? "" : s;
    }

    public static void getName$annotations(Path path0) {
    }

    public static final String getNameWithoutExtension(Path path0) {
        A.checkNotNullParameter(path0, "<this>");
        Path path1 = path0.getFileName();
        if(path1 != null) {
            String s = path1.toString();
            if(s != null) {
                String s1 = T.substringBeforeLast$default(s, ".", null, 2, null);
                return s1 == null ? "" : s1;
            }
        }
        return "";
    }

    public static void getNameWithoutExtension$annotations(Path path0) {
    }

    public static void getPathString$annotations(Path path0) {
    }

    public static final List listDirectoryEntries(Path path0, String s) {
        List list0;
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(s, "glob");
        DirectoryStream directoryStream0 = Files.newDirectoryStream(path0, s);
        try {
            A.checkNotNull(directoryStream0);
            list0 = s0.toList(directoryStream0);
        }
        catch(Throwable throwable0) {
            c.closeFinally(directoryStream0, throwable0);
            throw throwable0;
        }
        c.closeFinally(directoryStream0, null);
        return list0;
    }

    public static List listDirectoryEntries$default(Path path0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = "*";
        }
        return t.listDirectoryEntries(path0, s);
    }

    public static final Path relativeTo(Path path0, Path path1) {
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(path1, "base");
        try {
            return j.INSTANCE.tryRelativeTo(path0, path1);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            throw new IllegalArgumentException(illegalArgumentException0.getMessage() + "\nthis path: " + path0 + "\nbase path: " + path1, illegalArgumentException0);
        }
    }

    public static final Path relativeToOrNull(Path path0, Path path1) {
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(path1, "base");
        try {
            return j.INSTANCE.tryRelativeTo(path0, path1);
        }
        catch(IllegalArgumentException unused_ex) {
            return null;
        }
    }

    public static final Path relativeToOrSelf(Path path0, Path path1) {
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(path1, "base");
        Path path2 = t.relativeToOrNull(path0, path1);
        return path2 == null ? path0 : path2;
    }

    public static final void visitFileTree(Path path0, int v, boolean z, l l0) {
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(l0, "builderAction");
        t.visitFileTree(path0, t.fileVisitor(l0), v, z);
    }

    public static final void visitFileTree(Path path0, FileVisitor fileVisitor0, int v, boolean z) {
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(fileVisitor0, "visitor");
        Files.walkFileTree(path0, (z ? S0.setOf(FileVisitOption.FOLLOW_LINKS) : T0.emptySet()), v, fileVisitor0);
    }

    public static void visitFileTree$default(Path path0, int v, boolean z, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0x7FFFFFFF;
        }
        if((v1 & 2) != 0) {
            z = false;
        }
        t.visitFileTree(path0, v, z, l0);
    }

    public static void visitFileTree$default(Path path0, FileVisitor fileVisitor0, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0x7FFFFFFF;
        }
        if((v1 & 4) != 0) {
            z = false;
        }
        t.visitFileTree(path0, fileVisitor0, v, z);
    }

    public static final kotlin.sequences.t walk(Path path0, PathWalkOption[] arr_pathWalkOption) {
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(arr_pathWalkOption, "options");
        return new k(path0, arr_pathWalkOption);
    }
}

