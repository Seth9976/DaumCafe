package kotlin.io.path;

import U7.p;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.jvm.internal.A;

public final class g extends SimpleFileVisitor {
    public final p a;
    public final p b;
    public final p c;
    public final p d;

    public g(p p0, p p1, p p2, p p3) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
    }

    @Override
    public FileVisitResult postVisitDirectory(Object object0, IOException iOException0) {
        return this.postVisitDirectory(((Path)object0), iOException0);
    }

    public FileVisitResult postVisitDirectory(Path path0, IOException iOException0) {
        FileVisitResult fileVisitResult0;
        A.checkNotNullParameter(path0, "dir");
        p p0 = this.d;
        if(p0 == null) {
            fileVisitResult0 = super.postVisitDirectory(path0, iOException0);
            A.checkNotNullExpressionValue(fileVisitResult0, "postVisitDirectory(...)");
        }
        else {
            fileVisitResult0 = (FileVisitResult)p0.invoke(path0, iOException0);
            if(fileVisitResult0 == null) {
                fileVisitResult0 = super.postVisitDirectory(path0, iOException0);
                A.checkNotNullExpressionValue(fileVisitResult0, "postVisitDirectory(...)");
                return fileVisitResult0;
            }
        }
        return fileVisitResult0;
    }

    @Override
    public FileVisitResult preVisitDirectory(Object object0, BasicFileAttributes basicFileAttributes0) {
        return this.preVisitDirectory(((Path)object0), basicFileAttributes0);
    }

    public FileVisitResult preVisitDirectory(Path path0, BasicFileAttributes basicFileAttributes0) {
        FileVisitResult fileVisitResult0;
        A.checkNotNullParameter(path0, "dir");
        A.checkNotNullParameter(basicFileAttributes0, "attrs");
        p p0 = this.a;
        if(p0 == null) {
            fileVisitResult0 = super.preVisitDirectory(path0, basicFileAttributes0);
            A.checkNotNullExpressionValue(fileVisitResult0, "preVisitDirectory(...)");
        }
        else {
            fileVisitResult0 = (FileVisitResult)p0.invoke(path0, basicFileAttributes0);
            if(fileVisitResult0 == null) {
                fileVisitResult0 = super.preVisitDirectory(path0, basicFileAttributes0);
                A.checkNotNullExpressionValue(fileVisitResult0, "preVisitDirectory(...)");
                return fileVisitResult0;
            }
        }
        return fileVisitResult0;
    }

    @Override
    public FileVisitResult visitFile(Object object0, BasicFileAttributes basicFileAttributes0) {
        return this.visitFile(((Path)object0), basicFileAttributes0);
    }

    public FileVisitResult visitFile(Path path0, BasicFileAttributes basicFileAttributes0) {
        FileVisitResult fileVisitResult0;
        A.checkNotNullParameter(path0, "file");
        A.checkNotNullParameter(basicFileAttributes0, "attrs");
        p p0 = this.b;
        if(p0 == null) {
            fileVisitResult0 = super.visitFile(path0, basicFileAttributes0);
            A.checkNotNullExpressionValue(fileVisitResult0, "visitFile(...)");
        }
        else {
            fileVisitResult0 = (FileVisitResult)p0.invoke(path0, basicFileAttributes0);
            if(fileVisitResult0 == null) {
                fileVisitResult0 = super.visitFile(path0, basicFileAttributes0);
                A.checkNotNullExpressionValue(fileVisitResult0, "visitFile(...)");
                return fileVisitResult0;
            }
        }
        return fileVisitResult0;
    }

    @Override
    public FileVisitResult visitFileFailed(Object object0, IOException iOException0) {
        return this.visitFileFailed(((Path)object0), iOException0);
    }

    public FileVisitResult visitFileFailed(Path path0, IOException iOException0) {
        FileVisitResult fileVisitResult0;
        A.checkNotNullParameter(path0, "file");
        A.checkNotNullParameter(iOException0, "exc");
        p p0 = this.c;
        if(p0 == null) {
            fileVisitResult0 = super.visitFileFailed(path0, iOException0);
            A.checkNotNullExpressionValue(fileVisitResult0, "visitFileFailed(...)");
        }
        else {
            fileVisitResult0 = (FileVisitResult)p0.invoke(path0, iOException0);
            if(fileVisitResult0 == null) {
                fileVisitResult0 = super.visitFileFailed(path0, iOException0);
                A.checkNotNullExpressionValue(fileVisitResult0, "visitFileFailed(...)");
                return fileVisitResult0;
            }
        }
        return fileVisitResult0;
    }
}

