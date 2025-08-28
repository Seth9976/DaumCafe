package x0;

import D0.p;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode.ThreadPolicy;
import android.os.StrictMode;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel.MapMode;
import java.nio.channels.FileChannel;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import jeb.synthetic.TWR;

public abstract class x {
    public static void closeQuietly(Closeable closeable0) {
        if(closeable0 != null) {
            try {
                closeable0.close();
            }
            catch(IOException unused_ex) {
            }
        }
    }

    public static ByteBuffer copyToDirectBuffer(Context context0, Resources resources0, int v) {
        MappedByteBuffer mappedByteBuffer0;
        FileInputStream fileInputStream0;
        File file0 = x.getTempFile(context0);
        ByteBuffer byteBuffer0 = null;
        if(file0 == null) {
            return null;
        }
        try {
            if(!x.copyToFile(file0, resources0, v)) {
                goto label_5;
            }
            goto label_7;
        }
        catch(Throwable throwable0) {
            goto label_19;
        }
    label_5:
        file0.delete();
        return null;
        try {
        label_7:
            fileInputStream0 = new FileInputStream(file0);
        }
        catch(IOException unused_ex) {
            goto label_21;
        }
        catch(Throwable throwable0) {
            goto label_19;
        }
        try {
            FileChannel fileChannel0 = fileInputStream0.getChannel();
            long v1 = fileChannel0.size();
            mappedByteBuffer0 = fileChannel0.map(FileChannel.MapMode.READ_ONLY, 0L, v1);
            goto label_15;
        }
        catch(Throwable throwable1) {
            try {
                TWR.safeClose$NT(fileInputStream0, throwable1);
                throw throwable1;
            label_15:
                fileInputStream0.close();
                byteBuffer0 = mappedByteBuffer0;
                goto label_21;
            }
            catch(IOException unused_ex) {
                goto label_21;
            }
            catch(Throwable throwable0) {
            }
        }
    label_19:
        file0.delete();
        throw throwable0;
    label_21:
        file0.delete();
        return byteBuffer0;
    }

    public static boolean copyToFile(File file0, Resources resources0, int v) {
        boolean z;
        InputStream inputStream0 = null;
        try {
            inputStream0 = resources0.openRawResource(v);
            z = x.copyToFile(file0, inputStream0);
        }
        catch(Throwable throwable0) {
            x.closeQuietly(inputStream0);
            throw throwable0;
        }
        x.closeQuietly(inputStream0);
        return z;
    }

    public static boolean copyToFile(File file0, InputStream inputStream0) {
        StrictMode.ThreadPolicy strictMode$ThreadPolicy0 = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream0 = null;
        try {
            try {
                fileOutputStream0 = new FileOutputStream(file0, false);
                byte[] arr_b = new byte[0x400];
                while(true) {
                    int v = inputStream0.read(arr_b);
                    if(v == -1) {
                        goto label_17;
                    }
                    fileOutputStream0.write(arr_b, 0, v);
                }
            }
            catch(IOException iOException0) {
            }
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + iOException0.getMessage());
        }
        catch(Throwable throwable0) {
            x.closeQuietly(fileOutputStream0);
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
            throw throwable0;
        }
        x.closeQuietly(fileOutputStream0);
        StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        return false;
    label_17:
        x.closeQuietly(fileOutputStream0);
        StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        return true;
    }

    public static File getTempFile(Context context0) {
        File file0 = context0.getCacheDir();
        if(file0 == null) {
            return null;
        }
        String s = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for(int v = 0; v < 100; ++v) {
            File file1 = new File(file0, s + v);
            try {
                if(file1.createNewFile()) {
                    return file1;
                }
            }
            catch(IOException unused_ex) {
            }
        }
        return null;
    }

    public static ByteBuffer mmap(Context context0, CancellationSignal cancellationSignal0, Uri uri0) {
        ByteBuffer byteBuffer0;
        ContentResolver contentResolver0 = context0.getContentResolver();
        try {
            ParcelFileDescriptor parcelFileDescriptor0 = contentResolver0.openFileDescriptor(uri0, "r", cancellationSignal0);
            if(parcelFileDescriptor0 == null) {
                return null;
            }
            try {
                FileInputStream fileInputStream0 = new FileInputStream(parcelFileDescriptor0.getFileDescriptor());
                try {
                    FileChannel fileChannel0 = fileInputStream0.getChannel();
                    long v = fileChannel0.size();
                    byteBuffer0 = fileChannel0.map(FileChannel.MapMode.READ_ONLY, 0L, v);
                }
                catch(Throwable throwable1) {
                    TWR.safeClose$NT(fileInputStream0, throwable1);
                    throw throwable1;
                }
                fileInputStream0.close();
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(parcelFileDescriptor0, throwable0);
                throw throwable0;
            }
            parcelFileDescriptor0.close();
            return byteBuffer0;
        }
        catch(IOException unused_ex) {
            return null;
        }
    }

    public static Map readFontInfoIntoByteBuffer(Context context0, p[] arr_p, CancellationSignal cancellationSignal0) {
        HashMap hashMap0 = new HashMap();
        for(int v = 0; v < arr_p.length; ++v) {
            p p0 = arr_p[v];
            if(p0.getResultCode() == 0) {
                Uri uri0 = p0.getUri();
                if(!hashMap0.containsKey(uri0)) {
                    hashMap0.put(uri0, x.mmap(context0, cancellationSignal0, uri0));
                }
            }
        }
        return Collections.unmodifiableMap(hashMap0);
    }
}

