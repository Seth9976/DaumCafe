package kotlinx.coroutines.flow;

import U7.a;
import U7.l;
import U7.p;
import U7.r;
import U7.s;
import U7.u;
import Z7.q;
import Z7.v;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.d;
import kotlin.f;
import kotlin.sequences.t;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.c;

public abstract class j {
    public static final String DEFAULT_CONCURRENCY_PROPERTY_NAME = "kotlinx.coroutines.flow.defaultConcurrency";

    public static final h asFlow(a a0) {
        return m.asFlow(a0);
    }

    public static final h asFlow(l l0) {
        return m.asFlow(l0);
    }

    public static final h asFlow(q q0) {
        return m.asFlow(q0);
    }

    public static final h asFlow(v v0) {
        return m.asFlow(v0);
    }

    public static final h asFlow(Iterable iterable0) {
        return m.asFlow(iterable0);
    }

    public static final h asFlow(Iterator iterator0) {
        return m.asFlow(iterator0);
    }

    public static final h asFlow(t t0) {
        return m.asFlow(t0);
    }

    @f
    public static final h asFlow(c c0) {
        return o.asFlow(c0);
    }

    public static final h asFlow(int[] arr_v) {
        return m.asFlow(arr_v);
    }

    public static final h asFlow(long[] arr_v) {
        return m.asFlow(arr_v);
    }

    public static final h asFlow(Object[] arr_object) {
        return m.asFlow(arr_object);
    }

    public static final U asSharedFlow(O o0) {
        return G.asSharedFlow(o0);
    }

    public static final e0 asStateFlow(P p0) {
        return G.asStateFlow(p0);
    }

    public static final h buffer(h h0, int v, BufferOverflow bufferOverflow0) {
        return kotlinx.coroutines.flow.q.buffer(h0, v, bufferOverflow0);
    }

    public static h buffer$default(h h0, int v, int v1, Object object0) {
        return kotlinx.coroutines.flow.q.buffer$default(h0, v, v1, object0);
    }

    @f
    public static final h cache(h h0) {
        return FlowKt__MigrationKt.cache(h0);
    }

    public static final h callbackFlow(p p0) {
        return m.callbackFlow(p0);
    }

    public static final h cancellable(h h0) {
        return kotlinx.coroutines.flow.q.cancellable(h0);
    }

    public static final h catch(h h0, U7.q q0) {
        return FlowKt__ErrorsKt.catch(h0, q0);
    }

    public static final Object catchImpl(h h0, i i0, d d0) {
        return FlowKt__ErrorsKt.catchImpl(h0, i0, d0);
    }

    public static final h channelFlow(p p0) {
        return m.channelFlow(p0);
    }

    @f
    public static final Object collect(h h0, p p0, d d0) {
        return FlowKt__CollectKt.collect(h0, p0, d0);
    }

    public static final Object collect(h h0, d d0) {
        return FlowKt__CollectKt.collect(h0, d0);
    }

    public static final Object collectIndexed(h h0, U7.q q0, d d0) {
        return FlowKt__CollectKt.collectIndexed(h0, q0, d0);
    }

    public static final Object collectLatest(h h0, p p0, d d0) {
        return FlowKt__CollectKt.collectLatest(h0, p0, d0);
    }

    public static final Object collectWhile(h h0, p p0, d d0) {
        return FlowKt__LimitKt.collectWhile(h0, p0, d0);
    }

    public static final h combine(Iterable iterable0, p p0) {
        return FlowKt__ZipKt.combine(iterable0, p0);
    }

    public static final h combine(h h0, h h1, U7.q q0) {
        return FlowKt__ZipKt.combine(h0, h1, q0);
    }

    public static final h combine(h h0, h h1, h h2, r r0) {
        return FlowKt__ZipKt.combine(h0, h1, h2, r0);
    }

    public static final h combine(h h0, h h1, h h2, h h3, s s0) {
        return FlowKt__ZipKt.combine(h0, h1, h2, h3, s0);
    }

    public static final h combine(h h0, h h1, h h2, h h3, h h4, U7.t t0) {
        return FlowKt__ZipKt.combine(h0, h1, h2, h3, h4, t0);
    }

    public static final h combine(h[] arr_h, p p0) {
        return FlowKt__ZipKt.combine(arr_h, p0);
    }

