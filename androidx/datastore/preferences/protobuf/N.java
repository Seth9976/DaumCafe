package androidx.datastore.preferences.protobuf;

import java.util.Comparator;

public final class n implements Comparator {
    public int compare(ByteString byteString0, ByteString byteString1) {
        r r0 = byteString0.iterator();
        r r1 = byteString1.iterator();
        while(r0.hasNext() && r1.hasNext()) {
            int v = ByteString.access$200(r0.nextByte()).compareTo(ByteString.access$200(r1.nextByte()));
            if(v != 0) {
                return v;
            }
            if(false) {
                break;
            }
        }
        return byteString0.size().compareTo(byteString1.size());
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((ByteString)object0), ((ByteString)object1));
    }
}

