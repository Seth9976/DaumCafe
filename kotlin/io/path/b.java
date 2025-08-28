package kotlin.io.path;

import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class b implements a {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.io.path.a
    public CopyActionResult copyToIgnoringExistingDirectory(Path path0, Path path1, boolean z) {
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(path1, "target");
        LinkOption[] arr_linkOption = h.INSTANCE.toLinkOptions(z);
        LinkOption[] arr_linkOption1 = (LinkOption[])Arrays.copyOf(arr_linkOption, arr_linkOption.length);
        if(!Files.isDirectory(path0, ((LinkOption[])Arrays.copyOf(arr_linkOption1, arr_linkOption1.length))) || !Files.isDirectory(path1, ((LinkOption[])Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1)))) {
            CopyOption[] arr_copyOption = (CopyOption[])Arrays.copyOf(arr_linkOption, arr_linkOption.length);
            A.checkNotNullExpressionValue(Files.copy(path0, path1, ((CopyOption[])Arrays.copyOf(arr_copyOption, arr_copyOption.length))), "copy(...)");
        }
        return CopyActionResult.CONTINUE;
    }
}

