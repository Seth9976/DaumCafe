package y4;

import android.os.ParcelFileDescriptor;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import u4.s;

public abstract class l {
    public static void closeQuietly(ParcelFileDescriptor parcelFileDescriptor0) {
        if(parcelFileDescriptor0 != null) {
            try {
                parcelFileDescriptor0.close();
            }
            catch(IOException unused_ex) {
            }
        }
    }

    public static void closeQuietly(Closeable closeable0) {
        if(closeable0 != null) {
            try {
                closeable0.close();
            }
            catch(IOException unused_ex) {
            }
        }
    }

    @Deprecated
    public static long copyStream(InputStream inputStream0, OutputStream outputStream0) {
        return l.copyStream(inputStream0, outputStream0, false, 0x400);
    }

    @Deprecated
    public static long copyStream(InputStream inputStream0, OutputStream outputStream0, boolean z, int v) {
        byte[] arr_b = new byte[v];
        long v1 = 0L;
        try {
            int v2;
            while((v2 = inputStream0.read(arr_b, 0, v)) != -1) {
                v1 += (long)v2;
                outputStream0.write(arr_b, 0, v2);
            }
        }
        catch(Throwable throwable0) {
            if(z) {
                l.closeQuietly(inputStream0);
                l.closeQuietly(outputStream0);
            }
            throw throwable0;
        }
        if(z) {
            l.closeQuietly(inputStream0);
            l.closeQuietly(outputStream0);
        }
        return v1;
    }

    public static boolean isGzipByteBuffer(byte[] arr_b) {
        return arr_b.length > 1 && ((arr_b[1] & 0xFF) << 8 | arr_b[0] & 0xFF) == 0x8B1F;
    }

    @Deprecated
    public static byte[] readInputStreamFully(InputStream inputStream0) {
        return l.readInputStreamFully(inputStream0, true);
    }

    @Deprecated
    public static byte[] readInputStreamFully(InputStream inputStream0, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        l.copyStream(inputStream0, byteArrayOutputStream0, z, 0x400);
        return byteArrayOutputStream0.toByteArray();
    }

    @Deprecated
    public static byte[] toByteArray(InputStream inputStream0) {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        s.checkNotNull(inputStream0);
        s.checkNotNull(byteArrayOutputStream0);
        byte[] arr_b = new byte[0x1000];
        int v;
        while((v = inputStream0.read(arr_b)) != -1) {
            byteArrayOutputStream0.write(arr_b, 0, v);
        }
        return byteArrayOutputStream0.toByteArray();
    }
}

