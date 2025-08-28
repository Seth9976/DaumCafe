package com.google.firebase.crashlytics.internal.common;

import M5.P0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import jeb.synthetic.TWR;

public final class g implements Z {
    public final byte[] a;
    public final String b;
    public final String c;

    public g(byte[] arr_b, String s, String s1) {
        super();
        this.b = s;
        this.c = s1;
        this.a = arr_b;
    }

    @Override  // com.google.firebase.crashlytics.internal.common.Z
    public P0 asFilePayload() {
        byte[] arr_b1;
        byte[] arr_b = this.a;
        if(arr_b != null && arr_b.length != 0) {
            try {
                ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream0 = new GZIPOutputStream(byteArrayOutputStream0);
                    try {
                        gZIPOutputStream0.write(arr_b);
                        gZIPOutputStream0.finish();
                        arr_b1 = byteArrayOutputStream0.toByteArray();
                    }
                    catch(Throwable throwable1) {
                        TWR.safeClose$NT(gZIPOutputStream0, throwable1);
                        throw throwable1;
                    }
                    gZIPOutputStream0.close();
                }
                catch(Throwable throwable0) {
                    TWR.safeClose$NT(byteArrayOutputStream0, throwable0);
                    throw throwable0;
                }
                byteArrayOutputStream0.close();
                return arr_b1 == null ? null : P0.builder().setContents(arr_b1).setFilename(this.b).build();
            }
            catch(IOException unused_ex) {
            }
        }
        return null;
    }

    @Override  // com.google.firebase.crashlytics.internal.common.Z
    public String getReportsEndpointFilename() {
        return this.c;
    }

    @Override  // com.google.firebase.crashlytics.internal.common.Z
    public InputStream getStream() {
        byte[] arr_b = this.a;
        return arr_b != null && arr_b.length != 0 ? new ByteArrayInputStream(arr_b) : null;
    }
}

