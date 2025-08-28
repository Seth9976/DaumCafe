package kotlin.io;

import androidx.compose.ui.contentcapture.a;
import java.io.File;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class f {
    public final File a;
    public final List b;

    public f(File file0, List list0) {
        A.checkNotNullParameter(file0, "root");
        A.checkNotNullParameter(list0, "segments");
        super();
        this.a = file0;
        this.b = list0;
    }

    public final File component1() {
        return this.a;
    }

    public final List component2() {
        return this.b;
    }

    public final f copy$kotlin_stdlib(File file0, List list0) {
        A.checkNotNullParameter(file0, "root");
        A.checkNotNullParameter(list0, "segments");
        return new f(file0, list0);
    }

    public static f copy$kotlin_stdlib$default(f f0, File file0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            file0 = f0.a;
        }
        if((v & 2) != 0) {
            list0 = f0.b;
        }
        return f0.copy$kotlin_stdlib(file0, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        return A.areEqual(this.a, ((f)object0).a) ? A.areEqual(this.b, ((f)object0).b) : false;
    }

    public final File getRoot() {
        return this.a;
    }

    public final String getRootName() {
        String s = this.a.getPath();
        A.checkNotNullExpressionValue(s, "getPath(...)");
        return s;
    }

    public final List getSegments() {
        return this.b;
    }

    public final int getSize() {
        return this.b.size();
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    public final boolean isRooted() {
        String s = this.a.getPath();
        A.checkNotNullExpressionValue(s, "getPath(...)");
        return s.length() > 0;
    }

    public final File subPath(int v, int v1) {
        if(v < 0 || v > v1 || v1 > this.getSize()) {
            throw new IllegalArgumentException();
        }
        List list0 = this.b.subList(v, v1);
        String s = File.separator;
        A.checkNotNullExpressionValue(s, "separator");
        return new File(s0.joinToString$default(list0, s, null, null, 0, null, null, 62, null));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("FilePathComponents(root=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", segments=");
        return a.u(stringBuilder0, this.b, ')');
    }
}

