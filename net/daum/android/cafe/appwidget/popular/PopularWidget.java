package net.daum.android.cafe.appwidget.popular;

import Id.f;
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
import androidx.glance.appwidget.y0;
import androidx.glance.c;
import androidx.glance.layout.BoxKt;
import androidx.glance.layout.v;
import androidx.glance.state.PreferencesGlanceStateDefinition;
import androidx.glance.y;
import g0.k;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.search.SearchActivity;

public final class PopularWidget extends GlanceAppWidget {
    public static final int $stable;
    public static final d Companion;
    public final PreferencesGlanceStateDefinition e;
    public final y0 f;
    public static final long g;

    static {
        PopularWidget.Companion = new d(null);
        PopularWidget.$stable = GlanceAppWidget.$stable | y0.$stable | PreferencesGlanceStateDefinition.$stable;
        PopularWidget.g = k.DpSize-YgX7TsA(200.0f, 250.0f);
    }

    public PopularWidget() {
        super(V0.appwidget_error_layout);
        this.e = PreferencesGlanceStateDefinition.INSTANCE;
        this.f = y0.INSTANCE;
    }

    public final void b(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(893700079);
        if((v & 1) != 0 || !((s)o1).getSkipping()) {
            BoxKt.Box(c.background(v.fillMaxSize(y.Companion), f1.c.ColorProvider(Q0.bg_1_white)), null, b.INSTANCE.getLambda$1927819597$app_prodRelease(), o1, 0x180, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 7));
        }
    }

    @Override  // androidx.glance.appwidget.GlanceAppWidget
    public B0 getSizeMode() {
        return this.getSizeMode();
    }

    public y0 getSizeMode() {
        return this.f;
    }

    public PreferencesGlanceStateDefinition getStateDefinition() {
        return this.e;
    }

    @Override  // androidx.glance.appwidget.GlanceAppWidget
    public androidx.glance.state.b getStateDefinition() {
        return this.getStateDefinition();
    }

    @Override  // androidx.glance.appwidget.GlanceAppWidget
    public void onCompositionError(Context context0, androidx.glance.v v0, int v1, Throwable throwable0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(v0, "glanceId");
        A.checkNotNullParameter(throwable0, "throwable");
        super.onCompositionError(context0, v0, v1, throwable0);
        RemoteViews remoteViews0 = new RemoteViews(context0.getPackageName(), V0.appwidget_error_layout);
        int v2 = T0.error_view;
        Intent intent0 = new Intent(context0, SearchActivity.class);
        intent0.setAction("widgetError");
        remoteViews0.setOnClickPendingIntent(v2, PendingIntent.getBroadcast(context0, 0, intent0, 0x4000000));
        AppWidgetManager.getInstance(context0).updateAppWidget(v1, remoteViews0);
    }

    @Override  // androidx.glance.appwidget.GlanceAppWidget
    public Object provideGlance(Context context0, androidx.glance.v v0, kotlin.coroutines.d d0) {
        net.daum.android.cafe.appwidget.popular.PopularWidget.provideGlance.1 popularWidget$provideGlance$10;
        if(d0 instanceof net.daum.android.cafe.appwidget.popular.PopularWidget.provideGlance.1) {
            popularWidget$provideGlance$10 = (net.daum.android.cafe.appwidget.popular.PopularWidget.provideGlance.1)d0;
            int v1 = popularWidget$provideGlance$10.label;
            if((v1 & 0x80000000) == 0) {
                popularWidget$provideGlance$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        PopularWidget.this = popularWidget0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PopularWidget.this.provideGlance(null, null, this);
                    }
                };
            }
            else {
                popularWidget$provideGlance$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            popularWidget$provideGlance$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    PopularWidget.this = popularWidget0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PopularWidget.this.provideGlance(null, null, this);
                }
            };
        }
        Object object0 = popularWidget$provideGlance$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(popularWidget$provideGlance$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.composableLambdaInstance(0x6CF4D530, true, new f(7, context0, this));
                popularWidget$provideGlance$10.L$0 = null;
                popularWidget$provideGlance$10.L$1 = null;
                popularWidget$provideGlance$10.label = 1;
                if(GlanceAppWidgetKt.provideContent(this, a0, popularWidget$provideGlance$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                androidx.glance.v v2 = (androidx.glance.v)popularWidget$provideGlance$10.L$1;
                Context context1 = (Context)popularWidget$provideGlance$10.L$0;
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

