package androidx.core.view;

import android.content.ClipData.Item;
import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import android.view.ContentInfo;
import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Predicate;

public final class n {
    public static final int FLAG_CONVERT_TO_PLAIN_TEXT = 1;
    public static final int SOURCE_APP = 0;
    public static final int SOURCE_AUTOFILL = 4;
    public static final int SOURCE_CLIPBOARD = 1;
    public static final int SOURCE_DRAG_AND_DROP = 3;
    public static final int SOURCE_INPUT_METHOD = 2;
    public static final int SOURCE_PROCESS_TEXT = 5;
    public final l a;

    public n(l l0) {
        super();
        this.a = l0;
    }

    public static ClipData a(ClipDescription clipDescription0, ArrayList arrayList0) {
        ClipData clipData0 = new ClipData(new ClipDescription(clipDescription0), ((ClipData.Item)arrayList0.get(0)));
        for(int v = 1; v < arrayList0.size(); ++v) {
            clipData0.addItem(((ClipData.Item)arrayList0.get(v)));
        }
        return clipData0;
    }

    public static Pair b(ClipData clipData0, androidx.core.util.n n0) {
        ArrayList arrayList0 = null;
        ArrayList arrayList1 = null;
        for(int v = 0; v < clipData0.getItemCount(); ++v) {
            ClipData.Item clipData$Item0 = clipData0.getItemAt(v);
            if(n0.test(clipData$Item0)) {
                if(arrayList0 == null) {
                    arrayList0 = new ArrayList();
                }
                arrayList0.add(clipData$Item0);
            }
            else {
                if(arrayList1 == null) {
                    arrayList1 = new ArrayList();
                }
                arrayList1.add(clipData$Item0);
            }
        }
        if(arrayList0 == null) {
            return Pair.create(null, clipData0);
        }
        return arrayList1 == null ? Pair.create(clipData0, null) : Pair.create(n.a(clipData0.getDescription(), arrayList0), n.a(clipData0.getDescription(), arrayList1));
    }

    public ClipData getClip() {
        return this.a.getClip();
    }

    public Bundle getExtras() {
        return this.a.getExtras();
    }

    public int getFlags() {
        return this.a.getFlags();
    }

    public Uri getLinkUri() {
        return this.a.getLinkUri();
    }

    public int getSource() {
        return this.a.getSource();
    }

    public static Pair partition(ContentInfo contentInfo0, Predicate predicate0) {
        return f.partition(contentInfo0, predicate0);
    }

    public Pair partition(androidx.core.util.n n0) {
        ClipData clipData0 = this.a.getClip();
        n n1 = null;
        if(clipData0.getItemCount() == 1) {
            boolean z = n0.test(clipData0.getItemAt(0));
            if(!z) {
                n1 = this;
            }
            return Pair.create((z ? this : null), n1);
        }
        Pair pair0 = n.b(clipData0, n0);
        if(pair0.first == null) {
            return Pair.create(null, this);
        }
        return pair0.second == null ? Pair.create(this, null) : Pair.create(new g(this).setClip(((ClipData)pair0.first)).build(), new g(this).setClip(((ClipData)pair0.second)).build());
    }

    public ContentInfo toContentInfo() {
        ContentInfo contentInfo0 = this.a.getWrapped();
        Objects.requireNonNull(contentInfo0);
        return contentInfo0;
    }

    public static n toContentInfoCompat(ContentInfo contentInfo0) {
        return new n(new k(contentInfo0));
    }

    @Override
    public String toString() {
        return this.a.toString();
    }
}

