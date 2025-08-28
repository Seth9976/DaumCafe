package androidx.datastore.preferences.protobuf;

import B.e;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public abstract class ByteString implements Serializable, Iterable {
    static final class BoundedByteString extends LiteralByteString {
        private final int bytesLength;
        private final int bytesOffset;
        private static final long serialVersionUID = 1L;

        public BoundedByteString(byte[] arr_b, int v, int v1) {
            super(arr_b);
            ByteString.checkRange(v, v + v1, arr_b.length);
            this.bytesOffset = v;
            this.bytesLength = v1;
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString$LiteralByteString
        public byte byteAt(int v) {
            ByteString.checkIndex(v, this.size());
            return this.bytes[this.bytesOffset + v];
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString$LiteralByteString
        public void copyToInternal(byte[] arr_b, int v, int v1, int v2) {
            System.arraycopy(this.bytes, this.getOffsetIntoBytes() + v, arr_b, v1, v2);
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString$LiteralByteString
        public int getOffsetIntoBytes() {
            return this.bytesOffset;
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString$LiteralByteString
        public byte internalByteAt(int v) {
            return this.bytes[this.bytesOffset + v];
        }

        private void readObject(ObjectInputStream objectInputStream0) {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString$LiteralByteString
        public int size() {
            return this.bytesLength;
        }

        public Object writeReplace() {
            return ByteString.wrap(this.toByteArray());
        }
    }

    static abstract class LeafByteString extends ByteString {
        private static final long serialVersionUID = 1L;

        private LeafByteString() {
            super();
        }

        public LeafByteString(m m0) {
            this();
        }

        public abstract boolean equalsRange(ByteString arg1, int arg2, int arg3);

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final int getTreeDepth() {
            return 0;
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final boolean isBalanced() {
            return true;
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public Iterator iterator() {
            return super.iterator();
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public void writeToReverse(l l0) {
            this.writeTo(l0);
        }
    }

    static class LiteralByteString extends LeafByteString {
        protected final byte[] bytes;
        private static final long serialVersionUID = 1L;

        public LiteralByteString(byte[] arr_b) {
            super(null);
            arr_b.getClass();
            this.bytes = arr_b;
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final ByteBuffer asReadOnlyByteBuffer() {
            return ByteBuffer.wrap(this.bytes, this.getOffsetIntoBytes(), this.size()).asReadOnlyBuffer();
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final List asReadOnlyByteBufferList() {
            return Collections.singletonList(this.asReadOnlyByteBuffer());
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public byte byteAt(int v) {
            return this.bytes[v];
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final void copyTo(ByteBuffer byteBuffer0) {
            byteBuffer0.put(this.bytes, this.getOffsetIntoBytes(), this.size());
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public void copyToInternal(byte[] arr_b, int v, int v1, int v2) {
            System.arraycopy(this.bytes, v, arr_b, v1, v2);
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final boolean equals(Object object0) {
            if(object0 == this) {
                return true;
            }
            if(!(object0 instanceof ByteString)) {
                return false;
            }
            if(this.size() != ((ByteString)object0).size()) {
                return false;
            }
            if(this.size() == 0) {
                return true;
            }
            if(object0 instanceof LiteralByteString) {
                int v = this.peekCachedHashCode();
                int v1 = ((LiteralByteString)object0).peekCachedHashCode();
                return v == 0 || v1 == 0 || v == v1 ? this.equalsRange(((LiteralByteString)object0), 0, this.size()) : false;
            }
            return object0.equals(this);
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString$LeafByteString
        public final boolean equalsRange(ByteString byteString0, int v, int v1) {
            if(v1 > byteString0.size()) {
                throw new IllegalArgumentException("Length too large: " + v1 + this.size());
            }
            int v2 = v + v1;
            if(v2 <= byteString0.size()) {
                if(byteString0 instanceof LiteralByteString) {
                    byte[] arr_b = this.bytes;
                    byte[] arr_b1 = ((LiteralByteString)byteString0).bytes;
                    int v3 = this.getOffsetIntoBytes();
                    int v4 = this.getOffsetIntoBytes();
                    for(int v5 = ((LiteralByteString)byteString0).getOffsetIntoBytes() + v; v4 < v3 + v1; ++v5) {
                        if(arr_b[v4] != arr_b1[v5]) {
                            return false;
                        }
                        ++v4;
                    }
                    return true;
                }
                return byteString0.substring(v, v2).equals(this.substring(0, v1));
            }
            StringBuilder stringBuilder0 = e.t(v, v1, "Ran off end of other: ", ", ", ", ");
            stringBuilder0.append(byteString0.size());
            throw new IllegalArgumentException(stringBuilder0.toString());
        }

        public int getOffsetIntoBytes() {
            return 0;
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public byte internalByteAt(int v) {
            return this.bytes[v];
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final boolean isValidUtf8() {
            int v = this.getOffsetIntoBytes();
            return F2.a.l(0, this.bytes, v, this.size() + v) == 0;
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final A newCodedInput() {
            return A.a(this.bytes, this.getOffsetIntoBytes(), this.size(), true);
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final InputStream newInput() {
            return new ByteArrayInputStream(this.bytes, this.getOffsetIntoBytes(), this.size());
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final int partialHash(int v, int v1, int v2) {
            return j1.b(v, this.getOffsetIntoBytes() + v1, v2, this.bytes);
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final int partialIsValidUtf8(int v, int v1, int v2) {
            int v3 = this.getOffsetIntoBytes();
            return F2.a.l(v, this.bytes, v3 + v1, v2 + (v3 + v1));
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public int size() {
            return this.bytes.length;
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final ByteString substring(int v, int v1) {
            int v2 = ByteString.checkRange(v, v1, this.size());
            return v2 == 0 ? ByteString.EMPTY : new BoundedByteString(this.bytes, this.getOffsetIntoBytes() + v, v2);
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final String toStringInternal(Charset charset0) {
            return new String(this.bytes, this.getOffsetIntoBytes(), this.size(), charset0);
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final void writeTo(l l0) {
            l0.writeLazy(this.bytes, this.getOffsetIntoBytes(), this.size());
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final void writeTo(OutputStream outputStream0) {
            outputStream0.write(this.toByteArray());
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public final void writeToInternal(OutputStream outputStream0, int v, int v1) {
            outputStream0.write(this.bytes, this.getOffsetIntoBytes() + v, v1);
        }
    }

    static final class NioByteString extends LeafByteString {
        private final ByteBuffer buffer;

        public NioByteString(ByteBuffer byteBuffer0) {
            super(null);
            j1.a(byteBuffer0, "buffer");
            this.buffer = byteBuffer0.slice().order(ByteOrder.nativeOrder());
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public ByteBuffer asReadOnlyByteBuffer() {
            return this.buffer.asReadOnlyBuffer();
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public List asReadOnlyByteBufferList() {
            return Collections.singletonList(this.asReadOnlyByteBuffer());
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public byte byteAt(int v) {
            try {
                return this.buffer.get(v);
            }
            catch(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException0) {
                throw arrayIndexOutOfBoundsException0;
            }
            catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
                throw new ArrayIndexOutOfBoundsException(indexOutOfBoundsException0.getMessage());
            }
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public void copyTo(ByteBuffer byteBuffer0) {
            byteBuffer0.put(this.buffer.slice());
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public void copyToInternal(byte[] arr_b, int v, int v1, int v2) {
            ByteBuffer byteBuffer0 = this.buffer.slice();
            byteBuffer0.position(v);
            byteBuffer0.get(arr_b, v1, v2);
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public boolean equals(Object object0) {
            if(object0 == this) {
                return true;
            }
            if(!(object0 instanceof ByteString)) {
                return false;
            }
            if(this.size() != ((ByteString)object0).size()) {
                return false;
            }
            if(this.size() == 0) {
                return true;
            }
            if(object0 instanceof NioByteString) {
                return this.buffer.equals(((NioByteString)object0).buffer);
            }
            if(object0 instanceof RopeByteString) {
                return object0.equals(this);
            }
            ByteBuffer byteBuffer0 = ((ByteString)object0).asReadOnlyByteBuffer();
            return this.buffer.equals(byteBuffer0);
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString$LeafByteString
        public boolean equalsRange(ByteString byteString0, int v, int v1) {
            return this.substring(0, v1).equals(byteString0.substring(v, v1 + v));
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public byte internalByteAt(int v) {
            return this.byteAt(v);
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public boolean isValidUtf8() {
            return F2.a.k(0, this.buffer.position(), this.buffer.remaining(), this.buffer) == 0;
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public A newCodedInput() {
            return A.c(this.buffer, true);
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public InputStream newInput() {
            return new t(this);
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public int partialHash(int v, int v1, int v2) {
            for(int v3 = v1; v3 < v1 + v2; ++v3) {
                v = v * 0x1F + this.buffer.get(v3);
            }
            return v;
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public int partialIsValidUtf8(int v, int v1, int v2) {
            return F2.a.k(v, v1, v2 + v1, this.buffer);
        }

        private void readObject(ObjectInputStream objectInputStream0) {
            throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public int size() {
            return this.buffer.remaining();
        }

        private ByteBuffer slice(int v, int v1) {
            if(v < this.buffer.position() || v1 > this.buffer.limit() || v > v1) {
                throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", v, v1));
            }
            ByteBuffer byteBuffer0 = this.buffer.slice();
            byteBuffer0.position(v - this.buffer.position());
            byteBuffer0.limit(v1 - this.buffer.position());
            return byteBuffer0;
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public ByteString substring(int v, int v1) {
            try {
                return new NioByteString(this.slice(v, v1));
            }
            catch(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException0) {
                throw arrayIndexOutOfBoundsException0;
            }
            catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
                throw new ArrayIndexOutOfBoundsException(indexOutOfBoundsException0.getMessage());
            }
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public String toStringInternal(Charset charset0) {
            byte[] arr_b;
            if(this.buffer.hasArray()) {
                arr_b = this.buffer.array();
                int v = this.buffer.arrayOffset();
                return new String(arr_b, this.buffer.position() + v, this.buffer.remaining(), charset0);
            }
            arr_b = this.toByteArray();
            return new String(arr_b, 0, arr_b.length, charset0);
        }

        private Object writeReplace() {
            return ByteString.copyFrom(this.buffer.slice());
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public void writeTo(l l0) {
            l0.writeLazy(this.buffer.slice());
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public void writeTo(OutputStream outputStream0) {
            outputStream0.write(this.toByteArray());
        }

        @Override  // androidx.datastore.preferences.protobuf.ByteString
        public void writeToInternal(OutputStream outputStream0, int v, int v1) {
            WritableByteChannel writableByteChannel0;
            if(this.buffer.hasArray()) {
                int v2 = this.buffer.arrayOffset();
                outputStream0.write(this.buffer.array(), this.buffer.position() + v2 + v, v1);
                return;
            }
            ByteBuffer byteBuffer0 = this.slice(v, v1 + v);
            int v3 = byteBuffer0.position();
            try {
                if(byteBuffer0.hasArray()) {
                    outputStream0.write(byteBuffer0.array(), byteBuffer0.arrayOffset() + byteBuffer0.position(), byteBuffer0.remaining());
                }
                else {
                    long v4 = k.c;
                    byte[] arr_b = null;
                    if(Long.compare(v4, 0L) < 0 || !k.b.isInstance(outputStream0)) {
                    label_15:
                        int v5 = Math.max(byteBuffer0.remaining(), 0x400);
                        ThreadLocal threadLocal0 = k.a;
                        SoftReference softReference0 = (SoftReference)threadLocal0.get();
                        if(softReference0 != null) {
                            arr_b = (byte[])softReference0.get();
                        }
                        if(arr_b == null || arr_b.length < v5 && ((float)arr_b.length) < ((float)v5) * 0.5f) {
                            arr_b = new byte[v5];
                            if(v5 <= 0x4000) {
                                threadLocal0.set(new SoftReference(arr_b));
                            }
                        }
                        while(byteBuffer0.hasRemaining()) {
                            int v6 = Math.min(byteBuffer0.remaining(), arr_b.length);
                            byteBuffer0.get(arr_b, 0, v6);
                            outputStream0.write(arr_b, 0, v6);
                        }
                    }
                    else {
                        try {
                            writableByteChannel0 = null;
                            writableByteChannel0 = (WritableByteChannel)D2.c.getObject(outputStream0, v4);
                        }
                        catch(ClassCastException unused_ex) {
                        }
                        if(writableByteChannel0 == null) {
                            goto label_15;
                        }
                        else {
                            writableByteChannel0.write(byteBuffer0);
                            byteBuffer0.position(v3);
                            return;
                        }
                    }
                }
            }
            catch(Throwable throwable0) {
                byteBuffer0.position(v3);
                throw throwable0;
            }
            byteBuffer0.position(v3);
        }
    }

    static final int CONCATENATE_BY_COPY_SIZE = 0x80;
    public static final ByteString EMPTY = null;
    static final int MAX_READ_FROM_CHUNK_SIZE = 0x2000;
    static final int MIN_READ_FROM_CHUNK_SIZE = 0x100;
    private static final int UNSIGNED_BYTE_MASK = 0xFF;
    private static final Comparator UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = null;
    private static final q byteArrayCopier = null;
    private int hash;
    private static final long serialVersionUID = 1L;

    static {
        ByteString.EMPTY = new LiteralByteString(j1.EMPTY_BYTE_ARRAY);
        v v0 = f.a() ? new v() : new p();  // 初始化器: Ljava/lang/Object;-><init>()V / 初始化器: Ljava/lang/Object;-><init>()V
        ByteString.byteArrayCopier = v0;
        ByteString.UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ByteString() {
        super();
        this.hash = 0;
    }

    public static int access$200(byte b) {
        return b & 0xFF;
    }

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List asReadOnlyByteBufferList();

    private static ByteString balancedConcat(Iterator iterator0, int v) {
        if(v < 1) {
            throw new IllegalArgumentException("length (" + v + ") must be >= 1");
        }
        return v == 1 ? iterator0.next() : ByteString.balancedConcat(iterator0, v >>> 1).concat(ByteString.balancedConcat(iterator0, v - (v >>> 1)));
    }

    public abstract byte byteAt(int arg1);

    public static void checkIndex(int v, int v1) {
        if((v1 - (v + 1) | v) < 0) {
            throw v >= 0 ? new ArrayIndexOutOfBoundsException("Index > length: " + v + ", " + v1) : new ArrayIndexOutOfBoundsException("Index < 0: " + v);
        }
    }

    public static int checkRange(int v, int v1, int v2) {
        int v3 = v1 - v;
        if((v | v1 | v3 | v2 - v1) < 0) {
            if(v < 0) {
                throw new IndexOutOfBoundsException("Beginning index: " + v + " < 0");
            }
            throw v1 >= v ? new IndexOutOfBoundsException("End index: " + v1 + " >= " + v2) : new IndexOutOfBoundsException("Beginning index larger than ending index: " + v + ", " + v1);
        }
        return v3;
    }

    public final ByteString concat(ByteString byteString0) {
        if(0x7FFFFFFF - this.size() < byteString0.size()) {
            throw new IllegalArgumentException("ByteString would be too long: " + this.size() + "+" + byteString0.size());
        }
        return RopeByteString.concatenate(this, byteString0);
    }

    public static ByteString copyFrom(Iterable iterable0) {
        int v;
        if(!(iterable0 instanceof Collection)) {
            v = 0;
            Iterator iterator0 = iterable0.iterator();
            while(iterator0.hasNext()) {
                iterator0.next();
                ++v;
            }
            return v == 0 ? ByteString.EMPTY : ByteString.balancedConcat(iterable0.iterator(), v);
        }
        v = ((Collection)iterable0).size();
        return v == 0 ? ByteString.EMPTY : ByteString.balancedConcat(iterable0.iterator(), v);
    }

    public static ByteString copyFrom(String s, String s1) {
        return new LiteralByteString(s.getBytes(s1));
    }

    public static ByteString copyFrom(String s, Charset charset0) {
        return new LiteralByteString(s.getBytes(charset0));
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer0) {
        return ByteString.copyFrom(byteBuffer0, byteBuffer0.remaining());
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer0, int v) {
        ByteString.checkRange(0, v, byteBuffer0.remaining());
        byte[] arr_b = new byte[v];
        byteBuffer0.get(arr_b);
        return new LiteralByteString(arr_b);
    }

    public static ByteString copyFrom(byte[] arr_b) {
        return ByteString.copyFrom(arr_b, 0, arr_b.length);
    }

    public static ByteString copyFrom(byte[] arr_b, int v, int v1) {
        ByteString.checkRange(v, v + v1, arr_b.length);
        return new LiteralByteString(ByteString.byteArrayCopier.copyFrom(arr_b, v, v1));
    }

    public static ByteString copyFromUtf8(String s) {
        return new LiteralByteString(s.getBytes(j1.a));
    }

    public abstract void copyTo(ByteBuffer arg1);

    public void copyTo(byte[] arr_b, int v) {
        this.copyTo(arr_b, 0, v, this.size());
    }

    @Deprecated
    public final void copyTo(byte[] arr_b, int v, int v1, int v2) {
        ByteString.checkRange(v, v + v2, this.size());
        ByteString.checkRange(v1, v1 + v2, arr_b.length);
        if(v2 > 0) {
            this.copyToInternal(arr_b, v, v1, v2);
        }
    }

    public abstract void copyToInternal(byte[] arg1, int arg2, int arg3, int arg4);

    public static final ByteString empty() {
        return ByteString.EMPTY;
    }

    public final boolean endsWith(ByteString byteString0) {
        return this.size() >= byteString0.size() && this.substring(this.size() - byteString0.size()).equals(byteString0);
    }

    @Override
    public abstract boolean equals(Object arg1);

    private static int extractHexDigit(String s, int v) {
        int v1 = ByteString.hexDigit(s.charAt(v));
        if(v1 != -1) {
            return v1;
        }
        StringBuilder stringBuilder0 = e.y("Invalid hexString ", s, " must only contain [0-9a-fA-F] but contained ");
        stringBuilder0.append(s.charAt(v));
        stringBuilder0.append(" at index ");
        stringBuilder0.append(v);
        throw new NumberFormatException(stringBuilder0.toString());
    }

    public static ByteString fromHex(String s) {
        if(s.length() % 2 == 0) {
            int v = s.length();
            byte[] arr_b = new byte[v / 2];
            for(int v1 = 0; v1 < v / 2; ++v1) {
                int v2 = ByteString.extractHexDigit(s, v1 * 2);
                arr_b[v1] = (byte)(ByteString.extractHexDigit(s, v1 * 2 + 1) | v2 << 4);
            }
            return new LiteralByteString(arr_b);
        }
        StringBuilder stringBuilder0 = e.y("Invalid hexString ", s, " of length ");
        stringBuilder0.append(s.length());
        stringBuilder0.append(" must be even.");
        throw new NumberFormatException(stringBuilder0.toString());
    }

    public abstract int getTreeDepth();

    @Override
    public final int hashCode() {
        int v = this.hash;
        if(v == 0) {
            int v1 = this.size();
            v = this.partialHash(v1, 0, v1);
            if(v == 0) {
                v = 1;
            }
            this.hash = v;
        }
        return v;
    }

    private static int hexDigit(char c) {
        if(c >= 0x30 && c <= 57) {
            return c - 0x30;
        }
        if(c >= 65 && c <= 70) {
            return c - 55;
        }
        return c < 97 || c > 102 ? -1 : c - 87;
    }

    public abstract byte internalByteAt(int arg1);

    public abstract boolean isBalanced();

    public final boolean isEmpty() {
        return this.size() == 0;
    }

    public abstract boolean isValidUtf8();

    public r iterator() {
        return new m(this);
    }

    @Override
    public Iterator iterator() {
        return this.iterator();
    }

    public static s newCodedBuilder(int v) {
        return new s(v);
    }

    public abstract A newCodedInput();

    public abstract InputStream newInput();

    public static u newOutput() {
        return new u(0x80);
    }

    public static u newOutput(int v) {
        return new u(v);
    }

    public static ByteString nioByteString(ByteBuffer byteBuffer0) {
        return new NioByteString(byteBuffer0);
    }

    public abstract int partialHash(int arg1, int arg2, int arg3);

    public abstract int partialIsValidUtf8(int arg1, int arg2, int arg3);

    public final int peekCachedHashCode() {
        return this.hash;
    }

    private static ByteString readChunk(InputStream inputStream0, int v) {
        byte[] arr_b = new byte[v];
        int v1;
        for(v1 = 0; v1 < v; v1 += v2) {
            int v2 = inputStream0.read(arr_b, v1, v - v1);
            if(v2 == -1) {
                break;
            }
        }
        return v1 == 0 ? null : ByteString.copyFrom(arr_b, 0, v1);
    }

    public static ByteString readFrom(InputStream inputStream0) {
        return ByteString.readFrom(inputStream0, 0x100, 0x2000);
    }

    public static ByteString readFrom(InputStream inputStream0, int v) {
        return ByteString.readFrom(inputStream0, v, v);
    }

    public static ByteString readFrom(InputStream inputStream0, int v, int v1) {
        ArrayList arrayList0 = new ArrayList();
        ByteString byteString0;
        while((byteString0 = ByteString.readChunk(inputStream0, v)) != null) {
            arrayList0.add(byteString0);
            v = Math.min(v * 2, v1);
        }
        return ByteString.copyFrom(arrayList0);
    }

    public abstract int size();

    public final boolean startsWith(ByteString byteString0) {
        return this.size() >= byteString0.size() && this.substring(0, byteString0.size()).equals(byteString0);
    }

    public final ByteString substring(int v) {
        return this.substring(v, this.size());
    }

    public abstract ByteString substring(int arg1, int arg2);

    public final byte[] toByteArray() {
        int v = this.size();
        if(v == 0) {
            return j1.EMPTY_BYTE_ARRAY;
        }
        byte[] arr_b = new byte[v];
        this.copyToInternal(arr_b, 0, 0, v);
        return arr_b;
    }

    private static int toInt(byte b) [...] // Inlined contents

    @Override
    public final String toString() {
        String s = this.truncateAndEscapeForDisplay();
        return j0.r(a.v("<ByteString@", this.size(), Integer.toHexString(System.identityHashCode(this)), " size=", " contents=\""), s, "\">");
    }

    public final String toString(String s) {
        try {
            return this.toString(Charset.forName(s));
        }
        catch(UnsupportedCharsetException unsupportedCharsetException0) {
            UnsupportedEncodingException unsupportedEncodingException0 = new UnsupportedEncodingException(s);
            unsupportedEncodingException0.initCause(unsupportedCharsetException0);
            throw unsupportedEncodingException0;
        }
    }

    public final String toString(Charset charset0) {
        return this.size() == 0 ? "" : this.toStringInternal(charset0);
    }

    public abstract String toStringInternal(Charset arg1);

    public final String toStringUtf8() {
        return this.toString(j1.a);
    }

    private String truncateAndEscapeForDisplay() {
        return this.size() > 50 ? E2.i(this.substring(0, 0x2F)) + "..." : E2.i(this);
    }

    public static Comparator unsignedLexicographicalComparator() {
        return ByteString.UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    public static ByteString wrap(ByteBuffer byteBuffer0) {
        if(byteBuffer0.hasArray()) {
            int v = byteBuffer0.arrayOffset();
            return ByteString.wrap(byteBuffer0.array(), byteBuffer0.position() + v, byteBuffer0.remaining());
        }
        return new NioByteString(byteBuffer0);
    }

    public static ByteString wrap(byte[] arr_b) {
        return new LiteralByteString(arr_b);
    }

    public static ByteString wrap(byte[] arr_b, int v, int v1) {
        return new BoundedByteString(arr_b, v, v1);
    }

    public abstract void writeTo(l arg1);

    public abstract void writeTo(OutputStream arg1);

    public final void writeTo(OutputStream outputStream0, int v, int v1) {
        ByteString.checkRange(v, v + v1, this.size());
        if(v1 > 0) {
            this.writeToInternal(outputStream0, v, v1);
        }
    }

    public abstract void writeToInternal(OutputStream arg1, int arg2, int arg3);

    public abstract void writeToReverse(l arg1);
}

