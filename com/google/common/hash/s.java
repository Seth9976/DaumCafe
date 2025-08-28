package com.google.common.hash;

import com.google.common.primitives.u;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class S extends i {
    public long d;
    public long e;
    public int f;

    @Override  // com.google.common.hash.i
    public final s a() {
        long v = ((long)this.f) ^ this.e;
        long v1 = (this.d ^ ((long)this.f)) + v;
        long v2 = (v1 ^ v1 >>> 33) * 0xFF51AFD7ED558CCDL;
        long v3 = (v2 ^ v2 >>> 33) * 0xC4CEB9FE1A85EC53L;
        long v4 = (v + v1 ^ v + v1 >>> 33) * 0xFF51AFD7ED558CCDL;
        long v5 = (v4 ^ v4 >>> 33) * 0xC4CEB9FE1A85EC53L;
        long v6 = v5 ^ v5 >>> 33;
        long v7 = (v3 ^ v3 >>> 33) + v6;
        this.d = v7;
        this.e = v6 + v7;
        return s.fromBytesNoCopy(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.d).putLong(this.e).array());
    }

    @Override  // com.google.common.hash.i
    public final void d(ByteBuffer byteBuffer0) {
        long v = byteBuffer0.getLong();
        long v1 = byteBuffer0.getLong();
        long v2 = Long.rotateLeft(v * 0x87C37B91114253D5L, 0x1F) * 5545529020109919103L ^ this.d;
        this.d = v2;
        this.d = (Long.rotateLeft(v2, 27) + this.e) * 5L + 1390208809L;
        long v3 = Long.rotateLeft(v1 * 5545529020109919103L, 33) * 0x87C37B91114253D5L ^ this.e;
        this.e = v3;
        this.e = (Long.rotateLeft(v3, 0x1F) + this.d) * 5L + 0x38495AB5L;
        this.f += 16;
    }

    @Override  // com.google.common.hash.i
    public final void e(ByteBuffer byteBuffer0) {
        long v2;
        long v1;
        this.f = byteBuffer0.remaining() + this.f;
        long v = 0L;
        switch(byteBuffer0.remaining()) {
            case 1: {
                v1 = (long)u.toInt(byteBuffer0.get(0));
                break;
            }
            case 2: {
                v1 = ((long)u.toInt(byteBuffer0.get(1))) << 8 ^ ((long)u.toInt(byteBuffer0.get(0)));
                break;
            }
            case 3: {
                v1 = ((long)u.toInt(byteBuffer0.get(2))) << 16 ^ ((long)u.toInt(byteBuffer0.get(1))) << 8 ^ ((long)u.toInt(byteBuffer0.get(0)));
                break;
            }
            case 4: {
                v2 = ((long)u.toInt(byteBuffer0.get(3))) << 24;
                v1 = ((long)u.toInt(byteBuffer0.get(2))) << 16 ^ v2 ^ ((long)u.toInt(byteBuffer0.get(1))) << 8 ^ ((long)u.toInt(byteBuffer0.get(0)));
                break;
            }
            case 5: {
                v2 = ((long)u.toInt(byteBuffer0.get(4))) << 0x20 ^ ((long)u.toInt(byteBuffer0.get(3))) << 24;
                v1 = ((long)u.toInt(byteBuffer0.get(2))) << 16 ^ v2 ^ ((long)u.toInt(byteBuffer0.get(1))) << 8 ^ ((long)u.toInt(byteBuffer0.get(0)));
                break;
            }
            case 6: {
                v2 = ((long)u.toInt(byteBuffer0.get(5))) << 40 ^ ((long)u.toInt(byteBuffer0.get(4))) << 0x20 ^ ((long)u.toInt(byteBuffer0.get(3))) << 24;
                v1 = ((long)u.toInt(byteBuffer0.get(2))) << 16 ^ v2 ^ ((long)u.toInt(byteBuffer0.get(1))) << 8 ^ ((long)u.toInt(byteBuffer0.get(0)));
                break;
            }
            case 7: {
                long v3 = ((long)u.toInt(byteBuffer0.get(6))) << 0x30;
                v2 = ((long)u.toInt(byteBuffer0.get(5))) << 40 ^ v3 ^ ((long)u.toInt(byteBuffer0.get(4))) << 0x20 ^ ((long)u.toInt(byteBuffer0.get(3))) << 24;
                v1 = ((long)u.toInt(byteBuffer0.get(2))) << 16 ^ v2 ^ ((long)u.toInt(byteBuffer0.get(1))) << 8 ^ ((long)u.toInt(byteBuffer0.get(0)));
                break;
            }
            case 8: {
                v1 = byteBuffer0.getLong();
                break;
            }
            case 9: {
                v = (long)u.toInt(byteBuffer0.get(8));
                v1 = byteBuffer0.getLong();
                break;
            }
            case 10: {
                v = ((long)u.toInt(byteBuffer0.get(9))) << 8 ^ ((long)u.toInt(byteBuffer0.get(8)));
                v1 = byteBuffer0.getLong();
                break;
            }
            case 11: {
                v = ((long)u.toInt(byteBuffer0.get(10))) << 16 ^ ((long)u.toInt(byteBuffer0.get(9))) << 8 ^ ((long)u.toInt(byteBuffer0.get(8)));
                v1 = byteBuffer0.getLong();
                break;
            }
            case 12: {
                v = ((long)u.toInt(byteBuffer0.get(11))) << 24 ^ ((long)u.toInt(byteBuffer0.get(10))) << 16 ^ ((long)u.toInt(byteBuffer0.get(9))) << 8 ^ ((long)u.toInt(byteBuffer0.get(8)));
                v1 = byteBuffer0.getLong();
                break;
            }
            case 13: {
                v = ((long)u.toInt(byteBuffer0.get(12))) << 0x20 ^ ((long)u.toInt(byteBuffer0.get(11))) << 24 ^ ((long)u.toInt(byteBuffer0.get(10))) << 16 ^ ((long)u.toInt(byteBuffer0.get(9))) << 8 ^ ((long)u.toInt(byteBuffer0.get(8)));
                v1 = byteBuffer0.getLong();
                break;
            }
            case 14: {
                v = ((long)u.toInt(byteBuffer0.get(13))) << 40 ^ ((long)u.toInt(byteBuffer0.get(12))) << 0x20 ^ ((long)u.toInt(byteBuffer0.get(11))) << 24 ^ ((long)u.toInt(byteBuffer0.get(10))) << 16 ^ ((long)u.toInt(byteBuffer0.get(9))) << 8 ^ ((long)u.toInt(byteBuffer0.get(8)));
                v1 = byteBuffer0.getLong();
                break;
            }
            case 15: {
                v = ((long)u.toInt(byteBuffer0.get(14))) << 0x30 ^ ((long)u.toInt(byteBuffer0.get(13))) << 40 ^ ((long)u.toInt(byteBuffer0.get(12))) << 0x20 ^ ((long)u.toInt(byteBuffer0.get(11))) << 24 ^ ((long)u.toInt(byteBuffer0.get(10))) << 16 ^ ((long)u.toInt(byteBuffer0.get(9))) << 8 ^ ((long)u.toInt(byteBuffer0.get(8)));
                v1 = byteBuffer0.getLong();
                break;
            }
            default: {
                throw new AssertionError("Should never get here.");
            }
        }
        this.d ^= Long.rotateLeft(v1 * 0x87C37B91114253D5L, 0x1F) * 5545529020109919103L;
        this.e ^= Long.rotateLeft(v * 5545529020109919103L, 33) * 0x87C37B91114253D5L;
    }
}

