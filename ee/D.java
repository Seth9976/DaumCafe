package ee;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.G;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okio.ByteString;
import okio.N;
import okio.g0;
import okio.l;
import okio.n;

public final class d {
    public final int a;
    public int b;
    public final ArrayList c;
    public final n d;
    public c[] dynamicTable;
    public int dynamicTableByteCount;
    public int e;
    public int headerCount;

    public d(g0 g00, int v) {
        A.checkNotNullParameter(g00, "source");
        this(g00, v, 0, 4, null);
    }

    public d(g0 g00, int v, int v1) {
        A.checkNotNullParameter(g00, "source");
        super();
        this.a = v;
        this.b = v1;
        this.c = new ArrayList();
        this.d = N.buffer(g00);
        this.dynamicTable = new c[8];
        this.e = 7;
    }

    public d(g0 g00, int v, int v1, int v2, s s0) {
        if((v2 & 4) != 0) {
            v1 = v;
        }
        this(g00, v, v1);
    }

    public final int a(int v) {
        int v3;
        int v1 = 0;
        if(v > 0) {
            for(int v2 = this.dynamicTable.length - 1; true; --v2) {
                v3 = this.e;
                if(v2 < v3 || v <= 0) {
                    break;
                }
                c c0 = this.dynamicTable[v2];
                A.checkNotNull(c0);
                v -= c0.hpackSize;
                this.dynamicTableByteCount -= c0.hpackSize;
                --this.headerCount;
                ++v1;
            }
            System.arraycopy(this.dynamicTable, v3 + 1, this.dynamicTable, v3 + 1 + v1, this.headerCount);
            this.e += v1;
        }
        return v1;
    }

    public final ByteString b(int v) {
        if(v >= 0) {
            f f0 = f.INSTANCE;
            if(v <= f0.getSTATIC_HEADER_TABLE().length - 1) {
                return f0.getSTATIC_HEADER_TABLE()[v].name;
            }
        }
        int v1 = this.e + 1 + (v - f.INSTANCE.getSTATIC_HEADER_TABLE().length);
        if(v1 >= 0) {
            c[] arr_c = this.dynamicTable;
            if(v1 < arr_c.length) {
                c c0 = arr_c[v1];
                A.checkNotNull(c0);
                return c0.name;
            }
        }
        throw new IOException("Header index too large " + (v + 1));
    }

    public final void c(c c0) {
        this.c.add(c0);
        int v = c0.hpackSize;
        int v1 = this.b;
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

    public final List getAndResetHeaderList() {
        List list0 = s0.toList(this.c);
        this.c.clear();
        return list0;
    }

    public final int maxDynamicTableByteCount() {
        return this.b;
    }

    public final ByteString readByteString() {
        n n0 = this.d;
        int v = Zd.c.and(n0.readByte(), ((byte)0xFF));
        long v1 = (long)this.readInt(v, 0x7F);
        if((v & 0x80) == 0x80) {
            l l0 = new l();
            O.INSTANCE.decode(n0, v1, l0);
            return l0.readByteString();
        }
        return n0.readByteString(v1);
    }

    public final void readHeaders() {
        while(true) {
            n n0 = this.d;
            if(n0.exhausted()) {
                break;
            }
            int v = Zd.c.and(n0.readByte(), ((byte)0xFF));
            if(v == 0x80) {
                throw new IOException("index == 0");
            }
            ArrayList arrayList0 = this.c;
            if((v & 0x80) == 0x80) {
                int v1 = this.readInt(v, 0x7F);
                int v2 = v1 - 1;
                if(v2 >= 0) {
                    f f0 = f.INSTANCE;
                    if(v2 <= f0.getSTATIC_HEADER_TABLE().length - 1) {
                        arrayList0.add(f0.getSTATIC_HEADER_TABLE()[v2]);
                        continue;
                    }
                }
                int v3 = this.e + 1 + (v2 - f.INSTANCE.getSTATIC_HEADER_TABLE().length);
                if(v3 >= 0) {
                    c[] arr_c = this.dynamicTable;
                    if(v3 < arr_c.length) {
                        c c0 = arr_c[v3];
                        A.checkNotNull(c0);
                        arrayList0.add(c0);
                        continue;
                    }
                }
                throw new IOException("Header index too large " + v1);
            }
            if(v == 0x40) {
                ByteString byteString0 = this.readByteString();
                this.c(new c(f.INSTANCE.checkLowercase(byteString0), this.readByteString()));
            }
            else if((v & 0x40) == 0x40) {
                this.c(new c(this.b(this.readInt(v, 0x3F) - 1), this.readByteString()));
            }
            else if((v & 0x20) == 0x20) {
                int v4 = this.readInt(v, 0x1F);
                this.b = v4;
                if(v4 < 0 || v4 > this.a) {
                    throw new IOException("Invalid dynamic table size update " + this.b);
                }
                int v5 = this.dynamicTableByteCount;
                if(v4 >= v5) {
                    continue;
                }
                if(v4 == 0) {
                    G.fill$default(this.dynamicTable, null, 0, 0, 6, null);
                    this.e = this.dynamicTable.length - 1;
                    this.headerCount = 0;
                    this.dynamicTableByteCount = 0;
                }
                else {
                    this.a(v5 - v4);
                }
            }
            else if(v != 0 && v != 16) {
                arrayList0.add(new c(this.b(this.readInt(v, 15) - 1), this.readByteString()));
            }
            else {
                ByteString byteString1 = this.readByteString();
                arrayList0.add(new c(f.INSTANCE.checkLowercase(byteString1), this.readByteString()));
            }
        }
    }

    public final int readInt(int v, int v1) {
        int v4;
        int v2 = v & v1;
        if(v2 < v1) {
            return v2;
        }
        int v3;
        for(v3 = 0; true; v3 += 7) {
            v4 = Zd.c.and(this.d.readByte(), ((byte)0xFF));
            if((v4 & 0x80) == 0) {
                break;
            }
            v1 += (v4 & 0x7F) << v3;
        }
        return v1 + (v4 << v3);
    }
}

