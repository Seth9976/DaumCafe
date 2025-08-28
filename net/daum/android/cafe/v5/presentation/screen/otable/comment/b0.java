package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import B.e;
import V7.d;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.base.X;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

public final class b0 implements d, List, X {
    public static final int $stable = 0;
    public static final a0 Companion = null;
    public static final int RECOMMEND_COMMENTS_MAX_OVER_COUNT = 200;
    public final List b;
    public int c;
    public boolean d;
    public Long e;
    public long f;
    public boolean g;
    public boolean h;
    public final long i;

    static {
        b0.Companion = new a0(null);
        b0.$stable = 8;
    }

    public b0(List list0, int v, boolean z, Long long0, long v1, boolean z1, boolean z2, long v2) {
        A.checkNotNullParameter(list0, "list");
        super();
        this.b = list0;
        this.c = v;
        this.d = z;
        this.e = long0;
        this.f = v1;
        this.g = z1;
        this.h = z2;
        this.i = v2;
    }

    public b0(List list0, int v, boolean z, Long long0, long v1, boolean z1, boolean z2, long v2, int v3, s s0) {
        this(list0, v, ((v3 & 4) == 0 ? z : false), ((v3 & 8) == 0 ? long0 : null), ((v3 & 16) == 0 ? v1 : -1L), ((v3 & 0x20) == 0 ? z1 : false), ((v3 & 0x40) == 0 ? z2 : false), ((v3 & 0x80) == 0 ? v2 : System.currentTimeMillis()));
    }

    @Override
    public void add(int v, Object object0) {
        this.add(v, ((OtablePostComment)object0));
    }

