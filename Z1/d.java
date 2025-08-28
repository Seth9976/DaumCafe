package z1;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.A;

public final class d {
    public final String a;
    public FileChannel b;

    public d(String s) {
        A.checkNotNullParameter(s, "filename");
        super();
        this.a = s + ".lck";
    }

    public final void lock() {
        String s = this.a;
        if(this.b != null) {
            return;
        }
        try {
            File file0 = new File(s);
            File file1 = file0.getParentFile();
            if(file1 != null) {
                file1.mkdirs();
            }
            FileChannel fileChannel0 = new FileOutputStream(file0).getChannel();
            this.b = fileChannel0;
            if(fileChannel0 != null) {
                fileChannel0.lock();
            }
        }
        catch(Throwable throwable0) {
            FileChannel fileChannel1 = this.b;
            if(fileChannel1 != null) {
                fileChannel1.close();
            }
            this.b = null;
            throw new IllegalStateException("Unable to lock file: \'" + s + "\'.", throwable0);
        }
    }

    public final void unlock() {
        FileChannel fileChannel0 = this.b;
        if(fileChannel0 == null) {
            return;
        }
        try {
            fileChannel0.close();
            this.b = null;
        }
        catch(Throwable throwable0) {
            this.b = null;
            throw throwable0;
        }
    }
}

