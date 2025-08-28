package b0;

import D0.d;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import d0.f;
import d0.g;
import java.text.BreakIterator;
import java.util.PriorityQueue;
import kotlin.Pair;

public abstract class r {
    // 去混淆评级： 低(30)
    public static final boolean access$shouldIncreaseMaxIntrinsic(float f, CharSequence charSequence0, TextPaint textPaint0) {
        return f != 0.0f && (charSequence0 instanceof Spanned && (u.hasSpan(((Spanned)charSequence0), g.class) || u.hasSpan(((Spanned)charSequence0), f.class)) || textPaint0.getLetterSpacing() != 0.0f);
    }

    public static final float minIntrinsicWidth(CharSequence charSequence0, TextPaint textPaint0) {
        BreakIterator breakIterator0 = BreakIterator.getLineInstance(textPaint0.getTextLocale());
        int v = 0;
        breakIterator0.setText(new k(charSequence0, 0, charSequence0.length()));
        PriorityQueue priorityQueue0 = new PriorityQueue(10, new d(6));
        for(int v1 = breakIterator0.next(); true; v1 = breakIterator0.next()) {
            int v2 = v;
            v = v1;
            int v3 = v2;
            if(v == -1) {
                break;
            }
            if(priorityQueue0.size() < 10) {
                priorityQueue0.add(new Pair(v3, v));
            }
            else {
                Pair pair0 = (Pair)priorityQueue0.peek();
                if(pair0 != null && ((Number)pair0.getSecond()).intValue() - ((Number)pair0.getFirst()).intValue() < v - v3) {
                    priorityQueue0.poll();
                    priorityQueue0.add(new Pair(v3, v));
                }
            }
        }
        float f = 0.0f;
        for(Object object0: priorityQueue0) {
            f = Math.max(f, Layout.getDesiredWidth(charSequence0, ((Number)((Pair)object0).component1()).intValue(), ((Number)((Pair)object0).component2()).intValue(), textPaint0));
        }
        return f;
    }
}

