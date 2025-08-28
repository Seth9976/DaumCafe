package kotlin.io;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.collections.d0;
import kotlin.f;
import kotlin.jvm.internal.A;

public abstract class b {
    public static final long copyTo(InputStream inputStream0, OutputStream outputStream0, int v) {
        A.checkNotNullParameter(inputStream0, "<this>");
        A.checkNotNullParameter(outputStream0, "out");
        byte[] arr_b = new byte[v];
        int v1 = inputStream0.read(arr_b);
        long v2 = 0L;
        while(v1 >= 0) {
            outputStream0.write(arr_b, 0, v1);
            v2 += (long)v1;
            v1 = inputStream0.read(arr_b);
        }
        return v2;
    }

    public static long copyTo$default(InputStream inputStream0, OutputStream outputStream0, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0x2000;
        }
        return b.copyTo(inputStream0, outputStream0, v);
    }

    public static final d0 iterator(BufferedInputStream bufferedInputStream0) {
        A.checkNotNullParameter(bufferedInputStream0, "<this>");
        return new a(bufferedInputStream0);
    }

    public static final byte[] readBytes(InputStream inputStream0) {
        A.checkNotNullParameter(inputStream0, "<this>");
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream(Math.max(0x2000, inputStream0.available()));
        b.copyTo$default(inputStream0, byteArrayOutputStream0, 0, 2, null);
        byte[] arr_b = byteArrayOutputStream0.toByteArray();
        A.checkNotNullExpressionValue(arr_b, "toByteArray(...)");
        return arr_b;
    }

    @f
    public static final byte[] readBytes(InputStream inputStream0, int v) {
        A.checkNotNullParameter(inputStream0, "<this>");
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream(Math.max(v, inputStream0.available()));
        b.copyTo$default(inputStream0, byteArrayOutputStream0, 0, 2, null);
        byte[] arr_b = byteArrayOutputStream0.toByteArray();
        A.checkNotNullExpressionValue(arr_b, "toByteArray(...)");
        return arr_b;
    }

    public static byte[] readBytes$default(InputStream inputStream0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0x2000;
        }
        return b.readBytes(inputStream0, v);
    }
}

