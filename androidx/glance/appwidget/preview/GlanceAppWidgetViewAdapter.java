package androidx.glance.appwidget.preview;

import U7.p;
import android.appwidget.AppWidgetHostView;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.RemoteViews;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.appwidget.GlanceRemoteViews;
import androidx.glance.appwidget.q0;
import g0.j;
import g0.k;
import g0.q;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.L;
import kotlin.text.T;
import kotlinx.coroutines.V;

public final class GlanceAppWidgetViewAdapter extends AppWidgetHostView {
    public static final int $stable;

    public GlanceAppWidgetViewAdapter(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super(context0);
        this.a(attributeSet0);
    }

    public GlanceAppWidgetViewAdapter(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super(context0);
        this.a(attributeSet0);
    }

    public final void a(AttributeSet attributeSet0) {
        Float float1;
        String s = attributeSet0.getAttributeValue("http://schemas.android.com/tools", "composableName");
        if(s == null) {
            return;
        }
        Float float0 = null;
        String s1 = T.substringBeforeLast$default(s, '.', null, 2, null);
        String s2 = T.substringAfterLast$default(s, '.', null, 2, null);
        String s3 = attributeSet0.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_width");
        if(s3 == null) {
            float1 = null;
        }
        else {
            String s4 = T.removeSuffix(s3, "dp");
            float1 = s4 == null ? null : L.toFloatOrNull(s4);
        }
        String s5 = attributeSet0.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if(s5 != null) {
            String s6 = T.removeSuffix(s5, "dp");
            if(s6 != null) {
                float0 = L.toFloatOrNull(s6);
            }
        }
        long v = q.Companion.getUnspecified-MYxV2XQ();
        if(float1 != null && float0 != null) {
            v = k.DpSize-YgX7TsA(j.constructor-impl(((float)float1)), j.constructor-impl(((float)float0)));
        }
        this.init-Iw8sGQE$glance_appwidget_preview_release(s1, s2, v);
    }

    public final void init-Iw8sGQE$glance_appwidget_preview_release(String s, String s1, long v) {
        A.checkNotNullParameter(s, "className");
        A.checkNotNullParameter(s1, "methodName");
        this.addView(((RemoteViews)kotlinx.coroutines.j.runBlocking$default(null, new p(v, b.composableLambdaInstance(0x41E7FC1A, true, new p(s1) {
            final String $className;
            final String $methodName;

            {
                this.$className = s;
                this.$methodName = s1;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return kotlin.L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 3) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                a.INSTANCE.invokeComposable(this.$className, this.$methodName, o0, new Object[0]);
            }
        }), null) {
            final p $content;
            final long $size;
            int label;

            {
                GlanceAppWidgetViewAdapter.this = glanceAppWidgetViewAdapter0;
                this.$size = v;
                this.$content = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.glance.appwidget.preview.GlanceAppWidgetViewAdapter.init.remoteViews.1(GlanceAppWidgetViewAdapter.this, this.$size, this.$content, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.appwidget.preview.GlanceAppWidgetViewAdapter.init.remoteViews.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        GlanceRemoteViews glanceRemoteViews0 = new GlanceRemoteViews();
                        Context context0 = GlanceAppWidgetViewAdapter.this.getContext();
                        A.checkNotNullExpressionValue(context0, "context");
                        this.label = 1;
                        object0 = GlanceRemoteViews.compose-YuIfr8w$default(glanceRemoteViews0, context0, this.$size, null, null, this.$content, this, 12, null);
                        return object0 == object1 ? object1 : ((q0)object0).getRemoteViews();
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return ((q0)object0).getRemoteViews();
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null)).apply(this.getContext(), this));
    }
}