    @f
    public static final h combineLatest(h h0, h h1, U7.q q0) {
        return FlowKt__MigrationKt.combineLatest(h0, h1, q0);
    }

    @f
    public static final h combineLatest(h h0, h h1, h h2, r r0) {
        return FlowKt__MigrationKt.combineLatest(h0, h1, h2, r0);
    }

    @f
    public static final h combineLatest(h h0, h h1, h h2, h h3, s s0) {
        return FlowKt__MigrationKt.combineLatest(h0, h1, h2, h3, s0);
    }

    @f
    public static final h combineLatest(h h0, h h1, h h2, h h3, h h4, U7.t t0) {
        return FlowKt__MigrationKt.combineLatest(h0, h1, h2, h3, h4, t0);
    }

    public static final h combineTransform(Iterable iterable0, U7.q q0) {
        return FlowKt__ZipKt.combineTransform(iterable0, q0);
    }

    public static final h combineTransform(h h0, h h1, r r0) {
        return FlowKt__ZipKt.combineTransform(h0, h1, r0);
    }

    public static final h combineTransform(h h0, h h1, h h2, s s0) {
        return FlowKt__ZipKt.combineTransform(h0, h1, h2, s0);
    }

    public static final h combineTransform(h h0, h h1, h h2, h h3, U7.t t0) {
        return FlowKt__ZipKt.combineTransform(h0, h1, h2, h3, t0);
    }

    public static final h combineTransform(h h0, h h1, h h2, h h3, h h4, u u0) {
        return FlowKt__ZipKt.combineTransform(h0, h1, h2, h3, h4, u0);
    }

    public static final h combineTransform(h[] arr_h, U7.q q0) {
        return FlowKt__ZipKt.combineTransform(arr_h, q0);
    }

    @f
    public static final h compose(h h0, l l0) {
        return FlowKt__MigrationKt.compose(h0, l0);
    }

    @f
    public static final h concatMap(h h0, l l0) {
        return FlowKt__MigrationKt.concatMap(h0, l0);
    }

    @f
    public static final h concatWith(h h0, Object object0) {
        return FlowKt__MigrationKt.concatWith(h0, object0);
    }

    @f
    public static final h concatWith(h h0, h h1) {
        return FlowKt__MigrationKt.concatWith(h0, h1);
    }

    public static final h conflate(h h0) {
        return kotlinx.coroutines.flow.q.conflate(h0);
    }

    public static final h consumeAsFlow(A a0) {
        return o.consumeAsFlow(a0);
    }

    public static final Object count(h h0, p p0, d d0) {
        return FlowKt__CountKt.count(h0, p0, d0);
    }

    public static final Object count(h h0, d d0) {
        return FlowKt__CountKt.count(h0, d0);
    }

    public static final h debounce(h h0, long v) {
        return FlowKt__DelayKt.debounce(h0, v);
    }

    public static final h debounce(h h0, l l0) {
        return FlowKt__DelayKt.debounce(h0, l0);
    }

    public static final h debounce-HG0u8IE(h h0, long v) {
        return FlowKt__DelayKt.debounce-HG0u8IE(h0, v);
    }

    public static final h debounceDuration(h h0, l l0) {
        return FlowKt__DelayKt.debounceDuration(h0, l0);
    }

    @f
    public static final h delayEach(h h0, long v) {
        return FlowKt__MigrationKt.delayEach(h0, v);
    }

    @f
    public static final h delayFlow(h h0, long v) {
        return FlowKt__MigrationKt.delayFlow(h0, v);
    }

    public static final h distinctUntilChanged(h h0) {
        return kotlinx.coroutines.flow.s.distinctUntilChanged(h0);
    }

    public static final h distinctUntilChanged(h h0, p p0) {
        return kotlinx.coroutines.flow.s.distinctUntilChanged(h0, p0);
    }

    public static final h distinctUntilChangedBy(h h0, l l0) {
        return kotlinx.coroutines.flow.s.distinctUntilChangedBy(h0, l0);
    }

    public static final h drop(h h0, int v) {
        return FlowKt__LimitKt.drop(h0, v);
    }

    public static final h dropWhile(h h0, p p0) {
        return FlowKt__LimitKt.dropWhile(h0, p0);
    }

    public static final Object emitAll(i i0, A a0, d d0) {
        return o.emitAll(i0, a0, d0);
    }

