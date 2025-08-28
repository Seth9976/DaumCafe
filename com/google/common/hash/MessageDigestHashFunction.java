package com.google.common.hash;

import com.google.common.base.j0;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

final class MessageDigestHashFunction extends d implements Serializable {
    static final class SerializedForm implements Serializable {
        private final String algorithmName;
        private final int bytes;
        private static final long serialVersionUID;
        private final String toString;

        private SerializedForm(String s, int v, String s1) {
            super();
            this.algorithmName = s;
            this.bytes = v;
            this.toString = s1;
        }

        public SerializedForm(String s, int v, String s1, P p0) {
            this(s, v, s1);
        }

        private Object readResolve() {
            return new MessageDigestHashFunction(this.algorithmName, this.bytes, this.toString);
        }
    }

    private final int bytes;
    private final MessageDigest prototype;
    private final boolean supportsClone;
    private final String toString;

    public MessageDigestHashFunction(String s, int v, String s1) {
        super();
        this.toString = (String)j0.checkNotNull(s1);
        MessageDigest messageDigest0 = MessageDigestHashFunction.getMessageDigest(s);
        this.prototype = messageDigest0;
        int v1 = messageDigest0.getDigestLength();
        j0.checkArgument(v >= 4 && v <= v1, "bytes (%s) must be >= 4 and < %s", v, v1);
        this.bytes = v;
        this.supportsClone = MessageDigestHashFunction.supportsClone(messageDigest0);
    }

    public MessageDigestHashFunction(String s, String s1) {
        super();
        MessageDigest messageDigest0 = MessageDigestHashFunction.getMessageDigest(s);
        this.prototype = messageDigest0;
        this.bytes = messageDigest0.getDigestLength();
        this.toString = (String)j0.checkNotNull(s1);
        this.supportsClone = MessageDigestHashFunction.supportsClone(messageDigest0);
    }

    @Override  // com.google.common.hash.d
    public int bits() {
        return this.bytes * 8;
    }

    private static MessageDigest getMessageDigest(String s) {
        try {
            return MessageDigest.getInstance(s);
        }
        catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
            throw new AssertionError(noSuchAlgorithmException0);
        }
    }

    @Override  // com.google.common.hash.d
    public u newHasher() {
        if(this.supportsClone) {
            try {
                return new Q(((MessageDigest)this.prototype.clone()), this.bytes);
            }
            catch(CloneNotSupportedException unused_ex) {
            }
        }
        return new Q(MessageDigestHashFunction.getMessageDigest(this.prototype.getAlgorithm()), this.bytes);
    }

    private static boolean supportsClone(MessageDigest messageDigest0) {
        try {
            messageDigest0.clone();
            return true;
        }
        catch(CloneNotSupportedException unused_ex) {
            return false;
        }
    }

    @Override
    public String toString() {
        return this.toString;
    }

    public Object writeReplace() {
        return new SerializedForm(this.prototype.getAlgorithm(), this.bytes, this.toString, null);
    }
}

