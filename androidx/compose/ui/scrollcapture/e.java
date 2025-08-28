package androidx.compose.ui.scrollcapture;

import U7.p;
import Z7.B;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;

public final class e {
    public final int a;
    public final p b;
    public float c;

    public e(int v, p p0) {
        super();
        this.a = v;
        this.b = p0;
    }

    public final Object a(float f, d d0) {
        e e0;
        RelativeScroller.scrollBy.1 relativeScroller$scrollBy$10;
        if(d0 instanceof RelativeScroller.scrollBy.1) {
            relativeScroller$scrollBy$10 = (RelativeScroller.scrollBy.1)d0;
            int v = relativeScroller$scrollBy$10.label;
            if((v & 0x80000000) == 0) {
                relativeScroller$scrollBy$10 = new RelativeScroller.scrollBy.1(this, d0);
            }
            else {
                relativeScroller$scrollBy$10.label = v ^ 0x80000000;
            }
        }
        else {
            relativeScroller$scrollBy$10 = new RelativeScroller.scrollBy.1(this, d0);
        }
        Object object0 = relativeScroller$scrollBy$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(relativeScroller$scrollBy$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                relativeScroller$scrollBy$10.L$0 = this;
                relativeScroller$scrollBy$10.label = 1;
                object0 = this.b.invoke(O7.a.boxFloat(f), relativeScroller$scrollBy$10);
                if(object0 == object1) {
                    return object1;
                }
                e0 = this;
                break;
            }
            case 1: {
                e0 = (e)relativeScroller$scrollBy$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        e0.c += ((Number)object0).floatValue();
        return L.INSTANCE;
    }

    public static final Object access$scrollBy(e e0, float f, d d0) {
        return e0.a(f, d0);
    }

    public final float getScrollAmount() {
        return this.c;
    }

    public final int mapOffsetToViewport(int v) {
        return B.coerceIn(v - W7.d.roundToInt(this.c), 0, this.a);
    }

    public final void reset() {
        this.c = 0.0f;
    }

    public final Object scrollRangeIntoView(int v, int v1, d d0) {
        if(v > v1) {
            throw new IllegalArgumentException(("Expected min=" + v + " ≤ max=" + v1).toString());
        }
        int v2 = v1 - v;
        int v3 = this.a;
        if(v2 > v3) {
            throw new IllegalArgumentException(("Expected range (" + v2 + ") to be ≤ viewportSize=" + v3).toString());
        }
        float f = this.c;
        if(((float)v) >= f && ((float)v1) <= ((float)v3) + f) {
            return L.INSTANCE;
        }
        if(((float)v) >= f) {
            v = v1 - v3;
        }
        Object object0 = this.scrollTo(((float)v), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object scrollTo(float f, d d0) {
        Object object0 = this.a(f - this.c, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