    public static final Object emitAll(i i0, h h0, d d0) {
        return FlowKt__CollectKt.emitAll(i0, h0, d0);
    }

    public static final h emptyFlow() {
        return m.emptyFlow();
    }

    public static final void ensureActive(i i0) {
        FlowKt__EmittersKt.ensureActive(i0);
    }

    public static final h filter(h h0, p p0) {
        return M.filter(h0, p0);
    }

    public static final h filterIsInstance(h h0) {
        return M.filterIsInstance(h0);
    }

    public static final h filterIsInstance(h h0, kotlin.reflect.d d0) {
        return M.filterIsInstance(h0, d0);
    }

    public static final h filterNot(h h0, p p0) {
        return M.filterNot(h0, p0);
    }

    public static final h filterNotNull(h h0) {
        return M.filterNotNull(h0);
    }

    public static final Object first(h h0, p p0, d d0) {
        return FlowKt__ReduceKt.first(h0, p0, d0);
    }

    public static final Object first(h h0, d d0) {
        return FlowKt__ReduceKt.first(h0, d0);
    }

    public static final Object firstOrNull(h h0, p p0, d d0) {
        return FlowKt__ReduceKt.firstOrNull(h0, p0, d0);
    }

    public static final Object firstOrNull(h h0, d d0) {
        return FlowKt__ReduceKt.firstOrNull(h0, d0);
    }

    public static final A fixedPeriodTicker(V v0, long v1) {
        return FlowKt__DelayKt.fixedPeriodTicker(v0, v1);
    }

    @f
    public static final h flatMap(h h0, p p0) {
        return FlowKt__MigrationKt.flatMap(h0, p0);
    }

    public static final h flatMapConcat(h h0, p p0) {
        return FlowKt__MergeKt.flatMapConcat(h0, p0);
    }

    public static final h flatMapLatest(h h0, p p0) {
        return FlowKt__MergeKt.flatMapLatest(h0, p0);
    }

    public static final h flatMapMerge(h h0, int v, p p0) {
        return FlowKt__MergeKt.flatMapMerge(h0, v, p0);
    }

    public static h flatMapMerge$default(h h0, int v, p p0, int v1, Object object0) {
        return FlowKt__MergeKt.flatMapMerge$default(h0, v, p0, v1, object0);
    }

    @f
    public static final h flatten(h h0) {
        return FlowKt__MigrationKt.flatten(h0);
    }

    public static final h flattenConcat(h h0) {
        return FlowKt__MergeKt.flattenConcat(h0);
    }

    public static final h flattenMerge(h h0, int v) {
        return FlowKt__MergeKt.flattenMerge(h0, v);
    }

    public static h flattenMerge$default(h h0, int v, int v1, Object object0) {
        return FlowKt__MergeKt.flattenMerge$default(h0, v, v1, object0);
    }

    public static final h flow(p p0) {
        return m.flow(p0);
    }

    public static final h flowCombine(h h0, h h1, U7.q q0) {
        return FlowKt__ZipKt.flowCombine(h0, h1, q0);
    }

    public static final h flowCombineTransform(h h0, h h1, r r0) {
        return FlowKt__ZipKt.flowCombineTransform(h0, h1, r0);
    }

    public static final h flowOf(Object object0) {
        return m.flowOf(object0);
    }

    public static final h flowOf(Object[] arr_object) {
        return m.flowOf(arr_object);
    }

    public static final h flowOn(h h0, kotlin.coroutines.m m0) {
        return kotlinx.coroutines.flow.q.flowOn(h0, m0);
    }

    public static final Object fold(h h0, Object object0, U7.q q0, d d0) {
        return FlowKt__ReduceKt.fold(h0, object0, q0, d0);
    }

    @f
    public static final void forEach(h h0, p p0) {
        FlowKt__MigrationKt.forEach(h0, p0);
    }

    public static final int getDEFAULT_CONCURRENCY() {
        return FlowKt__MergeKt.getDEFAULT_CONCURRENCY();
    }

    public static void getDEFAULT_CONCURRENCY_PROPERTY_NAME$annotations() {
    }

    public static final Object last(h h0, d d0) {
        return FlowKt__ReduceKt.last(h0, d0);
    }

    public static final Object lastOrNull(h h0, d d0) {
        return FlowKt__ReduceKt.lastOrNull(h0, d0);
    }

