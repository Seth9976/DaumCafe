package net.daum.android.cafe.appwidget.trend;

import O7.i;
import a1.b;
import a1.d;
import a1.e;
import a1.f;
import a1.g;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.appwidget.B0;
import androidx.glance.appwidget.GlanceAppWidget;
import androidx.glance.appwidget.GlanceAppWidgetKt;
import androidx.glance.appwidget.action.l;
import androidx.glance.appwidget.y0;
import androidx.glance.c;
import androidx.glance.layout.BoxKt;
import androidx.glance.layout.v;
import androidx.glance.m;
import androidx.glance.y;
import g0.q;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.appwidget.popular.WidgetSchemeTabAction;
import net.daum.android.cafe.util.setting.DataStoreManager;

public final class TrendWidget extends GlanceAppWidget {
    public static final int $stable;
    public final y0 e;

    static {
        TrendWidget.$stable = GlanceAppWidget.$stable | y0.$stable;
    }

    public TrendWidget() {
        super(V0.appwidget_error_layout);
        this.e = y0.INSTANCE;
    }

    public final void b(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xFE4E4EF3);
        if((v & 1) != 0 || !((s)o1).getSkipping()) {
            long v1 = ((q)((s)o1).consume(m.getLocalSize())).unbox-impl();
            y y0 = c.background-PLcKuY0$default(v.fillMaxHeight(v.fillMaxWidth(y.Companion)), k.getWidgetBackground(((int)q.getWidth-D9Ej5fM(v1)), ((int)q.getHeight-D9Ej5fM(v1)), ((s)o1), 0), 0, null, 6, null);
            f f0 = g.actionParametersOf(new e[]{new d("daumcafe").to("daumcafe://searchtop?type=trend")});
            BoxKt.Box(b.clickable(y0, l.actionRunCallback(WidgetSchemeTabAction.class, f0)), androidx.glance.layout.f.Companion.getCenter(), net.daum.android.cafe.appwidget.trend.b.INSTANCE.getLambda$1872467665$app_prodRelease(), ((s)o1), androidx.glance.layout.f.$stable << 3 | 0x180, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 9));
        }
    }

    @Override  // androidx.glance.appwidget.GlanceAppWidget
    public B0 getSizeMode() {
        return this.getSizeMode();
    }

    public y0 getSizeMode() {
        return this.e;
    }

    @Override  // androidx.glance.appwidget.GlanceAppWidget
    public void onCompositionError(Context context0, androidx.glance.v v0, int v1, Throwable throwable0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(v0, "glanceId");
        A.checkNotNullParameter(throwable0, "throwable");
        RemoteViews remoteViews0 = new RemoteViews(context0.getPackageName(), V0.appwidget_error_layout);
        int v2 = T0.error_view;
        Intent intent0 = new Intent(context0, SearchActivity.class);
        intent0.setAction("widgetError");
        remoteViews0.setOnClickPendingIntent(v2, PendingIntent.getBroadcast(context0, 0, intent0, 0x4000000));
        AppWidgetManager.getInstance(context0).updateAppWidget(v1, remoteViews0);
    }

    @Override  // androidx.glance.appwidget.GlanceAppWidget
    public Object provideGlance(Context context0, androidx.glance.v v0, kotlin.coroutines.d d0) {
        net.daum.android.cafe.appwidget.trend.TrendWidget.provideGlance.1 trendWidget$provideGlance$10;
        if(d0 instanceof net.daum.android.cafe.appwidget.trend.TrendWidget.provideGlance.1) {
            trendWidget$provideGlance$10 = (net.daum.android.cafe.appwidget.trend.TrendWidget.provideGlance.1)d0;
            int v1 = trendWidget$provideGlance$10.label;
            if((v1 & 0x80000000) == 0) {
                trendWidget$provideGlance$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        TrendWidget.this = trendWidget0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TrendWidget.this.provideGlance(null, null, this);
                    }
                };
            }
            else {
                trendWidget$provideGlance$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            trendWidget$provideGlance$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    TrendWidget.this = trendWidget0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TrendWidget.this.provideGlance(null, null, this);
                }
            };
        }
        Object object0 = trendWidget$provideGlance$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(trendWidget$provideGlance$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                trendWidget$provideGlance$10.L$0 = null;
                trendWidget$provideGlance$10.L$1 = null;
                trendWidget$provideGlance$10.label = 1;
                object0 = DataStoreManager.INSTANCE.getString("WIDGET_TREND", "", trendWidget$provideGlance$10);
                if(object0 == object1) {
                    return object1;
                }
                goto label_23;
            }
            case 1: {
                v0 = (androidx.glance.v)trendWidget$provideGlance$10.L$1;
                context0 = (Context)trendWidget$provideGlance$10.L$0;
                r.throwOnFailure(object0);
            label_23:
                androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.composableLambdaInstance(0x95DA0F4, true, new Id.f(8, ((String)object0), this));
                trendWidget$provideGlance$10.L$0 = null;
                trendWidget$provideGlance$10.L$1 = null;
                trendWidget$provideGlance$10.L$2 = i.nullOutSpilledVariable(((String)object0));
                trendWidget$provideGlance$10.label = 2;
                if(GlanceAppWidgetKt.provideContent(this, a0, trendWidget$provideGlance$10) == object1) {
                    return object1;
                }
                break;
            }
            case 2: {
                String s = (String)trendWidget$provideGlance$10.L$2;
                androidx.glance.v v2 = (androidx.glance.v)trendWidget$provideGlance$10.L$1;
                Context context1 = (Context)trendWidget$provideGlance$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new KotlinNothingValueException();
    }
}

