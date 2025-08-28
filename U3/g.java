package U3;

import java.util.Collections;
import java.util.List;

public final class g {
    public final List adaptationSets;
    public final e assetIdentifier;
    public final List eventStreams;
    public final String id;
    public final long startMs;

    public g(String s, long v, List list0) {
        this(s, v, list0, Collections.emptyList(), null);
    }

    public g(String s, long v, List list0, List list1) {
        this(s, v, list0, list1, null);
    }

    public g(String s, long v, List list0, List list1, e e0) {
        super();
        this.id = s;
        this.startMs = v;
        this.adaptationSets = Collections.unmodifiableList(list0);
        this.eventStreams = Collections.unmodifiableList(list1);
        this.assetIdentifier = e0;
    }

    public int getAdaptationSetIndex(int v) {
        int v1 = this.adaptationSets.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            if(((a)this.adaptationSets.get(v2)).type == v) {
                return v2;
            }
        }
        return -1;
    }
}

