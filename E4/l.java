package e4;

import W3.e;
import android.text.SpannableStringBuilder;
import j4.Y;
import j4.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class l implements e {
    public final List b;
    public final int c;
    public final long[] d;
    public final long[] e;

    public l(List list0) {
        super();
        this.b = list0;
        int v = list0.size();
        this.c = v;
        this.d = new long[v * 2];
        for(int v1 = 0; v1 < this.c; ++v1) {
            f f0 = (f)list0.get(v1);
            this.d[v1 * 2] = f0.startTime;
            this.d[v1 * 2 + 1] = f0.endTime;
        }
        long[] arr_v = Arrays.copyOf(this.d, this.d.length);
        this.e = arr_v;
        Arrays.sort(arr_v);
    }

    @Override  // W3.e
    public List getCues(long v) {
        List list0 = new ArrayList();
        CharSequence charSequence0 = null;
        Object object0 = null;
        for(int v1 = 0; v1 < this.c; ++v1) {
            if(this.d[v1 * 2] <= v && v < this.d[v1 * 2 + 1]) {
                f f0 = (f)this.b.get(v1);
                if(!f0.isNormalCue()) {
                    ((ArrayList)list0).add(f0);
                }
                else if(object0 == null) {
                    object0 = f0;
                }
                else if(charSequence0 == null) {
                    charSequence0 = new SpannableStringBuilder();
                    ((SpannableStringBuilder)charSequence0).append(((CharSequence)a.checkNotNull(object0.text))).append("\n").append(((CharSequence)a.checkNotNull(f0.text)));
                }
                else {
                    ((SpannableStringBuilder)charSequence0).append("\n").append(((CharSequence)a.checkNotNull(f0.text)));
                }
            }
        }
        if(charSequence0 != null) {
            ((ArrayList)list0).add(new e4.e().setText(charSequence0).build());
            return list0;
        }
        if(object0 != null) {
            ((ArrayList)list0).add(object0);
        }
        return list0;
    }

    @Override  // W3.e
    public long getEventTime(int v) {
        boolean z = false;
        a.checkArgument(v >= 0);
        long[] arr_v = this.e;
        if(v < arr_v.length) {
            z = true;
        }
        a.checkArgument(z);
        return arr_v[v];
    }

    @Override  // W3.e
    public int getEventTimeCount() {
        return this.e.length;
    }

    @Override  // W3.e
    public int getNextEventTimeIndex(long v) {
        int v1 = Y.binarySearchCeil(this.e, v, false, false);
        return v1 < this.e.length ? v1 : -1;
    }
}

