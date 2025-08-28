package okio.internal;

import U7.p;
import java.io.IOException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;
import okio.n;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "headerId", "", "dataSize", "Lkotlin/L;", "invoke", "(IJ)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ZipFilesKt.readOrSkipLocalHeader.1 extends Lambda implements p {
    final Ref.ObjectRef $createdAtMillis;
    final Ref.ObjectRef $lastAccessedAtMillis;
    final Ref.ObjectRef $lastModifiedAtMillis;
    final n $this_readOrSkipLocalHeader;

    public ZipFilesKt.readOrSkipLocalHeader.1(n n0, Ref.ObjectRef ref$ObjectRef0, Ref.ObjectRef ref$ObjectRef1, Ref.ObjectRef ref$ObjectRef2) {
        this.$this_readOrSkipLocalHeader = n0;
        this.$lastModifiedAtMillis = ref$ObjectRef0;
        this.$lastAccessedAtMillis = ref$ObjectRef1;
        this.$createdAtMillis = ref$ObjectRef2;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((Number)object0).intValue(), ((Number)object1).longValue());
        return L.INSTANCE;
    }

    public final void invoke(int v, long v1) {
        long v2 = 1L;
        if(v == 0x5455) {
            if(Long.compare(v1, 1L) < 0) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            int v3 = this.$this_readOrSkipLocalHeader.readByte();
            boolean z = false;
            boolean z1 = (v3 & 1) == 1;
            boolean z2 = (v3 & 2) == 2;
            if((v3 & 4) == 4) {
                z = true;
            }
            n n0 = this.$this_readOrSkipLocalHeader;
            if(z1) {
                v2 = 5L;
            }
            if(z2) {
                v2 += 4L;
            }
            if(z) {
                v2 += 4L;
            }
            if(v1 < v2) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            if(z1) {
                this.$lastModifiedAtMillis.element = (long)(((long)n0.readIntLe()) * 1000L);
            }
            if(z2) {
                this.$lastAccessedAtMillis.element = (long)(((long)this.$this_readOrSkipLocalHeader.readIntLe()) * 1000L);
            }
            if(z) {
                this.$createdAtMillis.element = (long)(((long)this.$this_readOrSkipLocalHeader.readIntLe()) * 1000L);
            }
        }
    }
}