    public static final N0 launchIn(h h0, V v0) {
        return FlowKt__CollectKt.launchIn(h0, v0);
    }

    public static final h map(h h0, p p0) {
        return M.map(h0, p0);
    }

    public static final h mapLatest(h h0, p p0) {
        return FlowKt__MergeKt.mapLatest(h0, p0);
    }

    public static final h mapNotNull(h h0, p p0) {
        return M.mapNotNull(h0, p0);
    }

    public static final h merge(Iterable iterable0) {
        return FlowKt__MergeKt.merge(iterable0);
    }

    @f
    public static final h merge(h h0) {
        return FlowKt__MigrationKt.merge(h0);
    }

    public static final h merge(h[] arr_h) {
        return FlowKt__MergeKt.merge(arr_h);
    }

    public static final Void noImpl() {
        return FlowKt__MigrationKt.noImpl();
    }

    @f
    public static final h observeOn(h h0, kotlin.coroutines.m m0) {
        return FlowKt__MigrationKt.observeOn(h0, m0);
    }

    public static final h onCompletion(h h0, U7.q q0) {
        return FlowKt__EmittersKt.onCompletion(h0, q0);
    }

    public static final h onEach(h h0, p p0) {
        return M.onEach(h0, p0);
    }

    public static final h onEmpty(h h0, p p0) {
        return FlowKt__EmittersKt.onEmpty(h0, p0);
    }

    @f
    public static final h onErrorResume(h h0, h h1) {
        return FlowKt__MigrationKt.onErrorResume(h0, h1);
    }

    @f
    public static final h onErrorResumeNext(h h0, h h1) {
        return FlowKt__MigrationKt.onErrorResumeNext(h0, h1);
    }

    @f
    public static final h onErrorReturn(h h0, Object object0) {
        return FlowKt__MigrationKt.onErrorReturn(h0, object0);
    }

    @f
    public static final h onErrorReturn(h h0, Object object0, l l0) {
        return FlowKt__MigrationKt.onErrorReturn(h0, object0, l0);
    }

    public static h onErrorReturn$default(h h0, Object object0, l l0, int v, Object object1) {
        return FlowKt__MigrationKt.onErrorReturn$default(h0, object0, l0, v, object1);
    }

    public static final h onStart(h h0, p p0) {
        return FlowKt__EmittersKt.onStart(h0, p0);
    }

    public static final U onSubscription(U u0, p p0) {
        return G.onSubscription(u0, p0);
    }

    public static final A produceIn(h h0, V v0) {
        return o.produceIn(h0, v0);
    }

    @f
    public static final h publish(h h0) {
        return FlowKt__MigrationKt.publish(h0);
    }

    @f
    public static final h publish(h h0, int v) {
        return FlowKt__MigrationKt.publish(h0, v);
    }

    @f
    public static final h publishOn(h h0, kotlin.coroutines.m m0) {
        return FlowKt__MigrationKt.publishOn(h0, m0);
    }

    public static final h receiveAsFlow(A a0) {
        return o.receiveAsFlow(a0);
    }

    public static final Object reduce(h h0, U7.q q0, d d0) {
        return FlowKt__ReduceKt.reduce(h0, q0, d0);
    }

    @f
    public static final h replay(h h0) {
        return FlowKt__MigrationKt.replay(h0);
    }

    @f
    public static final h replay(h h0, int v) {
        return FlowKt__MigrationKt.replay(h0, v);
    }

    public static final h retry(h h0, long v, p p0) {
        return FlowKt__ErrorsKt.retry(h0, v, p0);
    }

    public static h retry$default(h h0, long v, p p0, int v1, Object object0) {
        return FlowKt__ErrorsKt.retry$default(h0, v, p0, v1, object0);
    }

    public static final h retryWhen(h h0, r r0) {
        return FlowKt__ErrorsKt.retryWhen(h0, r0);
    }

    public static final h runningFold(h h0, Object object0, U7.q q0) {
        return M.runningFold(h0, object0, q0);
    }

    public static final h runningReduce(h h0, U7.q q0) {
        return M.runningReduce(h0, q0);
    }

    public static final h sample(h h0, long v) {
        return FlowKt__DelayKt.sample(h0, v);
    }

    public static final h sample-HG0u8IE(h h0, long v) {
        return FlowKt__DelayKt.sample-HG0u8IE(h0, v);
    }

