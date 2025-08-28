package androidx.datastore.preferences.protobuf;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class d2 implements Iterator {
    public final ArrayDeque b;
    public LeafByteString c;

    public d2(ByteString byteString0) {
        super();
        if(byteString0 instanceof RopeByteString) {
            ArrayDeque arrayDeque0 = new ArrayDeque(((RopeByteString)byteString0).getTreeDepth());
            this.b = arrayDeque0;
            arrayDeque0.push(((RopeByteString)byteString0));
            ByteString byteString1;
            for(byteString1 = ((RopeByteString)byteString0).left; byteString1 instanceof RopeByteString; byteString1 = ((RopeByteString)byteString1).left) {
                this.b.push(((RopeByteString)byteString1));
            }
            this.c = (LeafByteString)byteString1;
            return;
        }
        this.b = null;
        this.c = (LeafByteString)byteString0;
    }

    @Override
    public boolean hasNext() {
        return this.c != null;
    }

    public LeafByteString next() {
        LeafByteString byteString$LeafByteString1;
        LeafByteString byteString$LeafByteString0 = this.c;
        if(byteString$LeafByteString0 == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque0 = this.b;
            if(arrayDeque0 == null || arrayDeque0.isEmpty()) {
                byteString$LeafByteString1 = null;
                this.c = byteString$LeafByteString1;
                return byteString$LeafByteString0;
            }
            ByteString byteString0;
            for(byteString0 = ((RopeByteString)arrayDeque0.pop()).right; byteString0 instanceof RopeByteString; byteString0 = ((RopeByteString)byteString0).left) {
                arrayDeque0.push(((RopeByteString)byteString0));
            }
        }
        while(((LeafByteString)byteString0).isEmpty());
        byteString$LeafByteString1 = (LeafByteString)byteString0;
        this.c = byteString$LeafByteString1;
        return byteString$LeafByteString0;
    }

    @Override
    public Object next() {
        return this.next();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}

