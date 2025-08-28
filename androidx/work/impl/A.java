package androidx.work.impl;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.A;

public final class a {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final File getNoBackupFilesDir(Context context0) {
        A.checkNotNullParameter(context0, "context");
        File file0 = context0.getNoBackupFilesDir();
        A.checkNotNullExpressionValue(file0, "context.noBackupFilesDir");
        return file0;
    }
}

