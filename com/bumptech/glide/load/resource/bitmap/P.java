package com.bumptech.glide.load.resource.bitmap;

import B.e;
import D2.c;
import O2.a;
import W2.r;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser.ImageType;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.engine.bitmap_recycle.l;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

public final class p implements c {
    public static final byte[] a;
    public static final int[] b;

    static {
        p.a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
        p.b = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
    }

    public p() {
        super();
    }

    public static int a(n n0, b b0) {
        int v2;
        try {
            int v = n0.getUInt16();
            boolean z = (v & 0xFFD8) == 0xFFD8 || (v == 0x4949 || v == 0x4D4D);
            if(!z) {
                if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn\'t handle magic number: " + v);
                }
                return -1;
            }
            int v1 = p.c(n0);
            if(v1 == -1) {
                if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] arr_b = (byte[])((l)b0).get(v1, byte[].class);
            try {
                v2 = p.d(n0, arr_b, v1);
            }
            catch(Throwable throwable0) {
                ((l)b0).put(arr_b);
                throw throwable0;
            }
            ((l)b0).put(arr_b);
            return v2;
        }
        catch(DefaultImageHeaderParser.Reader.EndOfFileException unused_ex) {
            return -1;
        }
    }

    public static ImageHeaderParser.ImageType b(n n0) {
        try {
            int v = n0.getUInt16();
            if(v == 0xFFD8) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int v1 = v << 8 | n0.getUInt8();
            if(v1 == 0x474946) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int v2 = v1 << 8 | n0.getUInt8();
            switch(v2) {
                case 0x89504E47: {
                    n0.skip(21L);
                    try {
                        return n0.getUInt8() < 3 ? ImageHeaderParser.ImageType.PNG : ImageHeaderParser.ImageType.PNG_A;
                    }
                    catch(DefaultImageHeaderParser.Reader.EndOfFileException unused_ex) {
                        return ImageHeaderParser.ImageType.PNG;
                    }
                }
                case 1380533830: {
                    n0.skip(4L);
                    if((n0.getUInt16() << 16 | n0.getUInt16()) != 0x57454250) {
                        return ImageHeaderParser.ImageType.UNKNOWN;
                    }
                    int v7 = n0.getUInt16() << 16 | n0.getUInt16();
                    if((v7 & 0xFFFFFF00) != 0x56503800) {
                        return ImageHeaderParser.ImageType.UNKNOWN;
                    }
                    switch(v7 & 0xFF) {
                        case 76: {
                            n0.skip(4L);
                            return (n0.getUInt8() & 8) == 0 ? ImageHeaderParser.ImageType.WEBP : ImageHeaderParser.ImageType.WEBP_A;
                        }
                        case 88: {
                            n0.skip(4L);
                            int v8 = n0.getUInt8();
                            if((v8 & 2) != 0) {
                                return ImageHeaderParser.ImageType.ANIMATED_WEBP;
                            }
                            return (v8 & 16) == 0 ? ImageHeaderParser.ImageType.WEBP : ImageHeaderParser.ImageType.WEBP_A;
                        }
                        default: {
                            return ImageHeaderParser.ImageType.WEBP;
                        }
                    }
                }
                default: {
                    if((n0.getUInt16() << 16 | n0.getUInt16()) != 0x66747970) {
                        return ImageHeaderParser.ImageType.UNKNOWN;
                    }
                    int v3 = 0;
                    int v4 = n0.getUInt16() << 16 | n0.getUInt16();
                    if(v4 == 1635150195) {
                        return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                    }
                    boolean z = v4 == 1635150182;
                    n0.skip(4L);
                    int v5 = v2 - 16;
                    if(v5 % 4 == 0) {
                        while(v3 < 5 && v5 > 0) {
                            int v6 = n0.getUInt16() << 16 | n0.getUInt16();
                            if(v6 == 1635150195) {
                                return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                            }
                            if(v6 == 1635150182) {
                                z = true;
                            }
                            ++v3;
                            v5 -= 4;
                        }
                    }
                    return z ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
                }
            }
        }
        catch(DefaultImageHeaderParser.Reader.EndOfFileException unused_ex) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    public static int c(n n0) {
        int v2;
        while(true) {
            int v = n0.getUInt8();
            if(v != 0xFF) {
                if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + v);
                }
                return -1;
            }
            int v1 = n0.getUInt8();
            if(v1 == 0xDA) {
                return -1;
            }
            if(v1 == 0xD9) {
                if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            v2 = n0.getUInt16() - 2;
            if(v1 == 0xE1) {
                break;
            }
            long v3 = n0.skip(((long)v2));
            if(v3 != ((long)v2)) {
                if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                    StringBuilder stringBuilder0 = e.t(v1, v2, "Unable to skip enough data, type: ", ", wanted to skip: ", ", but actually skipped: ");
                    stringBuilder0.append(v3);
                    Log.d("DfltImageHeaderParser", stringBuilder0.toString());
                }
                return -1;
            }
        }
        return v2;
    }

    public static int d(n n0, byte[] arr_b, int v) {
        ByteOrder byteOrder0;
        int v1 = n0.read(arr_b, v);
        if(v1 != v) {
            if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + v + ", actually read: " + v1);
            }
            return -1;
        }
        byte[] arr_b1 = p.a;
        boolean z = arr_b != null && v > arr_b1.length;
        if(z) {
            for(int v3 = 0; v3 < arr_b1.length; ++v3) {
                if(arr_b[v3] != arr_b1[v3]) {
                    z = false;
                    break;
                }
            }
        }
        if(z) {
            a a0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
            a0.a = (ByteBuffer)ByteBuffer.wrap(arr_b).order(ByteOrder.BIG_ENDIAN).limit(v);
            int v4 = a0.b(6);
            switch(v4) {
                case 0x4949: {
                    byteOrder0 = ByteOrder.LITTLE_ENDIAN;
                    break;
                }
                case 0x4D4D: {
                    byteOrder0 = ByteOrder.BIG_ENDIAN;
                    break;
                }
                default: {
                    if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Unknown endianness = " + v4);
                    }
                    byteOrder0 = ByteOrder.BIG_ENDIAN;
                }
            }
            ByteBuffer byteBuffer0 = (ByteBuffer)a0.a;
            byteBuffer0.order(byteOrder0);
            int v5 = byteBuffer0.remaining() - 10 < 4 ? -1 : byteBuffer0.getInt(10);
            int v6 = a0.b(v5 + 6);
            for(int v2 = 0; v2 < v6; ++v2) {
                int v7 = v2 * 12 + (v5 + 8);
                if(a0.b(v7) == 274) {
                    int v8 = a0.b(v7 + 2);
                    if(v8 >= 1 && v8 <= 12) {
                        int v9 = byteBuffer0.remaining() - (v7 + 4) < 4 ? -1 : byteBuffer0.getInt(v7 + 4);
                        if(v9 >= 0) {
                            if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                                StringBuilder stringBuilder0 = e.t(v2, 274, "Got tagIndex=", " tagType=", " formatCode=");
                                stringBuilder0.append(v8);
                                stringBuilder0.append(" componentCount=");
                                stringBuilder0.append(v9);
                                Log.d("DfltImageHeaderParser", stringBuilder0.toString());
                            }
                            int v10 = v9 + p.b[v8];
                            if(v10 <= 4) {
                                if(v7 + 8 >= 0 && v7 + 8 <= byteBuffer0.remaining()) {
                                    if(v10 >= 0 && v10 + (v7 + 8) <= byteBuffer0.remaining()) {
                                        return a0.b(v7 + 8);
                                    }
                                    if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + 274);
                                    }
                                }
                                else if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + (v7 + 8) + " tagType=" + 274);
                                }
                            }
                            else if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + v8);
                            }
                        }
                        else if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Negative tiff component count");
                        }
                    }
                    else if(Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Got invalid format code = " + v8);
                    }
                }
            }
            return -1;
        }
        if(Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
        }
        return -1;
    }

    @Override  // D2.c
    public int getOrientation(InputStream inputStream0, b b0) {
        return p.a(new o(((InputStream)r.checkNotNull(inputStream0))), ((b)r.checkNotNull(b0)));
    }

    @Override  // D2.c
    public int getOrientation(ByteBuffer byteBuffer0, b b0) {
        return p.a(new m(((ByteBuffer)r.checkNotNull(byteBuffer0))), ((b)r.checkNotNull(b0)));
    }

    @Override  // D2.c
    public ImageHeaderParser.ImageType getType(InputStream inputStream0) {
        return p.b(new o(((InputStream)r.checkNotNull(inputStream0))));
    }

    @Override  // D2.c
    public ImageHeaderParser.ImageType getType(ByteBuffer byteBuffer0) {
        return p.b(new m(((ByteBuffer)r.checkNotNull(byteBuffer0))));
    }
}

