package ee;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okio.ByteString;
import okio.l;

public final class e {
    public final boolean a;
    public final l b;
    public int c;
    public boolean d;
    public c[] dynamicTable;
    public int dynamicTableByteCount;
    public int e;
    public int headerCount;
    public int headerTableSizeSetting;
    public int maxDynamicTableByteCount;

    public e(int v, l l0) {
        A.checkNotNullParameter(l0, "out");
        this(v, false, l0, 2, null);
    }

    public e(int v, boolean z, l l0) {
        A.checkNotNullParameter(l0, "out");
        super();
        this.headerTableSizeSetting = v;
        this.a = z;
        this.b = l0;
        this.c = 0x7FFFFFFF;
        this.maxDynamicTableByteCount = v;
        this.dynamicTable = new c[8];
        this.e = 7;
    }

    public e(int v, boolean z, l l0, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0x1000;
        }
        if((v1 & 2) != 0) {
            z = true;
        }
        this(v, z, l0);
    }

    public e(l l0) {
        A.checkNotNullParameter(l0, "out");
        this(0, false, l0, 3, null);
    }

    public final void a(int v) {
        int v3;
        if(v > 0) {
            int v1 = this.dynamicTable.length - 1;
            int v2 = 0;
            while(true) {
                v3 = this.e;
                if(v1 < v3 || v <= 0) {
                    break;
                }
                c c0 = this.dynamicTable[v1];
                A.checkNotNull(c0);
                v -= c0.hpackSize;
                int v4 = this.dynamicTableByteCount;
                c c1 = this.dynamicTable[v1];
                A.checkNotNull(c1);
                this.dynamicTableByteCount = v4 - c1.hpackSize;
                --this.headerCount;
                ++v2;
                --v1;
            }
            System.arraycopy(this.dynamicTable, v3 + 1, this.dynamicTable, v3 + 1 + v2, this.headerCount);
            Arrays.fill(this.dynamicTable, this.e + 1, this.e + 1 + v2, null);
            this.e += v2;
        }
    }

    public final void b(c c0) {
        int v = c0.hpackSize;
        int v1 = this.maxDynamicTableByteCount;
        if(v > v1) {
            G.fill$default(this.dynamicTable, null, 0, 0, 6, null);
            this.e = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
            return;
        }
        this.a(this.dynamicTableByteCount + v - v1);
        c[] arr_c = this.dynamicTable;
        if(this.headerCount + 1 > arr_c.length) {
            c[] arr_c1 = new c[arr_c.length * 2];
            System.arraycopy(arr_c, 0, arr_c1, arr_c.length, arr_c.length);
            this.e = this.dynamicTable.length - 1;
            this.dynamicTable = arr_c1;
        }
        int v2 = this.e;
        this.e = v2 - 1;
        this.dynamicTable[v2] = c0;
        ++this.headerCount;
        this.dynamicTableByteCount += v;
    }

    public final void resizeHeaderTable(int v) {
        this.headerTableSizeSetting = v;
        int v1 = Math.min(v, 0x4000);
        int v2 = this.maxDynamicTableByteCount;
        if(v2 == v1) {
            return;
        }
        if(v1 < v2) {
            this.c = Math.min(this.c, v1);
        }
        this.d = true;
        this.maxDynamicTableByteCount = v1;
        int v3 = this.dynamicTableByteCount;
        if(v1 < v3) {
            if(v1 == 0) {
                G.fill$default(this.dynamicTable, null, 0, 0, 6, null);
                this.e = this.dynamicTable.length - 1;
                this.headerCount = 0;
                this.dynamicTableByteCount = 0;
                return;
            }
            this.a(v3 - v1);
        }
    }

    public final void writeByteString(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "data");
        l l0 = this.b;
        if(this.a) {
            O o0 = O.INSTANCE;
            if(o0.encodedLength(byteString0) < byteString0.size()) {
                l l1 = new l();
                o0.encode(byteString0, l1);
                ByteString byteString1 = l1.readByteString();
                this.writeInt(byteString1.size(), 0x7F, 0x80);
                l0.write(byteString1);
                return;
            }
        }
        this.writeInt(byteString0.size(), 0x7F, 0);
        l0.write(byteString0);
    }

    public final void writeHeaders(List list0) {
        int v5;
        int v4;
        A.checkNotNullParameter(list0, "headerBlock");
        if(this.d) {
            int v = this.c;
            if(v < this.maxDynamicTableByteCount) {
                this.writeInt(v, 0x1F, 0x20);
            }
            this.d = false;
            this.c = 0x7FFFFFFF;
            this.writeInt(this.maxDynamicTableByteCount, 0x1F, 0x20);
        }
        int v1 = list0.size();
        int v2 = 0;
        while(v2 < v1) {
            c c0 = (c)list0.get(v2);
            ByteString byteString0 = c0.name.toAsciiLowercase();
            ByteString byteString1 = c0.value;
            f f0 = f.INSTANCE;
            Integer integer0 = (Integer)f0.getNAME_TO_FIRST_INDEX().get(byteString0);
            if(integer0 == null) {
                v5 = -1;
            }
            else {
                int v3 = (int)integer0;
                v4 = v3 + 1;
                if(2 <= v4 && v4 < 8) {
                    if(A.areEqual(f0.getSTATIC_HEADER_TABLE()[v3].value, byteString1)) {
                        v5 = v4;
                        goto label_32;
                    }
                    else if(A.areEqual(f0.getSTATIC_HEADER_TABLE()[v4].value, byteString1)) {
                        v5 = v4;
                        v4 = v3 + 2;
                        goto label_32;
                    }
                }
                v5 = v4;
            }
            v4 = -1;
        label_32:
            if(v4 == -1) {
                for(int v6 = this.e + 1; v6 < this.dynamicTable.length; ++v6) {
                    c c1 = this.dynamicTable[v6];
                    A.checkNotNull(c1);
                    if(A.areEqual(c1.name, byteString0)) {
                        c c2 = this.dynamicTable[v6];
                        A.checkNotNull(c2);
                        if(A.areEqual(c2.value, byteString1)) {
                            v4 = f.INSTANCE.getSTATIC_HEADER_TABLE().length + (v6 - this.e);
                            break;
                        }
                        else if(v5 == -1) {
                            v5 = v6 - this.e + f.INSTANCE.getSTATIC_HEADER_TABLE().length;
                        }
                    }
                }
            }
            if(v4 != -1) {
                this.writeInt(v4, 0x7F, 0x80);
            }
            else if(v5 == -1) {
                this.b.writeByte(0x40);
                this.writeByteString(byteString0);
                this.writeByteString(byteString1);
                this.b(c0);
            }
            else if(!byteString0.startsWith(c.PSEUDO_PREFIX) || A.areEqual(c.TARGET_AUTHORITY, byteString0)) {
                this.writeInt(v5, 0x3F, 0x40);
                this.writeByteString(byteString1);
                this.b(c0);
            }
            else {
                this.writeInt(v5, 15, 0);
                this.writeByteString(byteString1);
            }
            ++v2;
        }
    }

    public final void writeInt(int v, int v1, int v2) {
        l l0 = this.b;
        if(v < v1) {
            l0.writeByte(v | v2);
            return;
        }
        l0.writeByte(v2 | v1);
        int v3;
        for(v3 = v - v1; v3 >= 0x80; v3 >>>= 7) {
            l0.writeByte(0x80 | v3 & 0x7F);
        }
        l0.writeByte(v3);
    }
}

