package kotlin.io.path;

import java.nio.file.Path;
import java.nio.file.Paths;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.Y;

public final class j {
    public static final j INSTANCE;
    public static final Path a;
    public static final Path b;

    static {
        j.INSTANCE = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j.a = Paths.get("", new String[0]);
        j.b = Paths.get("..", new String[0]);
    }

    public final Path tryRelativeTo(Path path0, Path path1) {
        A.checkNotNullParameter(path0, "path");
        A.checkNotNullParameter(path1, "base");
        Path path2 = path1.normalize();
        Path path3 = path0.normalize();
        Path path4 = path2.relativize(path3);
        int v = Math.min(path2.getNameCount(), path3.getNameCount());
        for(int v1 = 0; v1 < v; ++v1) {
            Path path5 = path2.getName(v1);
            Path path6 = j.b;
            if(!A.areEqual(path5, path6)) {
                break;
            }
            if(!A.areEqual(path3.getName(v1), path6)) {
                throw new IllegalArgumentException("Unable to compute relative path");
            }
        }
        if(A.areEqual(path3, path2) || !A.areEqual(path2, j.a)) {
            String s = path4.toString();
            String s1 = path4.getFileSystem().getSeparator();
            A.checkNotNullExpressionValue(s1, "getSeparator(...)");
            path3 = N.endsWith$default(s, s1, false, 2, null) ? path4.getFileSystem().getPath(Y.dropLast(s, path4.getFileSystem().getSeparator().length()), new String[0]) : path4;
        }
        A.checkNotNull(path3);
        return path3;
    }
}

