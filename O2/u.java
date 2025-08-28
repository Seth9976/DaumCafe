package o2;

import x2.b;
import x2.c;

public final class u extends c {
    public final b d;
    public final c e;
    public final q2.b f;

    public u(b b0, c c0, q2.b b1) {
        this.d = b0;
        this.e = c0;
        this.f = b1;
        super();
    }

    @Override  // x2.c
    public Object getValue(b b0) {
        return this.getValue(b0);
    }

    public q2.b getValue(b b0) {
        this.d.set(b0.getStartFrame(), b0.getEndFrame(), ((q2.b)b0.getStartValue()).text, ((q2.b)b0.getEndValue()).text, b0.getLinearKeyframeProgress(), b0.getInterpolatedKeyframeProgress(), b0.getOverallProgress());
        Object object0 = this.e.getValue(this.d);
        Object object1 = b0.getInterpolatedKeyframeProgress() == 1.0f ? b0.getEndValue() : b0.getStartValue();
        this.f.set(((String)object0), ((q2.b)object1).fontName, ((q2.b)object1).size, ((q2.b)object1).justification, ((q2.b)object1).tracking, ((q2.b)object1).lineHeight, ((q2.b)object1).baselineShift, ((q2.b)object1).color, ((q2.b)object1).strokeColor, ((q2.b)object1).strokeWidth, ((q2.b)object1).strokeOverFill, ((q2.b)object1).boxPosition, ((q2.b)object1).boxSize);
        return this.f;
    }
}

