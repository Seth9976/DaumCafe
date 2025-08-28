package com.google.common.hash;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import javax.crypto.spec.SecretKeySpec;

public abstract class D {
    public static final int a;

    static {
        D.a = (int)System.currentTimeMillis();
    }

    public static String a(String s, Key key0) {
        String s1 = key0.getAlgorithm();
        String s2 = key0.getFormat();
        return j0.r(a.w("Hashing.", s, "(Key[algorithm=", s1, ", format="), s2, "])");
    }

    public static t adler32() {
        return Hashing.ChecksumType.ADLER_32.hashFunction;
    }

    public static s combineOrdered(Iterable iterable0) {
        Iterator iterator0 = iterable0.iterator();
        com.google.common.base.j0.checkArgument(iterator0.hasNext(), "Must be at least 1 hash code to combine.");
        Object object0 = iterator0.next();
        int v = ((s)object0).bits();
        byte[] arr_b = new byte[v / 8];
        for(Object object1: iterable0) {
            byte[] arr_b1 = ((s)object1).asBytes();
            com.google.common.base.j0.checkArgument(arr_b1.length == v / 8, "All hashcodes must have the same bit length.");
            for(int v1 = 0; v1 < arr_b1.length; ++v1) {
                arr_b[v1] = (byte)(arr_b[v1] * 37 ^ arr_b1[v1]);
            }
        }
        return s.fromBytesNoCopy(arr_b);
    }

    public static s combineUnordered(Iterable iterable0) {
        Iterator iterator0 = iterable0.iterator();
        com.google.common.base.j0.checkArgument(iterator0.hasNext(), "Must be at least 1 hash code to combine.");
        Object object0 = iterator0.next();
        int v = ((s)object0).bits();
        byte[] arr_b = new byte[v / 8];
        for(Object object1: iterable0) {
            byte[] arr_b1 = ((s)object1).asBytes();
            com.google.common.base.j0.checkArgument(arr_b1.length == v / 8, "All hashcodes must have the same bit length.");
            for(int v1 = 0; v1 < arr_b1.length; ++v1) {
                arr_b[v1] = (byte)(arr_b[v1] + arr_b1[v1]);
            }
        }
        return s.fromBytesNoCopy(arr_b);
    }

    public static t concatenating(t t0, t t1, t[] arr_t) {
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(t0);
        arrayList0.add(t1);
        Collections.addAll(arrayList0, arr_t);
        return new w(((t[])arrayList0.toArray(new t[0])));
    }

    public static t concatenating(Iterable iterable0) {
        com.google.common.base.j0.checkNotNull(iterable0);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            arrayList0.add(((t)object0));
        }
        com.google.common.base.j0.checkArgument(!arrayList0.isEmpty(), "number of hash functions (%s) must be > 0", arrayList0.size());
        return new w(((t[])arrayList0.toArray(new t[0])));
    }

    public static int consistentHash(long v, int v1) {
        int v2 = 0;
        com.google.common.base.j0.checkArgument(v1 > 0, "buckets must be positive: %s", v1);
        x x0 = new x(v);
        while(true) {
            int v3 = (int)(((double)(v2 + 1)) / x0.nextDouble());
            if(v3 < 0 || v3 >= v1) {
                break;
            }
            v2 = v3;
        }
        return v2;
    }

    public static int consistentHash(s s0, int v) {
        return D.consistentHash(s0.padToLong(), v);
    }

    public static t crc32() {
        return Hashing.ChecksumType.CRC_32.hashFunction;
    }

    public static t crc32c() {
        return n.b;
    }

    public static t farmHashFingerprint64() {
        return o.b;
    }

    public static t fingerprint2011() {
        return p.b;
    }

    public static t goodFastHash(int v) {
        com.google.common.base.j0.checkArgument(v > 0, "Number of bits must be positive");
        int v2 = v + 0x1F & 0xFFFFFFE0;
        if(v2 == 0x20) {
            return Murmur3_32HashFunction.GOOD_FAST_HASH_32;
        }
        if(v2 <= 0x80) {
            return Murmur3_128HashFunction.GOOD_FAST_HASH_128;
        }
        int v3 = (v2 + 0x7F) / 0x80;
        t[] arr_t = new t[v3];
        arr_t[0] = Murmur3_128HashFunction.GOOD_FAST_HASH_128;
        int v4 = D.a;
        for(int v1 = 1; v1 < v3; ++v1) {
            v4 += 0x596F0DDF;
            arr_t[v1] = D.murmur3_128(v4);
        }
        return new w(arr_t);
    }

    public static t hmacMd5(Key key0) {
        return new O("HmacMD5", key0, D.a("hmacMd5", key0));
    }

    public static t hmacMd5(byte[] arr_b) {
        return D.hmacMd5(new SecretKeySpec(((byte[])com.google.common.base.j0.checkNotNull(arr_b)), "HmacMD5"));
    }

    public static t hmacSha1(Key key0) {
        return new O("HmacSHA1", key0, D.a("hmacSha1", key0));
    }

    public static t hmacSha1(byte[] arr_b) {
        return D.hmacSha1(new SecretKeySpec(((byte[])com.google.common.base.j0.checkNotNull(arr_b)), "HmacSHA1"));
    }

    public static t hmacSha256(Key key0) {
        return new O("HmacSHA256", key0, D.a("hmacSha256", key0));
    }

    public static t hmacSha256(byte[] arr_b) {
        return D.hmacSha256(new SecretKeySpec(((byte[])com.google.common.base.j0.checkNotNull(arr_b)), "HmacSHA256"));
    }

    public static t hmacSha512(Key key0) {
        return new O("HmacSHA512", key0, D.a("hmacSha512", key0));
    }

    public static t hmacSha512(byte[] arr_b) {
        return D.hmacSha512(new SecretKeySpec(((byte[])com.google.common.base.j0.checkNotNull(arr_b)), "HmacSHA512"));
    }

    @Deprecated
    public static t md5() {
        return y.a;
    }

    public static t murmur3_128() {
        return Murmur3_128HashFunction.MURMUR3_128;
    }

    public static t murmur3_128(int v) {
        return new Murmur3_128HashFunction(v);
    }

    @Deprecated
    public static t murmur3_32() {
        return Murmur3_32HashFunction.MURMUR3_32;
    }

    @Deprecated
    public static t murmur3_32(int v) {
        return new Murmur3_32HashFunction(v, false);
    }

    public static t murmur3_32_fixed() {
        return Murmur3_32HashFunction.MURMUR3_32_FIXED;
    }

    public static t murmur3_32_fixed(int v) {
        return new Murmur3_32HashFunction(v, true);
    }

    @Deprecated
    public static t sha1() {
        return z.a;
    }

    public static t sha256() {
        return A.a;
    }

    public static t sha384() {
        return B.a;
    }

    public static t sha512() {
        return C.a;
    }

    public static t sipHash24() {
        return SipHashFunction.SIP_HASH_24;
    }

    public static t sipHash24(long v, long v1) {
        return new SipHashFunction(2, 4, v, v1);
    }
}

