package j4;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public final class c {
    public final File a;
    public final File b;

    public c(File file0) {
        super();
        this.a = file0;
        this.b = new File(file0.getPath() + ".bak");
    }

    public void delete() {
        this.a.delete();
        this.b.delete();
    }

    public void endWrite(OutputStream outputStream0) {
        outputStream0.close();
        this.b.delete();
    }

    // 去混淆评级： 低(20)
    public boolean exists() {
        return this.a.exists() || this.b.exists();
    }

    public InputStream openRead() {
        File file0 = this.b;
        boolean z = file0.exists();
        File file1 = this.a;
        if(z) {
            file1.delete();
            file0.renameTo(file1);
        }
        return new FileInputStream(file1);
    }

    public OutputStream startWrite() {
        File file0 = this.a;
        if(file0.exists()) {
            File file1 = this.b;
            if(file1.exists()) {
                file0.delete();
            }
            else if(!file0.renameTo(file1)) {
                v.w("AtomicFile", "Couldn\'t rename file " + file0 + " to backup file " + file1);
            }
        }
        try {
            return new b(file0);
        }
        catch(FileNotFoundException fileNotFoundException0) {
            File file2 = file0.getParentFile();
            if(file2 != null && file2.mkdirs()) {
                try {
                    return new b(file0);
                }
                catch(FileNotFoundException fileNotFoundException1) {
                    throw new IOException("Couldn\'t create " + file0, fileNotFoundException1);
                }
            }
            throw new IOException("Couldn\'t create " + file0, fileNotFoundException0);
        }
    }
}

