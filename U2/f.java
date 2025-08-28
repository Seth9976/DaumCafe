package u2;

import Qa.a;
import com.airbnb.lottie.network.FileExtension;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import jeb.synthetic.TWR;

public final class f {
    public final d a;

    public f(d d0) {
        super();
        this.a = d0;
    }

    public static String a(String s, FileExtension fileExtension0, boolean z) {
        MessageDigest messageDigest0;
        String s1 = z ? fileExtension0.tempExtension() : fileExtension0.extension;
        String s2 = s.replaceAll("\\W+", "");
        int v = s1.length();
        if(s2.length() > 0xF2 - v) {
            try {
                messageDigest0 = MessageDigest.getInstance("MD5");
            }
            catch(NoSuchAlgorithmException unused_ex) {
                return "lottie_cache_" + s2.substring(0, 0xF2 - v) + s1;
            }
            byte[] arr_b = messageDigest0.digest(s2.getBytes());
            StringBuilder stringBuilder0 = new StringBuilder();
            for(int v1 = 0; v1 < arr_b.length; ++v1) {
                stringBuilder0.append(String.format("%02x", ((byte)arr_b[v1])));
            }
            return "lottie_cache_" + stringBuilder0.toString() + s1;
        }
        return "lottie_cache_" + s2 + s1;
    }

    public final File b(String s) {
        File file0 = new File(this.c(), f.a(s, FileExtension.JSON, false));
        if(file0.exists()) {
            return file0;
        }
        File file1 = new File(this.c(), f.a(s, FileExtension.ZIP, false));
        if(file1.exists()) {
            return file1;
        }
        File file2 = new File(this.c(), f.a(s, FileExtension.GZIP, false));
        return file2.exists() ? file2 : null;
    }

    public final File c() {
        File file0 = ((a)this.a).getCacheDir();
        if(file0.isFile()) {
            file0.delete();
        }
        if(!file0.exists()) {
            file0.mkdirs();
        }
        return file0;
    }

    public void clear() {
        File file0 = this.c();
        if(file0.exists()) {
            File[] arr_file = file0.listFiles();
            if(arr_file != null && arr_file.length > 0) {
                for(int v = 0; v < arr_file.length; ++v) {
                    arr_file[v].delete();
                }
            }
            file0.delete();
        }
    }

    public final File d(String s, InputStream inputStream0, FileExtension fileExtension0) {
        FileOutputStream fileOutputStream0;
        String s1 = f.a(s, fileExtension0, true);
        File file0 = new File(this.c(), s1);
        try {
            fileOutputStream0 = new FileOutputStream(file0);
        }
        catch(Throwable throwable0) {
            goto label_16;
        }
        try {
            byte[] arr_b = new byte[0x400];
            int v;
            while((v = inputStream0.read(arr_b)) != -1) {
                fileOutputStream0.write(arr_b, 0, v);
            }
            fileOutputStream0.flush();
            goto label_13;
        }
        catch(Throwable throwable1) {
        }
        try {
            fileOutputStream0.close();
            throw throwable1;
        label_13:
            fileOutputStream0.close();
        }
        catch(Throwable throwable0) {
        label_16:
            TWR.safeClose$NT(inputStream0, throwable0);
            throw throwable0;
        }
        inputStream0.close();
        return file0;
    }
}

