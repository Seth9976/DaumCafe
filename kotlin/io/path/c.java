package kotlin.io.path;

import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import kotlin.collections.v;
import kotlin.jvm.internal.A;

public final class c extends SimpleFileVisitor {
    public final boolean a;
    public i b;
    public v c;

    public c(boolean z) {
        super();
        this.a = z;
        this.c = new v();
    }

    public final boolean getFollowLinks() {
        return this.a;
    }

    @Override
    public FileVisitResult preVisitDirectory(Object object0, BasicFileAttributes basicFileAttributes0) {
        return this.preVisitDirectory(((Path)object0), basicFileAttributes0);
    }

    public FileVisitResult preVisitDirectory(Path path0, BasicFileAttributes basicFileAttributes0) {
        A.checkNotNullParameter(path0, "dir");
        A.checkNotNullParameter(basicFileAttributes0, "attrs");
        i i0 = new i(path0, basicFileAttributes0.fileKey(), this.b);
        this.c.add(i0);
        FileVisitResult fileVisitResult0 = super.preVisitDirectory(path0, basicFileAttributes0);
        A.checkNotNullExpressionValue(fileVisitResult0, "preVisitDirectory(...)");
        return fileVisitResult0;
    }

    public final List readEntries(i i0) {
        A.checkNotNullParameter(i0, "directoryNode");
        this.b = i0;
        Files.walkFileTree(i0.getPath(), h.INSTANCE.toVisitOptions(this.a), 1, this);
        this.c.removeFirst();
        List list0 = this.c;
        this.c = new v();
        return list0;
    }

    @Override
    public FileVisitResult visitFile(Object object0, BasicFileAttributes basicFileAttributes0) {
        return this.visitFile(((Path)object0), basicFileAttributes0);
    }

    public FileVisitResult visitFile(Path path0, BasicFileAttributes basicFileAttributes0) {
        A.checkNotNullParameter(path0, "file");
        A.checkNotNullParameter(basicFileAttributes0, "attrs");
        i i0 = new i(path0, null, this.b);
        this.c.add(i0);
        FileVisitResult fileVisitResult0 = super.visitFile(path0, basicFileAttributes0);
        A.checkNotNullExpressionValue(fileVisitResult0, "visitFile(...)");
        return fileVisitResult0;
    }
}

