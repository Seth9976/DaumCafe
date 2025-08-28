package qa;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.A;

public final class k extends l {
    public static final int $stable = 8;
    public final List b;
    public final boolean c;
    public final int d;

    public k(List list0, boolean z) {
        A.checkNotNullParameter(list0, "pageList");
        Integer integer0 = null;
        super(null);
        this.b = list0;
        this.c = z;
        Iterator iterator0 = list0.iterator();
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Integer integer1 = ((j)object0).getItemList().size();
            while(true) {
                integer0 = integer1;
            label_10:
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object1 = iterator0.next();
                Integer integer2 = ((j)object1).getItemList().size();
                if(integer0.compareTo(integer2) < 0) {
                    integer1 = integer2;
                    continue;
                }
                if(false) {
                    break;
                }
                goto label_10;
            }
        }
        this.d = integer0 == null ? 0 : ((int)integer0);
    }

    public final List component1() {
        return this.b;
    }

    public final boolean component2() {
        return this.c;
    }

    public final k copy(List list0, boolean z) {
        A.checkNotNullParameter(list0, "pageList");
        return new k(list0, z);
    }

    public static k copy$default(k k0, List list0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = k0.b;
        }
        if((v & 2) != 0) {
            z = k0.c;
        }
        return k0.copy(list0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof k)) {
            return false;
        }
        return A.areEqual(this.b, ((k)object0).b) ? this.c == ((k)object0).c : false;
    }

    public final int getMaxItemCount() {
        return this.d;
    }

    public final List getPageList() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.c) + this.b.hashCode() * 0x1F;
    }

    public final boolean isCommentVisible() {
        return this.c;
    }

    @Override
    public String toString() {
        return "Popular(pageList=" + this.b + ", isCommentVisible=" + this.c + ")";
    }
}

