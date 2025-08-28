package kotlin.io.path;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public abstract class l {
    public static final boolean access$createsCycle(i i0) {
        for(i i1 = i0.getParent(); i1 != null; i1 = i1.getParent()) {
            if(i1.getKey() == null || i0.getKey() == null) {
                try {
                    if(!Files.isSameFile(i1.getPath(), i0.getPath())) {
                        continue;
                    }
                    return true;
                }
                catch(IOException | SecurityException unused_ex) {
                }
            }
            else if(A.areEqual(i1.getKey(), i0.getKey())) {
                return true;
            }
        }
        return false;
    }

    public static final Object access$keyOf(Path path0, LinkOption[] arr_linkOption) {
        try {
            LinkOption[] arr_linkOption1 = (LinkOption[])Arrays.copyOf(arr_linkOption, arr_linkOption.length);
            LinkOption[] arr_linkOption2 = (LinkOption[])Arrays.copyOf(arr_linkOption1, arr_linkOption1.length);
            BasicFileAttributes basicFileAttributes0 = Files.readAttributes(path0, BasicFileAttributes.class, arr_linkOption2);
            A.checkNotNullExpressionValue(basicFileAttributes0, "readAttributes(...)");
            return basicFileAttributes0.fileKey();
        }
        catch(Throwable unused_ex) {
            return null;
        }
    }
}

