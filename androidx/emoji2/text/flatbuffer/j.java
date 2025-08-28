package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class j extends l {
    public j() {
        super();
    }

    public static void ValidateVersion() {
    }

    public j __assign(int v, ByteBuffer byteBuffer0) {
        this.__init(v, byteBuffer0);
        return this;
    }

    public void __init(int v, ByteBuffer byteBuffer0) {
        this.b(v, byteBuffer0);
    }

    public static void addList(f f0, int v) {
        f0.addOffset(1, v, 0);
    }

    public static void addSourceSha(f f0, int v) {
        f0.addOffset(2, v, 0);
    }

    public static void addVersion(f f0, int v) {
        f0.addInt(0, v, 0);
    }

    public static int createListVector(f f0, int[] arr_v) {
        f0.startVector(4, arr_v.length, 4);
        for(int v = arr_v.length - 1; v >= 0; --v) {
            f0.addOffset(arr_v[v]);
        }
        return f0.endVector();
    }

    public static int createMetadataList(f f0, int v, int v1, int v2) {
        f0.startTable(3);
        j.addSourceSha(f0, v2);
        j.addList(f0, v1);
        j.addVersion(f0, v);
        return j.endMetadataList(f0);
    }

    public static int endMetadataList(f f0) {
        return f0.endTable();
    }

    public static void finishMetadataListBuffer(f f0, int v) {
        f0.finish(v);
    }

    public static void finishSizePrefixedMetadataListBuffer(f f0, int v) {
        f0.finishSizePrefixed(v);
    }

    public static j getRootAsMetadataList(ByteBuffer byteBuffer0) {
        return j.getRootAsMetadataList(byteBuffer0, new j());
    }

    public static j getRootAsMetadataList(ByteBuffer byteBuffer0, j j0) {
        byteBuffer0.order(ByteOrder.LITTLE_ENDIAN);
        return j0.__assign(byteBuffer0.position() + byteBuffer0.getInt(byteBuffer0.position()), byteBuffer0);
    }

    public i list(int v) {
        return this.list(new i(), v);
    }

    public i list(i i0, int v) {
        int v1 = this.a(6);
        if(v1 != 0) {
            int v2 = v * 4 + this.c(v1);
            return i0.__assign(this.b.getInt(v2) + v2, this.b);
        }
        return null;
    }

    public int listLength() {
        int v = this.a(6);
        return v == 0 ? 0 : this.e(v);
    }

    public h listVector() {
        return this.listVector(new h());
    }

    public h listVector(h h0) {
        int v = this.a(6);
        return v == 0 ? null : h0.__assign(this.c(v), 4, this.b);
    }

    public String sourceSha() {
        int v = this.a(8);
        if(v != 0) {
            int v1 = v + this.a;
            ByteBuffer byteBuffer0 = this.b;
            int v2 = byteBuffer0.getInt(v1) + v1;
            int v3 = byteBuffer0.getInt(v2);
            return this.e.decodeUtf8(byteBuffer0, v2 + 4, v3);
        }
        return null;
    }

    public ByteBuffer sourceShaAsByteBuffer() {
        return this.d(8, 1);
    }

    public ByteBuffer sourceShaInByteBuffer(ByteBuffer byteBuffer0) {
        int v = this.a(8);
        if(v == 0) {
            return null;
        }
        int v1 = this.c(v);
        byteBuffer0.rewind();
        byteBuffer0.limit(this.e(v) + v1);
        byteBuffer0.position(v1);
        return byteBuffer0;
    }

    public static void startListVector(f f0, int v) {
        f0.startVector(4, v, 4);
    }

    public static void startMetadataList(f f0) {
        f0.startTable(3);
    }

    public int version() {
        int v = this.a(4);
        return v == 0 ? 0 : this.b.getInt(v + this.a);
    }
}

