package Y3;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import j4.D;
import j4.Y;
import j4.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class j {
    public final Paint a;
    public final Paint b;
    public final Canvas c;
    public final c d;
    public final b e;
    public final i f;
    public Bitmap g;
    public static final byte[] h;
    public static final byte[] i;
    public static final byte[] j;

    static {
        j.h = new byte[]{0, 7, 8, 15};
        j.i = new byte[]{0, 0x77, -120, -1};
        j.j = new byte[]{0, 17, 34, 51, 68, 85, 102, 0x77, -120, -103, -86, -69, -52, -35, -18, -1};
    }

    public j(int v, int v1) {
        super();
        Paint paint0 = new Paint();
        this.a = paint0;
        paint0.setStyle(Paint.Style.FILL_AND_STROKE);
        paint0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint0.setPathEffect(null);
        Paint paint1 = new Paint();
        this.b = paint1;
        paint1.setStyle(Paint.Style.FILL);
        paint1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint1.setPathEffect(null);
        this.c = new Canvas();
        this.d = new c(0x2CF, 0x23F, 0, 0x2CF, 0, 0x23F);
        int[] arr_v = j.b();
        int[] arr_v1 = j.c();
        this.e = new b(0, new int[]{0, -1, 0xFF000000, 0xFF7F7F7F}, arr_v, arr_v1);
        this.f = new i(v, v1);
    }

    public static byte[] a(int v, int v1, D d0) {
        byte[] arr_b = new byte[v];
        for(int v2 = 0; v2 < v; ++v2) {
            arr_b[v2] = (byte)d0.readBits(v1);
        }
        return arr_b;
    }

    public static int[] b() {
        int[] arr_v = new int[16];
        arr_v[0] = 0;
        for(int v = 1; true; ++v) {
            int v1 = 0x7F;
            if(v >= 16) {
                break;
            }
            if(v < 8) {
                arr_v[v] = 0xFF000000 | ((v & 1) == 0 ? 0 : 0xFF) << 16 | ((v & 2) == 0 ? 0 : 0xFF) << 8 | ((v & 4) == 0 ? 0 : 0xFF);
            }
            else {
                if((v & 4) == 0) {
                    v1 = 0;
                }
                arr_v[v] = 0xFF000000 | ((v & 1) == 0 ? 0 : 0x7F) << 16 | ((v & 2) == 0 ? 0 : 0x7F) << 8 | v1;
            }
        }
        return arr_v;
    }

    public static int[] c() {
        int[] arr_v = new int[0x100];
        arr_v[0] = 0;
        for(int v = 0; true; ++v) {
            int v1 = 0xFF;
            if(v >= 0x100) {
                break;
            }
            if(v < 8) {
                if((v & 4) == 0) {
                    v1 = 0;
                }
                arr_v[v] = 0x3F000000 | ((v & 1) == 0 ? 0 : 0xFF) << 16 | ((v & 2) == 0 ? 0 : 0xFF) << 8 | v1;
            }
            else {
                int v2 = 43;
                int v3 = 170;
                int v4 = 85;
                switch(v & 0x88) {
                    case 0: {
                        if((v & 4) == 0) {
                            v4 = 0;
                        }
                        if((v & 0x40) == 0) {
                            v3 = 0;
                        }
                        arr_v[v] = 0xFF000000 | ((v & 1) == 0 ? 0 : 85) + ((v & 16) == 0 ? 0 : 170) << 16 | ((v & 2) == 0 ? 0 : 85) + ((v & 0x20) == 0 ? 0 : 170) << 8 | v4 + v3;
                        break;
                    }
                    case 8: {
                        if((v & 4) == 0) {
                            v4 = 0;
                        }
                        if((v & 0x40) == 0) {
                            v3 = 0;
                        }
                        arr_v[v] = 0x7F000000 | ((v & 1) == 0 ? 0 : 85) + ((v & 16) == 0 ? 0 : 170) << 16 | ((v & 2) == 0 ? 0 : 85) + ((v & 0x20) == 0 ? 0 : 170) << 8 | v4 + v3;
                        break;
                    }
                    default: {
                        switch(v & 0x88) {
                            case 0x80: {
                                if((v & 4) == 0) {
                                    v2 = 0;
                                }
                                if((v & 0x40) == 0) {
                                    v4 = 0;
                                }
                                arr_v[v] = 0xFF000000 | ((v & 1) == 0 ? 0 : 43) + 0x7F + ((v & 16) == 0 ? 0 : 85) << 16 | ((v & 2) == 0 ? 0 : 43) + 0x7F + ((v & 0x20) == 0 ? 0 : 85) << 8 | v2 + 0x7F + v4;
                                break;
                            }
                            case 0x88: {
                                if((v & 4) == 0) {
                                    v2 = 0;
                                }
                                if((v & 0x40) == 0) {
                                    v4 = 0;
                                }
                                arr_v[v] = 0xFF000000 | ((v & 1) == 0 ? 0 : 43) + ((v & 16) == 0 ? 0 : 85) << 16 | ((v & 2) == 0 ? 0 : 43) + ((v & 0x20) == 0 ? 0 : 85) << 8 | v2 + v4;
                            }
                        }
                    }
                }
            }
        }
        return arr_v;
    }

    public static int d(int v, int v1, int v2, int v3) [...] // Inlined contents

    public List decode(byte[] arr_b, int v) {
        int v51;
        int v50;
        Canvas canvas1;
        int v48;
        g g3;
        int v47;
        int v46;
        c c1;
        ArrayList arrayList1;
        SparseArray sparseArray5;
        int[] arr_v;
        int v45;
        i i1;
        SparseArray sparseArray4;
        int v33;
        int v32;
        int v31;
        int v30;
        int v26;
        int v25;
        i i0;
        D d0 = new D(arr_b, v);
        while(true) {
            i0 = this.f;
            if(d0.bitsLeft() < 0x30 || d0.readBits(8) != 15) {
                break;
            }
            int v1 = d0.readBits(8);
            int v2 = d0.readBits(16);
            int v3 = d0.readBits(16);
            int v4 = d0.getBytePosition() + v3;
            if(v3 * 8 > d0.bitsLeft()) {
                v.w("DvbParser", "Data field length exceeds limit");
                d0.skipBits(d0.bitsLeft());
            }
            else {
                switch(v1) {
                    case 16: {
                        if(v2 == i0.subtitlePageId) {
                            e e0 = i0.pageComposition;
                            int v5 = d0.readBits(8);
                            int v6 = d0.readBits(4);
                            int v7 = d0.readBits(2);
                            d0.skipBits(2);
                            int v8 = v3 - 2;
                            SparseArray sparseArray0 = new SparseArray();
                            while(v8 > 0) {
                                int v9 = d0.readBits(8);
                                d0.skipBits(8);
                                v8 -= 6;
                                sparseArray0.put(v9, new f(d0.readBits(16), d0.readBits(16)));
                            }
                            e e1 = new e(v5, v6, v7, sparseArray0);
                            if(e1.state != 0) {
                                i0.pageComposition = e1;
                                i0.regions.clear();
                                i0.cluts.clear();
                                i0.objects.clear();
                            }
                            else if(e0 != null && e0.version != e1.version) {
                                i0.pageComposition = e1;
                            }
                        }
                        break;
                    }
                    case 17: {
                        e e2 = i0.pageComposition;
                        if(v2 == i0.subtitlePageId && e2 != null) {
                            int v10 = d0.readBits(8);
                            d0.skipBits(4);
                            boolean z = d0.readBit();
                            d0.skipBits(3);
                            int v11 = d0.readBits(16);
                            int v12 = d0.readBits(16);
                            int v13 = d0.readBits(3);
                            int v14 = d0.readBits(3);
                            d0.skipBits(2);
                            int v15 = d0.readBits(8);
                            int v16 = d0.readBits(8);
                            int v17 = d0.readBits(4);
                            int v18 = d0.readBits(2);
                            d0.skipBits(2);
                            int v19 = v3 - 10;
                            SparseArray sparseArray1 = new SparseArray();
                            while(v19 > 0) {
                                int v20 = d0.readBits(16);
                                int v21 = d0.readBits(2);
                                int v22 = d0.readBits(2);
                                int v23 = d0.readBits(12);
                                d0.skipBits(4);
                                int v24 = d0.readBits(12);
                                if(v21 == 1 || v21 == 2) {
                                    v19 -= 8;
                                    v25 = d0.readBits(8);
                                    v26 = d0.readBits(8);
                                }
                                else {
                                    v19 -= 6;
                                    v25 = 0;
                                    v26 = 0;
                                }
                                sparseArray1.put(v20, new h(v21, v22, v23, v24, v25, v26));
                            }
                            g g0 = new g(v10, z, v11, v12, v13, v14, v15, v16, v17, v18, sparseArray1);
                            if(e2.state == 0) {
                                g g1 = (g)i0.regions.get(g0.id);
                                if(g1 != null) {
                                    g0.mergeFrom(g1);
                                }
                            }
                            i0.regions.put(g0.id, g0);
                        }
                        break;
                    }
                    case 18: {
                        if(v2 == i0.subtitlePageId) {
                            b b0 = j.f(d0, v3);
                            i0.cluts.put(b0.id, b0);
                        }
                        else if(v2 == i0.ancillaryPageId) {
                            b b1 = j.f(d0, v3);
                            i0.ancillaryCluts.put(b1.id, b1);
                        }
                        break;
                    }
                    case 19: {
                        if(v2 == i0.subtitlePageId) {
                            d d1 = j.g(d0);
                            i0.objects.put(d1.id, d1);
                        }
                        else if(v2 == i0.ancillaryPageId) {
                            d d2 = j.g(d0);
                            i0.ancillaryObjects.put(d2.id, d2);
                        }
                        break;
                    }
                    case 20: {
                        if(v2 == i0.subtitlePageId) {
                            d0.skipBits(4);
                            boolean z1 = d0.readBit();
                            d0.skipBits(3);
                            int v27 = d0.readBits(16);
                            int v28 = d0.readBits(16);
                            if(z1) {
                                int v29 = d0.readBits(16);
                                v30 = d0.readBits(16);
                                v31 = d0.readBits(16);
                                v32 = d0.readBits(16);
                                v33 = v29;
                            }
                            else {
                                v30 = v27;
                                v32 = v28;
                                v33 = 0;
                                v31 = 0;
                            }
                            i0.displayDefinition = new c(v27, v28, v33, v30, v31, v32);
                        }
                    }
                }
                d0.skipBytes(v4 - d0.getBytePosition());
            }
        }
        e e3 = i0.pageComposition;
        if(e3 == null) {
            return Collections.emptyList();
        }
        c c0 = i0.displayDefinition == null ? this.d : i0.displayDefinition;
        Bitmap bitmap0 = this.g;
        Canvas canvas0 = this.c;
        if(bitmap0 == null) {
        label_126:
            Bitmap bitmap1 = Bitmap.createBitmap(c0.width + 1, c0.height + 1, Bitmap.Config.ARGB_8888);
            this.g = bitmap1;
            canvas0.setBitmap(bitmap1);
        }
        else {
            int v34 = bitmap0.getWidth();
            if(c0.width + 1 == v34) {
                int v35 = this.g.getHeight();
                if(c0.height + 1 != v35) {
                    goto label_126;
                }
            }
            else {
                goto label_126;
            }
        }
        ArrayList arrayList0 = new ArrayList();
        SparseArray sparseArray2 = e3.regions;
        for(int v36 = 0; v36 < sparseArray2.size(); ++v36) {
            canvas0.save();
            f f0 = (f)sparseArray2.valueAt(v36);
            int v37 = sparseArray2.keyAt(v36);
            g g2 = (g)i0.regions.get(v37);
            int v38 = f0.horizontalAddress + c0.horizontalPositionMinimum;
            int v39 = f0.verticalAddress + c0.verticalPositionMinimum;
            canvas0.clipRect(v38, v39, Math.min(g2.width + v38, c0.horizontalPositionMaximum), Math.min(g2.height + v39, c0.verticalPositionMaximum));
            b b2 = (b)i0.cluts.get(g2.clutId);
            if(b2 == null) {
                b b3 = (b)i0.ancillaryCluts.get(g2.clutId);
                b2 = b3 == null ? this.e : b3;
            }
            SparseArray sparseArray3 = g2.regionObjects;
            int v40 = 0;
            while(v40 < sparseArray3.size()) {
                int v41 = sparseArray3.keyAt(v40);
                h h0 = (h)sparseArray3.valueAt(v40);
                d d3 = (d)i0.objects.get(v41);
                if(d3 == null) {
                    d3 = (d)i0.ancillaryObjects.get(v41);
                }
                if(d3 == null) {
                    sparseArray4 = sparseArray2;
                    c1 = c0;
                    arrayList1 = arrayList0;
                    i1 = i0;
                    v45 = v40;
                    sparseArray5 = sparseArray3;
                    v47 = v39;
                    v46 = v38;
                    g3 = g2;
                    v48 = v36;
                    canvas1 = canvas0;
                }
                else {
                    Paint paint0 = d3.nonModifyingColorFlag ? null : this.a;
                    sparseArray4 = sparseArray2;
                    int v42 = g2.depth;
                    i1 = i0;
                    int v43 = h0.horizontalPosition + v38;
                    int v44 = h0.verticalPosition + v39;
                    v45 = v40;
                    if(v42 == 3) {
                        arr_v = b2.clutEntries8Bit;
                    }
                    else {
                        arr_v = v42 == 2 ? b2.clutEntries4Bit : b2.clutEntries2Bit;
                    }
                    sparseArray5 = sparseArray3;
                    arrayList1 = arrayList0;
                    c1 = c0;
                    v46 = v38;
                    v47 = v39;
                    g3 = g2;
                    v48 = v36;
                    canvas1 = canvas0;
                    j.e(d3.topFieldData, arr_v, v42, v43, v44, paint0, canvas0);
                    j.e(d3.bottomFieldData, arr_v, v42, v43, v44 + 1, paint0, canvas0);
                }
                v40 = v45 + 1;
                v38 = v46;
                g2 = g3;
                sparseArray2 = sparseArray4;
                i0 = i1;
                sparseArray3 = sparseArray5;
                arrayList0 = arrayList1;
                c0 = c1;
                v39 = v47;
                v36 = v48;
                canvas0 = canvas1;
            }
            if(g2.fillFlag) {
                int v49 = g2.depth;
                if(v49 == 3) {
                    v50 = b2.clutEntries8Bit[g2.pixelCode8Bit];
                }
                else {
                    v50 = v49 == 2 ? b2.clutEntries4Bit[g2.pixelCode4Bit] : b2.clutEntries2Bit[g2.pixelCode2Bit];
                }
                this.b.setColor(v50);
                v51 = v39;
                canvas0.drawRect(((float)v38), ((float)v51), ((float)(v38 + g2.width)), ((float)(g2.height + v51)), this.b);
            }
            else {
                v51 = v39;
            }
            arrayList0.add(new W3.b(Bitmap.createBitmap(this.g, v38, v51, g2.width, g2.height), ((float)v38) / ((float)c0.width), 0, ((float)v51) / ((float)c0.height), 0, ((float)g2.width) / ((float)c0.width), ((float)g2.height) / ((float)c0.height)));
            canvas0.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas0.restore();
        }
        return Collections.unmodifiableList(arrayList0);
    }

    public static void e(byte[] arr_b, int[] arr_v, int v, int v1, int v2, Paint paint0, Canvas canvas0) {
        int v19;
        boolean z2;
        int v16;
        int v14;
        int v13;
        int v11;
        boolean z1;
        byte[] arr_b5;
        int v9;
        int v8;
        boolean z;
        int v6;
        byte[] arr_b4;
        D d0 = new D(arr_b);
        int v3 = v1;
        int v4 = v2;
        byte[] arr_b1 = null;
        byte[] arr_b2 = null;
        byte[] arr_b3 = null;
        while(d0.bitsLeft() != 0) {
            int v5 = d0.readBits(8);
            if(v5 == 0xF0) {
                v4 += 2;
                v3 = v1;
            }
            else {
                switch(v5) {
                    case 16: {
                        switch(v) {
                            case 2: {
                                arr_b4 = arr_b3 == null ? j.h : arr_b3;
                                break;
                            }
                            case 3: {
                                arr_b4 = arr_b1 == null ? j.i : arr_b1;
                                break;
                            }
                            default: {
                                arr_b4 = null;
                            }
                        }
                        v6 = v3;
                        do {
                            int v7 = d0.readBits(2);
                            if(v7 != 0) {
                                z = false;
                                v8 = 1;
                            }
                            else if(d0.readBit()) {
                                z = false;
                                v8 = d0.readBits(3) + 3;
                                v7 = d0.readBits(2);
                            }
                            else if(d0.readBit()) {
                                z = false;
                                v8 = 1;
                                v7 = 0;
                            }
                            else {
                                switch(d0.readBits(2)) {
                                    case 0: {
                                        z = true;
                                        v7 = 0;
                                        v8 = 0;
                                        break;
                                    }
                                    case 1: {
                                        z = false;
                                        v8 = 2;
                                        v7 = 0;
                                        break;
                                    }
                                    case 2: {
                                        z = false;
                                        v8 = d0.readBits(4) + 12;
                                        v7 = d0.readBits(2);
                                        break;
                                    }
                                    case 3: {
                                        z = false;
                                        v8 = d0.readBits(8) + 29;
                                        v7 = d0.readBits(2);
                                        break;
                                    }
                                    default: {
                                        z = false;
                                        v7 = 0;
                                        v8 = 0;
                                    }
                                }
                            }
                            if(v8 == 0 || paint0 == null) {
                                v9 = v6;
                            }
                            else {
                                if(arr_b4 != null) {
                                    v7 = arr_b4[v7];
                                }
                                paint0.setColor(arr_v[v7]);
                                v9 = v6;
                                canvas0.drawRect(((float)v6), ((float)v4), ((float)(v6 + v8)), ((float)(v4 + 1)), paint0);
                            }
                            v6 = v9 + v8;
                        }
                        while(!z);
                        d0.byteAlign();
                        v3 = v6;
                        break;
                    }
                    case 17: {
                        if(v == 3) {
                            arr_b5 = arr_b2 == null ? j.j : arr_b2;
                        }
                        else {
                            arr_b5 = null;
                        }
                        v6 = v3;
                        do {
                            int v10 = d0.readBits(4);
                            if(v10 != 0) {
                                z1 = false;
                                v11 = 1;
                            }
                            else if(d0.readBit()) {
                                if(d0.readBit()) {
                                    int v15 = d0.readBits(2);
                                    switch(v15) {
                                        case 0: {
                                            z1 = false;
                                            v11 = 1;
                                            v10 = 0;
                                            goto label_114;
                                        }
                                        case 1: {
                                            z1 = false;
                                            v11 = 2;
                                            v10 = 0;
                                            goto label_114;
                                        }
                                        case 2: {
                                            v13 = d0.readBits(4) + 9;
                                            v14 = d0.readBits(4);
                                            break;
                                        }
                                        default: {
                                            if(v15 == 3) {
                                                v13 = d0.readBits(8) + 25;
                                                v14 = d0.readBits(4);
                                                break;
                                            }
                                            else {
                                                z1 = false;
                                                v10 = 0;
                                                v11 = 0;
                                                goto label_114;
                                            }
                                            z1 = false;
                                            v11 = 1;
                                            v10 = 0;
                                            goto label_114;
                                        }
                                    }
                                }
                                else {
                                    v13 = d0.readBits(2) + 4;
                                    v14 = d0.readBits(4);
                                }
                                z1 = false;
                                v11 = v13;
                                v10 = v14;
                            }
                            else {
                                int v12 = d0.readBits(3);
                                if(v12 == 0) {
                                    z1 = true;
                                    v10 = 0;
                                    v11 = 0;
                                }
                                else {
                                    z1 = false;
                                    v11 = v12 + 2;
                                    v10 = 0;
                                }
                            }
                        label_114:
                            if(v11 == 0 || paint0 == null) {
                                v16 = v6;
                            }
                            else {
                                if(arr_b5 != null) {
                                    v10 = arr_b5[v10];
                                }
                                paint0.setColor(arr_v[v10]);
                                v16 = v6;
                                canvas0.drawRect(((float)v6), ((float)v4), ((float)(v6 + v11)), ((float)(v4 + 1)), paint0);
                            }
                            v6 = v16 + v11;
                        }
                        while(!z1);
                        d0.byteAlign();
                        v3 = v6;
                        break;
                    }
                    case 18: {
                        int v17 = v3;
                        do {
                            int v18 = d0.readBits(8);
                            if(v18 != 0) {
                                z2 = false;
                                v19 = 1;
                            }
                            else if(d0.readBit()) {
                                z2 = false;
                                v19 = d0.readBits(7);
                                v18 = d0.readBits(8);
                            }
                            else {
                                int v20 = d0.readBits(7);
                                if(v20 == 0) {
                                    z2 = true;
                                    v18 = 0;
                                    v19 = 0;
                                }
                                else {
                                    z2 = false;
                                    v19 = v20;
                                    v18 = 0;
                                }
                            }
                            if(v19 != 0 && paint0 != null) {
                                paint0.setColor(arr_v[v18]);
                                canvas0.drawRect(((float)v17), ((float)v4), ((float)(v17 + v19)), ((float)(v4 + 1)), paint0);
                            }
                            v17 += v19;
                        }
                        while(!z2);
                        v3 = v17;
                        break;
                    }
                    case 0x20: {
                        arr_b3 = j.a(4, 4, d0);
                        break;
                    }
                    case 33: {
                        arr_b1 = j.a(4, 8, d0);
                        break;
                    }
                    case 34: {
                        arr_b2 = j.a(16, 8, d0);
                    }
                }
            }
        }
    }

    public static b f(D d0, int v) {
        int v9;
        int v8;
        int v7;
        int v6;
        int v5;
        int[] arr_v3;
        int v1 = d0.readBits(8);
        d0.skipBits(8);
        int v2 = v - 2;
        int[] arr_v = {0, -1, 0xFF000000, 0xFF7F7F7F};
        int[] arr_v1 = j.b();
        int[] arr_v2 = j.c();
        while(v2 > 0) {
            int v3 = d0.readBits(8);
            int v4 = d0.readBits(8);
            if((v4 & 0x80) == 0) {
                arr_v3 = (v4 & 0x40) == 0 ? arr_v2 : arr_v1;
            }
            else {
                arr_v3 = arr_v;
            }
            if((v4 & 1) == 0) {
                int v10 = d0.readBits(6);
                int v11 = d0.readBits(4);
                v7 = d0.readBits(4) << 4;
                v9 = v2 - 4;
                v8 = d0.readBits(2) << 6;
                v5 = v10 << 2;
                v6 = v11 << 4;
            }
            else {
                v5 = d0.readBits(8);
                v6 = d0.readBits(8);
                v7 = d0.readBits(8);
                v8 = d0.readBits(8);
                v9 = v2 - 6;
            }
            if(v5 == 0) {
                v6 = 0;
                v7 = 0;
                v8 = 0xFF;
            }
            arr_v3[v3] = ((int)(((byte)(~v8 & 0xFF)))) << 24 | Y.constrainValue(((int)(1.402 * ((double)(v6 - 0x80)) + ((double)v5))), 0, 0xFF) << 16 | Y.constrainValue(((int)(((double)v5) - 0.34414 * ((double)(v7 - 0x80)) - ((double)(v6 - 0x80)) * 0.71414)), 0, 0xFF) << 8 | Y.constrainValue(((int)(((double)(v7 - 0x80)) * 1.772 + ((double)v5))), 0, 0xFF);
            v2 = v9;
        }
        return new b(v1, arr_v, arr_v1, arr_v2);
    }

    public static d g(D d0) {
        int v = d0.readBits(16);
        d0.skipBits(4);
        int v1 = d0.readBits(2);
        boolean z = d0.readBit();
        d0.skipBits(1);
        byte[] arr_b = null;
        if(v1 == 1) {
            d0.skipBits(d0.readBits(8) * 16);
            return new d(v, z, null, null);
        }
        if(v1 == 0) {
            int v2 = d0.readBits(16);
            int v3 = d0.readBits(16);
            if(v2 > 0) {
                arr_b = new byte[v2];
                d0.readBytes(arr_b, 0, v2);
            }
            if(v3 > 0) {
                byte[] arr_b1 = new byte[v3];
                d0.readBytes(arr_b1, 0, v3);
                return new d(v, z, arr_b, arr_b1);
            }
        }
        return new d(v, z, arr_b, arr_b);
    }

    public void reset() {
        this.f.reset();
    }
}

