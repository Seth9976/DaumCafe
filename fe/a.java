package fe;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.jvm.internal.A;
import okio.N;
import okio.e0;
import okio.g0;

public final class a implements c {
    public a() {
        super();
    }

    @Override  // fe.c
    public e0 appendingSink(File file0) {
        A.checkNotNullParameter(file0, "file");
        try {
            return N.appendingSink(file0);
        }
        catch(FileNotFoundException unused_ex) {
            file0.getParentFile().mkdirs();
            return N.appendingSink(file0);
        }
    }

    @Override  // fe.c
    public void delete(File file0) {
        A.checkNotNullParameter(file0, "file");
        if(!file0.delete() && file0.exists()) {
            throw new IOException("failed to delete " + file0);
        }
    }

    @Override  // fe.c
    public void deleteContents(File file0) {
        A.checkNotNullParameter(file0, "directory");
        File[] arr_file = file0.listFiles();
        if(arr_file == null) {
            throw new IOException("not a readable directory: " + file0);
        }
        for(int v = 0; v < arr_file.length; ++v) {
            File file1 = arr_file[v];
            if(file1.isDirectory()) {
                A.checkNotNullExpressionValue(file1, "file");
                this.deleteContents(file1);
            }
            if(!file1.delete()) {
                throw new IOException("failed to delete " + file1);
            }
        }
    }

    @Override  // fe.c
    public boolean exists(File file0) {
        A.checkNotNullParameter(file0, "file");
        return file0.exists();
    }

    @Override  // fe.c
    public void rename(File file0, File file1) {
        A.checkNotNullParameter(file0, "from");
        A.checkNotNullParameter(file1, "to");
        this.delete(file1);
        if(!file0.renameTo(file1)) {
            throw new IOException("failed to rename " + file0 + " to " + file1);
        }
    }

    @Override  // fe.c
    public e0 sink(File file0) {
        A.checkNotNullParameter(file0, "file");
        try {
            return N.sink$default(file0, false, 1, null);
        }
        catch(FileNotFoundException unused_ex) {
            file0.getParentFile().mkdirs();
            return N.sink$default(file0, false, 1, null);
        }
    }

    @Override  // fe.c
    public long size(File file0) {
        A.checkNotNullParameter(file0, "file");
        return file0.length();
    }

    @Override  // fe.c
    public g0 source(File file0) {
        A.checkNotNullParameter(file0, "file");
        return N.source(file0);
    }

    @Override
    public String toString() {
        return "FileSystem.SYSTEM";
    }
}

