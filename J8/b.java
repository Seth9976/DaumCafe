package j8;

import java.util.List;
import kotlin.collections.G;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader.Kind;
import o8.h;

public final class b {
    public final KotlinClassHeader.Kind a;
    public final h b;
    public final String[] c;
    public final String[] d;
    public final String[] e;
    public final String f;
    public final int g;

    public b(KotlinClassHeader.Kind kotlinClassHeader$Kind0, h h0, String[] arr_s, String[] arr_s1, String[] arr_s2, String s, int v, String s1, byte[] arr_b) {
        A.checkNotNullParameter(kotlinClassHeader$Kind0, "kind");
        A.checkNotNullParameter(h0, "metadataVersion");
        super();
        this.a = kotlinClassHeader$Kind0;
        this.b = h0;
        this.c = arr_s;
        this.d = arr_s1;
        this.e = arr_s2;
        this.f = s;
        this.g = v;
    }

    public final String[] getData() {
        return this.c;
    }

    public final String[] getIncompatibleData() {
        return this.d;
    }

    public final KotlinClassHeader.Kind getKind() {
        return this.a;
    }

    public final h getMetadataVersion() {
        return this.b;
    }

    public final String getMultifileClassName() {
        return this.a == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART ? this.f : null;
    }

    public final List getMultifilePartNames() {
        List list0 = null;
        String[] arr_s = this.a == KotlinClassHeader.Kind.MULTIFILE_CLASS ? this.c : null;
        if(arr_s != null) {
            list0 = G.asList(arr_s);
        }
        return list0 == null ? h0.emptyList() : list0;
    }

    public final String[] getStrings() {
        return this.e;
    }

    public final boolean isPreRelease() {
        return (this.g & 2) != 0;
    }

    public final boolean isUnstableFirBinary() {
        return (this.g & 0x40) != 0 && (this.g & 0x20) == 0;
    }

    public final boolean isUnstableJvmIrBinary() {
        return (this.g & 16) != 0 && (this.g & 0x20) == 0;
    }

    @Override
    public String toString() {
        return this.a + " version=" + this.b;
    }
}

