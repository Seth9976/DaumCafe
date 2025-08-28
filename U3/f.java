package U3;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;

public final class f {
    public final EventMessage[] events;
    public final long[] presentationTimesUs;
    public final String schemeIdUri;
    public final long timescale;
    public final String value;

    public f(String s, String s1, long v, long[] arr_v, EventMessage[] arr_eventMessage) {
        super();
        this.schemeIdUri = s;
        this.value = s1;
        this.timescale = v;
        this.presentationTimesUs = arr_v;
        this.events = arr_eventMessage;
    }

    public String id() {
        return this.schemeIdUri + "/" + this.value;
    }
}

