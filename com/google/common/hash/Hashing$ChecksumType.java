package com.google.common.hash;

import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class Hashing.ChecksumType extends Enum implements E {
    private static final Hashing.ChecksumType[] $VALUES;
    public static final enum Hashing.ChecksumType ADLER_32;
    public static final enum Hashing.ChecksumType CRC_32;
    public final t hashFunction;

    private static Hashing.ChecksumType[] $values() [...] // Inlined contents

    static {
        Hashing.ChecksumType.CRC_32 = new Hashing.ChecksumType("CRC_32", 0, "Hashing.crc32()") {
            {
                super(s, v, s1, null);
            }

            @Override  // com.google.common.hash.Hashing$ChecksumType
            public Object get() {
                return this.get();
            }

            public Checksum get() {
                return new CRC32();
            }
        };
        Hashing.ChecksumType.ADLER_32 = new Hashing.ChecksumType("ADLER_32", 1, "Hashing.adler32()") {
            {
                super(s, v, s1, null);
            }

            @Override  // com.google.common.hash.Hashing$ChecksumType
            public Object get() {
                return this.get();
            }

            public Checksum get() {
                return new Adler32();
            }
        };
        Hashing.ChecksumType.$VALUES = new Hashing.ChecksumType[]{Hashing.ChecksumType.CRC_32, Hashing.ChecksumType.ADLER_32};
    }

    private Hashing.ChecksumType(String s, int v, String s1) {
        super(s, v);
        this.hashFunction = new ChecksumHashFunction(this, 0x20, s1);
    }

    public Hashing.ChecksumType(String s, int v, String s1, v v1) {
        this(s, v, s1);
    }

    @Override  // com.google.common.hash.E
    public abstract Object get();

    public static Hashing.ChecksumType valueOf(String s) {
        return (Hashing.ChecksumType)Enum.valueOf(Hashing.ChecksumType.class, s);
    }

    public static Hashing.ChecksumType[] values() {
        return (Hashing.ChecksumType[])Hashing.ChecksumType.$VALUES.clone();
    }
}