    public static final h scan(h h0, Object object0, U7.q q0) {
        return M.scan(h0, object0, q0);
    }

    @f
    public static final h scanFold(h h0, Object object0, U7.q q0) {
        return FlowKt__MigrationKt.scanFold(h0, object0, q0);
    }

    @f
    public static final h scanReduce(h h0, U7.q q0) {
        return FlowKt__MigrationKt.scanReduce(h0, q0);
    }

    public static final U shareIn(h h0, V v0, c0 c00, int v1) {
        return G.shareIn(h0, v0, c00, v1);
    }

    public static U shareIn$default(h h0, V v0, c0 c00, int v1, int v2, Object object0) {
        return G.shareIn$default(h0, v0, c00, v1, v2, object0);
    }

    public static final Object single(h h0, d d0) {
        return FlowKt__ReduceKt.single(h0, d0);
    }

    public static final Object singleOrNull(h h0, d d0) {
        return FlowKt__ReduceKt.singleOrNull(h0, d0);
    }

    @f
    public static final h skip(h h0, int v) {
        return FlowKt__MigrationKt.skip(h0, v);
    }

    @f
    public static final h startWith(h h0, Object object0) {
        return FlowKt__MigrationKt.startWith(h0, object0);
    }

    @f
    public static final h startWith(h h0, h h1) {
        return FlowKt__MigrationKt.startWith(h0, h1);
    }

    public static final Object stateIn(h h0, V v0, d d0) {
        return G.stateIn(h0, v0, d0);
    }

    public static final e0 stateIn(h h0, V v0, c0 c00, Object object0) {
        return G.stateIn(h0, v0, c00, object0);
    }

    @f
    public static final void subscribe(h h0) {
        FlowKt__MigrationKt.subscribe(h0);
    }

    @f
    public static final void subscribe(h h0, p p0) {
        FlowKt__MigrationKt.subscribe(h0, p0);
    }

    @f
    public static final void subscribe(h h0, p p0, p p1) {
        FlowKt__MigrationKt.subscribe(h0, p0, p1);
    }

    @f
    public static final h subscribeOn(h h0, kotlin.coroutines.m m0) {
        return FlowKt__MigrationKt.subscribeOn(h0, m0);
    }

    @f
    public static final h switchMap(h h0, p p0) {
        return FlowKt__MigrationKt.switchMap(h0, p0);
    }

    public static final h take(h h0, int v) {
        return FlowKt__LimitKt.take(h0, v);
    }

    public static final h takeWhile(h h0, p p0) {
        return FlowKt__LimitKt.takeWhile(h0, p0);
    }

    public static final h timeout-HG0u8IE(h h0, long v) {
        return FlowKt__DelayKt.timeout-HG0u8IE(h0, v);
    }

    public static final Object toCollection(h h0, Collection collection0, d d0) {
        return FlowKt__CollectionKt.toCollection(h0, collection0, d0);
    }

    public static final Object toList(h h0, List list0, d d0) {
        return FlowKt__CollectionKt.toList(h0, list0, d0);
    }

    public static Object toList$default(h h0, List list0, d d0, int v, Object object0) {
        return FlowKt__CollectionKt.toList$default(h0, list0, d0, v, object0);
    }

    public static final Object toSet(h h0, Set set0, d d0) {
        return FlowKt__CollectionKt.toSet(h0, set0, d0);
    }

    public static Object toSet$default(h h0, Set set0, d d0, int v, Object object0) {
        return FlowKt__CollectionKt.toSet$default(h0, set0, d0, v, object0);
    }

    public static final h transform(h h0, U7.q q0) {
        return FlowKt__EmittersKt.transform(h0, q0);
    }

    public static final h transformLatest(h h0, U7.q q0) {
        return FlowKt__MergeKt.transformLatest(h0, q0);
    }

    public static final h transformWhile(h h0, U7.q q0) {
        return FlowKt__LimitKt.transformWhile(h0, q0);
    }

    public static final h unsafeTransform(h h0, U7.q q0) {
        return FlowKt__EmittersKt.unsafeTransform(h0, q0);
    }

    public static final h withIndex(h h0) {
        return M.withIndex(h0);
    }

    public static final h zip(h h0, h h1, U7.q q0) {
        return FlowKt__ZipKt.zip(h0, h1, q0);
    }
}

