package kotlin.io.path;

import U7.q;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.K;

public final class n implements q {
    public final int b;
    public final boolean c;

    public n(boolean z, int v) {
        this.b = v;
        this.c = z;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        if(this.b != 0) {
            A.checkNotNullParameter(((a)object0), "$this$copyToRecursively");
            A.checkNotNullParameter(((Path)object1), "src");
            A.checkNotNullParameter(((Path)object2), "dst");
            LinkOption[] arr_linkOption = h.INSTANCE.toLinkOptions(this.c);
            boolean z = Files.isDirectory(((Path)object2), ((LinkOption[])Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1)));
            LinkOption[] arr_linkOption1 = (LinkOption[])Arrays.copyOf(arr_linkOption, arr_linkOption.length);
            if(!Files.isDirectory(((Path)object1), ((LinkOption[])Arrays.copyOf(arr_linkOption1, arr_linkOption1.length))) || !z) {
                if(z) {
                    PathsKt__PathRecursiveFunctionsKt.deleteRecursively(((Path)object2));
                }
                K k0 = new K(2);
                k0.addSpread(arr_linkOption);
                k0.add(StandardCopyOption.REPLACE_EXISTING);
                CopyOption[] arr_copyOption = (CopyOption[])k0.toArray(new CopyOption[k0.size()]);
                A.checkNotNullExpressionValue(Files.copy(((Path)object1), ((Path)object2), ((CopyOption[])Arrays.copyOf(arr_copyOption, arr_copyOption.length))), "copy(...)");
            }
            return CopyActionResult.CONTINUE;
        }
        A.checkNotNullParameter(((a)object0), "<this>");
        A.checkNotNullParameter(((Path)object1), "src");
        A.checkNotNullParameter(((Path)object2), "dst");
        return ((b)(((a)object0))).copyToIgnoringExistingDirectory(((Path)object1), ((Path)object2), this.c);
    }
}

