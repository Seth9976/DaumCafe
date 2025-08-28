package com.google.firebase.crashlytics.internal.common;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

public final class h {
    public static final AtomicLong a;
    public static String b;

    static {
        h.a = new AtomicLong(0L);
    }

    public h(W w0) {
        super();
        long v = new Date().getTime();
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(4);
        byteBuffer0.putInt(((int)(v / 1000L)));
        byteBuffer0.order(ByteOrder.BIG_ENDIAN);
        byteBuffer0.position(0);
        byte[] arr_b = byteBuffer0.array();
        byte b = arr_b[0];
        byte b1 = arr_b[1];
        byte b2 = arr_b[2];
        byte b3 = arr_b[3];
        byte[] arr_b1 = h.a(v % 1000L);
        byte b4 = arr_b1[0];
        byte b5 = arr_b1[1];
        byte[] arr_b2 = h.a(h.a.incrementAndGet());
        byte b6 = arr_b2[0];
        byte b7 = arr_b2[1];
        byte[] arr_b3 = h.a(Process.myPid().shortValue());
        byte[] arr_b4 = {b, b1, b2, b3, b4, b5, b6, b7, arr_b3[0], arr_b3[1]};
        String s = i.sha1(w0.getInstallIds().getCrashlyticsInstallId());
        String s1 = i.hexify(arr_b4);
        h.b = String.format(Locale.US, "%s%s%s%s", s1.substring(0, 12), s1.substring(12, 16), s1.subSequence(16, 20), s.substring(0, 12)).toUpperCase(Locale.US);
    }

    public static byte[] a(long v) {
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(2);
        byteBuffer0.putShort(((short)(((int)v))));
        byteBuffer0.order(ByteOrder.BIG_ENDIAN);
        byteBuffer0.position(0);
        return byteBuffer0.array();
    }

    @Override
    public String toString() {
        return h.b;
    }
}