    public void add(int v, OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "element");
        this.b.add(v, otablePostComment0);
    }

    @Override
    public boolean add(Object object0) {
        return this.add(((OtablePostComment)object0));
    }

    public boolean add(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "element");
        return this.b.add(otablePostComment0);
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.addAll(v, collection0);
    }

    @Override
    public boolean addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.addAll(collection0);
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    public final int component2() {
        return this.c;
    }

    public final boolean component3() {
        return this.d;
    }

    public final Long component4() {
        return this.e;
    }

    public final long component5() {
        return this.f;
    }

    public final boolean component6() {
        return this.g;
    }

    public final boolean component7() {
        return this.h;
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 instanceof OtablePostComment ? this.contains(((OtablePostComment)object0)) : false;
    }

    public boolean contains(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "element");
        return this.b.contains(otablePostComment0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.containsAll(collection0);
    }

    public final b0 copy(List list0, int v, boolean z, Long long0, long v1, boolean z1, boolean z2, long v2) {
        A.checkNotNullParameter(list0, "list");
        return new b0(list0, v, z, long0, v1, z1, z2, v2);
    }

    public static b0 copy$default(b0 b00, List list0, int v, boolean z, Long long0, long v1, boolean z1, boolean z2, long v2, int v3, Object object0) {
        List list1 = (v3 & 1) == 0 ? list0 : b00.b;
        int v4 = (v3 & 2) == 0 ? v : b00.c;
        boolean z3 = (v3 & 4) == 0 ? z : b00.d;
        Long long1 = (v3 & 8) == 0 ? long0 : b00.e;
        long v5 = (v3 & 16) == 0 ? v1 : b00.f;
        boolean z4 = (v3 & 0x20) == 0 ? z1 : b00.g;
        boolean z5 = (v3 & 0x40) == 0 ? z2 : b00.h;
        return (v3 & 0x80) == 0 ? b00.copy(list1, v4, z3, long1, v5, z4, z5, v2) : b00.copy(list1, v4, z3, long1, v5, z4, z5, b00.i);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.X
    public Object copyObj() {
        return this.copyObj();
    }

    public b0 copyObj() {
        return b0.copy$default(this, null, 0, false, null, 0L, false, false, System.currentTimeMillis(), 0x7F, null);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b0)) {
            return false;
        }
        if(!A.areEqual(this.b, ((b0)object0).b)) {
            return false;
        }
        if(this.c != ((b0)object0).c) {
            return false;
        }
        if(this.d != ((b0)object0).d) {
            return false;
        }
        if(!A.areEqual(this.e, ((b0)object0).e)) {
            return false;
        }
        if(this.f != ((b0)object0).f) {
            return false;
        }
        if(this.g != ((b0)object0).g) {
            return false;
        }
        return this.h == ((b0)object0).h ? this.i == ((b0)object0).i : false;
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public OtablePostComment get(int v) {
        return (OtablePostComment)this.b.get(v);
    }

    public final long getAndResetScrollToCommentIdAsLong() {
        long v = this.f;
        this.f = -1L;
        return v;
    }

    public final boolean getHasNext() {
        return this.h;
    }

    public final boolean getHasPrev() {
        return this.g;
    }

    public final boolean getNeedShowItemForOverCount() {
        return this.d;
    }

    public final Long getReadUpToHereCommentId() {
        return this.e;
    }

    public final long getScrollToCommentIdAfterLoaded() {
        return this.f;
    }

    public int getSize() {
        return this.b.size();
    }

    public final int getTotalCount() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = j0.f(j0.c(this.c, this.b.hashCode() * 0x1F, 0x1F), 0x1F, this.d);
        return this.e == null ? Long.hashCode(this.i) + j0.f(j0.f(a.c(v * 0x1F, 0x1F, this.f), 0x1F, this.g), 0x1F, this.h) : Long.hashCode(this.i) + j0.f(j0.f(a.c((v + this.e.hashCode()) * 0x1F, 0x1F, this.f), 0x1F, this.g), 0x1F, this.h);
    }

    @Override
    public final int indexOf(Object object0) {
        return object0 instanceof OtablePostComment ? this.indexOf(((OtablePostComment)object0)) : -1;
    }

    public int indexOf(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "element");
        return this.b.indexOf(otablePostComment0);
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty() && this.c >= 0;
    }

    @Override
    public Iterator iterator() {
        return this.b.iterator();
    }

    @Override
    public final int lastIndexOf(Object object0) {
        return object0 instanceof OtablePostComment ? this.lastIndexOf(((OtablePostComment)object0)) : -1;
    }

    public int lastIndexOf(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "element");
        return this.b.lastIndexOf(otablePostComment0);
    }

    @Override
    public ListIterator listIterator() {
        return this.b.listIterator();
    }

    @Override
    public ListIterator listIterator(int v) {
        return this.b.listIterator(v);
    }

    @Override
    public Object remove(int v) {
        return this.remove(v);
    }

    public final OtablePostComment remove(int v) {
        return this.removeAt(v);
    }

    @Override
    public final boolean remove(Object object0) {
        return object0 instanceof OtablePostComment ? this.remove(((OtablePostComment)object0)) : false;
    }

    public boolean remove(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "element");
        return this.b.remove(otablePostComment0);
    }

    @Override
    public boolean removeAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.removeAll(collection0);
    }

    public OtablePostComment removeAt(int v) {
        return (OtablePostComment)this.b.remove(v);
    }

    @Override
    public boolean retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.retainAll(collection0);
    }

    @Override
    public Object set(int v, Object object0) {
        return this.set(v, ((OtablePostComment)object0));
    }

    public OtablePostComment set(int v, OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "element");
        return (OtablePostComment)this.b.set(v, otablePostComment0);
    }

    public final void setHasNext(boolean z) {
        this.h = z;
    }

    public final void setHasPrev(boolean z) {
        this.g = z;
    }

    public final void setNeedShowItemForOverCount(boolean z) {
        this.d = z;
    }

    public final void setReadUpToHereCommentId(Long long0) {
        this.e = long0;
    }

    public final void setScrollToCommentIdAfterLoaded(long v) {
        this.f = v;
    }

    public final void setTotalCount(int v) {
        this.c = v;
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public List subList(int v, int v1) {
        return this.b.subList(v, v1);
    }

    @Override
    public Object[] toArray() {
        return r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        return r.toArray(this, arr_object);
    }

    @Override
    public String toString() {
        int v = this.c;
        boolean z = this.d;
        Long long0 = this.e;
        long v1 = this.f;
        boolean z1 = this.g;
        boolean z2 = this.h;
        StringBuilder stringBuilder0 = new StringBuilder("CommentListWithMeta(list=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", totalCount=");
        stringBuilder0.append(v);
        stringBuilder0.append(", needShowItemForOverCount=");
        stringBuilder0.append(z);
        stringBuilder0.append(", readUpToHereCommentId=");
        stringBuilder0.append(long0);
        stringBuilder0.append(", scrollToCommentIdAfterLoaded=");
        stringBuilder0.append(v1);
        stringBuilder0.append(", hasPrev=");
        stringBuilder0.append(z1);
        stringBuilder0.append(", hasNext=");
        stringBuilder0.append(z2);
        stringBuilder0.append(", revisionTimeStamp=");
        return e.n(this.i, ")", stringBuilder0);
    }
}

