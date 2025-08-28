package androidx.datastore.core;

import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import kotlin.jvm.internal.A;

public final class b {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean move(File file0, File file1) {
        A.checkNotNullParameter(file0, "srcFile");
        A.checkNotNullParameter(file1, "dstFile");
        try {
            Files.move(file0.toPath(), file1.toPath(), new CopyOption[]{StandardCopyOption.REPLACE_EXISTING});
            return true;
        }
        catch(IOException unused_ex) {
            return false;
        }
    }
}

