package D3;

import j4.E;
import java.nio.ByteBuffer;
import java.util.UUID;
import net.daum.android.cafe.widget.errorlayout.d;

public abstract class v {
    public static u a(byte[] arr_b) {
        E e0 = new E(arr_b);
        if(e0.limit() < 0x20) {
            return null;
        }
        e0.setPosition(0);
        if(e0.readInt() != e0.bytesLeft() + 4) {
            return null;
        }
        if(e0.readInt() != 0x70737368) {
            return null;
        }
        int v = c.parseFullAtomVersion(e0.readInt());
        if(v > 1) {
            d.g(v, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uUID0 = new UUID(e0.readLong(), e0.readLong());
        if(v == 1) {
            e0.skipBytes(e0.readUnsignedIntToInt() * 16);
        }
        int v1 = e0.readUnsignedIntToInt();
        if(v1 != e0.bytesLeft()) {
            return null;
        }
        byte[] arr_b1 = new byte[v1];
        e0.readBytes(arr_b1, 0, v1);
        return new u(uUID0, v, arr_b1);
    }

    public static byte[] buildPsshAtom(UUID uUID0, byte[] arr_b) {
        return v.buildPsshAtom(uUID0, null, arr_b);
    }

    public static byte[] buildPsshAtom(UUID uUID0, UUID[] arr_uUID, byte[] arr_b) {
        int v1 = arr_b == null ? 0 : arr_b.length;
        int v2 = arr_uUID == null ? v1 + 0x20 : v1 + 0x20 + (arr_uUID.length * 16 + 4);
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(v2);
        byteBuffer0.putInt(v2);
        byteBuffer0.putInt(0x70737368);
        byteBuffer0.putInt((arr_uUID == null ? 0 : 0x1000000));
        byteBuffer0.putLong(uUID0.getMostSignificantBits());
        byteBuffer0.putLong(uUID0.getLeastSignificantBits());
        if(arr_uUID != null) {
            byteBuffer0.putInt(arr_uUID.length);
            for(int v = 0; v < arr_uUID.length; ++v) {
                UUID uUID1 = arr_uUID[v];
                byteBuffer0.putLong(uUID1.getMostSignificantBits());
                byteBuffer0.putLong(uUID1.getLeastSignificantBits());
            }
        }
        if(arr_b != null && arr_b.length != 0) {
            byteBuffer0.putInt(arr_b.length);
            byteBuffer0.put(arr_b);
        }
        return byteBuffer0.array();
    }

    public static boolean isPsshAtom(byte[] arr_b) {
        return v.a(arr_b) != null;
    }

    public static byte[] parseSchemeSpecificData(byte[] arr_b, UUID uUID0) {
        u u0 = v.a(arr_b);
        if(u0 == null) {
            return null;
        }
        if(uUID0 != null) {
            UUID uUID1 = u0.a;
            if(!uUID0.equals(uUID1)) {
                j4.v.w("PsshAtomUtil", "UUID mismatch. Expected: " + uUID0 + ", got: " + uUID1 + ".");
                return null;
            }
        }
        return u0.c;
    }

    public static UUID parseUuid(byte[] arr_b) {
        u u0 = v.a(arr_b);
        return u0 == null ? null : u0.a;
    }

    public static int parseVersion(byte[] arr_b) {
        u u0 = v.a(arr_b);
        return u0 == null ? -1 : u0.b;
    }
}

