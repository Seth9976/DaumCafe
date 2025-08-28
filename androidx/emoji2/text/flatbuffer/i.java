package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class i extends l {
    public i() {
        super();
    }

    public static void ValidateVersion() {
    }

    public i __assign(int v, ByteBuffer byteBuffer0) {
        this.__init(v, byteBuffer0);
        return this;
    }

    public void __init(int v, ByteBuffer byteBuffer0) {
        this.b(v, byteBuffer0);
    }

    public static void addCodepoints(f f0, int v) {
        f0.addOffset(6, v, 0);
    }

    public static void addCompatAdded(f f0, short v) {
        f0.addShort(3, v, 0);
    }

    public static void addEmojiStyle(f f0, boolean z) {
        f0.addBoolean(1, z, false);
    }

    public static void addHeight(f f0, short v) {
        f0.addShort(5, v, 0);
    }

    public static void addId(f f0, int v) {
        f0.addInt(0, v, 0);
    }

    public static void addSdkAdded(f f0, short v) {
        f0.addShort(2, v, 0);
    }

    public static void addWidth(f f0, short v) {
        f0.addShort(4, v, 0);
    }

    public int codepoints(int v) {
        int v1 = this.a(16);
        return v1 == 0 ? 0 : this.b.getInt(v * 4 + this.c(v1));
    }

    public ByteBuffer codepointsAsByteBuffer() {
        return this.d(16, 4);
    }

    public ByteBuffer codepointsInByteBuffer(ByteBuffer byteBuffer0) {
        int v = this.a(16);
        if(v == 0) {
            return null;
        }
        int v1 = this.c(v);
        byteBuffer0.rewind();
        byteBuffer0.limit(this.e(v) * 4 + v1);
        byteBuffer0.position(v1);
        return byteBuffer0;
    }

    public int codepointsLength() {
        int v = this.a(16);
        return v == 0 ? 0 : this.e(v);
    }

    public g codepointsVector() {
        return this.codepointsVector(new g());
    }

    public g codepointsVector(g g0) {
        int v = this.a(16);
        return v == 0 ? null : g0.__assign(this.c(v), this.b);
    }

    public short compatAdded() {
        int v = this.a(10);
        return v == 0 ? 0 : this.b.getShort(v + this.a);
    }

    public static int createCodepointsVector(f f0, int[] arr_v) {
        f0.startVector(4, arr_v.length, 4);
        for(int v = arr_v.length - 1; v >= 0; --v) {
            f0.addInt(arr_v[v]);
        }
        return f0.endVector();
    }

    public static int createMetadataItem(f f0, int v, boolean z, short v1, short v2, short v3, short v4, int v5) {
        f0.startTable(7);
        i.addCodepoints(f0, v5);
        i.addId(f0, v);
        i.addHeight(f0, v4);
        i.addWidth(f0, v3);
        i.addCompatAdded(f0, v2);
        i.addSdkAdded(f0, v1);
        i.addEmojiStyle(f0, z);
        return i.endMetadataItem(f0);
    }

    public boolean emojiStyle() {
        int v = this.a(6);
        return v != 0 && this.b.get(v + this.a) != 0;
    }

    public static int endMetadataItem(f f0) {
        return f0.endTable();
    }

    public static i getRootAsMetadataItem(ByteBuffer byteBuffer0) {
        return i.getRootAsMetadataItem(byteBuffer0, new i());
    }

    public static i getRootAsMetadataItem(ByteBuffer byteBuffer0, i i0) {
        byteBuffer0.order(ByteOrder.LITTLE_ENDIAN);
        return i0.__assign(byteBuffer0.position() + byteBuffer0.getInt(byteBuffer0.position()), byteBuffer0);
    }

    public short height() {
        int v = this.a(14);
        return v == 0 ? 0 : this.b.getShort(v + this.a);
    }

    public int id() {
        int v = this.a(4);
        return v == 0 ? 0 : this.b.getInt(v + this.a);
    }

    public short sdkAdded() {
        int v = this.a(8);
        return v == 0 ? 0 : this.b.getShort(v + this.a);
    }

    public static void startCodepointsVector(f f0, int v) {
        f0.startVector(4, v, 4);
    }

    public static void startMetadataItem(f f0) {
        f0.startTable(7);
    }

    public short width() {
        int v = this.a(12);
        return v == 0 ? 0 : this.b.getShort(v + this.a);
    }
}

