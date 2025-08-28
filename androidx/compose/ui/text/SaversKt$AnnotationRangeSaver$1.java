package androidx.compose.ui.text;

import U7.p;
import androidx.compose.runtime.saveable.l;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0006\u001A\u0004\u0018\u00010\u0002*\u00020\u00002\u000E\u0010\u0003\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/ui/text/g;", "", "it", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/ui/text/g;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.AnnotationRangeSaver.1 extends Lambda implements p {
    public static final SaversKt.AnnotationRangeSaver.1 INSTANCE;

    static {
        SaversKt.AnnotationRangeSaver.1.INSTANCE = new SaversKt.AnnotationRangeSaver.1();
    }

    public SaversKt.AnnotationRangeSaver.1() {
        super(2);
    }

    public final Object invoke(l l0, g g0) {
        AnnotationType annotationType0;
        Object object0 = g0.getItem();
        if(object0 instanceof C) {
            annotationType0 = AnnotationType.Paragraph;
        }
        else if(object0 instanceof S) {
            annotationType0 = AnnotationType.Span;
        }
        else if(object0 instanceof p0) {
            annotationType0 = AnnotationType.VerbatimTts;
        }
        else if(object0 instanceof o0) {
            annotationType0 = AnnotationType.Url;
        }
        else if(object0 instanceof q) {
            annotationType0 = AnnotationType.Link;
        }
        else {
            annotationType0 = object0 instanceof androidx.compose.ui.text.p ? AnnotationType.Clickable : AnnotationType.String;
        }
        switch(N.$EnumSwitchMapping$0[annotationType0.ordinal()]) {
            case 1: {
                Object object1 = g0.getItem();
                A.checkNotNull(object1, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                return h0.arrayListOf(new Object[]{annotationType0, Q.save(((C)object1), Q.getParagraphStyleSaver(), l0), g0.getStart(), g0.getEnd(), g0.getTag()});
            }
            case 2: {
                Object object2 = g0.getItem();
                A.checkNotNull(object2, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                return h0.arrayListOf(new Object[]{annotationType0, Q.save(((S)object2), Q.getSpanStyleSaver(), l0), g0.getStart(), g0.getEnd(), g0.getTag()});
            }
            case 3: {
                Object object3 = g0.getItem();
                A.checkNotNull(object3, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                return h0.arrayListOf(new Object[]{annotationType0, Q.save(((p0)object3), Q.d, l0), g0.getStart(), g0.getEnd(), g0.getTag()});
            }
            case 4: {
                Object object4 = g0.getItem();
                A.checkNotNull(object4, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                return h0.arrayListOf(new Object[]{annotationType0, Q.save(((o0)object4), Q.e, l0), g0.getStart(), g0.getEnd(), g0.getTag()});
            }
            case 5: {
                Object object5 = g0.getItem();
                A.checkNotNull(object5, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                return h0.arrayListOf(new Object[]{annotationType0, Q.save(((q)object5), Q.f, l0), g0.getStart(), g0.getEnd(), g0.getTag()});
            }
            case 6: {
                Object object6 = g0.getItem();
                A.checkNotNull(object6, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                return h0.arrayListOf(new Object[]{annotationType0, Q.save(((androidx.compose.ui.text.p)object6), Q.g, l0), g0.getStart(), g0.getEnd(), g0.getTag()});
            }
            case 7: {
                return h0.arrayListOf(new Object[]{annotationType0, g0.getItem(), g0.getStart(), g0.getEnd(), g0.getTag()});
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((g)object1));
    }
}

