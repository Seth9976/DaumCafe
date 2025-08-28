package j0;

import B.e;
import java.util.ArrayList;

public final class h {
    public long additionalMeasures;
    public long bfs;
    public long constraints;
    public long determineGroups;
    public long errors;
    public long extravariables;
    public long fullySolved;
    public long graphOptimizer;
    public long graphSolved;
    public long grouping;
    public long infeasibleDetermineGroups;
    public long iterations;
    public long lastTableSize;
    public long layouts;
    public long linearSolved;
    public long mChildCount;
    public long mEquations;
    public long mMeasureCalls;
    public long mMeasureDuration;
    public int mNumberOfLayouts;
    public int mNumberOfMeasures;
    public long mSimpleEquations;
    public long mSolverPasses;
    public long mVariables;
    public long maxRows;
    public long maxTableSize;
    public long maxVariables;
    public long measuredMatchWidgets;
    public long measuredWidgets;
    public long measures;
    public long measuresLayoutDuration;
    public long measuresWidgetsDuration;
    public long measuresWrap;
    public long measuresWrapInfeasible;
    public long minimize;
    public long minimizeGoal;
    public long nonresolvedWidgets;
    public long optimize;
    public long pivots;
    public ArrayList problematicLayouts;
    public long resolutions;
    public long resolvedWidgets;
    public long simpleconstraints;
    public long slackvariables;
    public long tableSizeIncrease;
    public long variables;
    public long widgets;

    public h() {
        super();
        this.problematicLayouts = new ArrayList();
    }

    public void copy(h h0) {
        this.mVariables = h0.mVariables;
        this.mEquations = h0.mEquations;
        this.mSimpleEquations = h0.mSimpleEquations;
        this.mNumberOfMeasures = h0.mNumberOfMeasures;
        this.mNumberOfLayouts = h0.mNumberOfLayouts;
        this.mMeasureDuration = h0.mMeasureDuration;
        this.mChildCount = h0.mChildCount;
        this.mMeasureCalls = h0.mMeasureCalls;
        this.measuresWidgetsDuration = h0.measuresWidgetsDuration;
        this.mSolverPasses = h0.mSolverPasses;
        this.measuresLayoutDuration = h0.measuresLayoutDuration;
        this.measures = h0.measures;
        this.widgets = h0.widgets;
        this.additionalMeasures = h0.additionalMeasures;
        this.resolutions = h0.resolutions;
        this.tableSizeIncrease = h0.tableSizeIncrease;
        this.maxTableSize = h0.maxTableSize;
        this.lastTableSize = h0.lastTableSize;
        this.maxVariables = h0.maxVariables;
        this.maxRows = h0.maxRows;
        this.minimize = h0.minimize;
        this.minimizeGoal = h0.minimizeGoal;
        this.constraints = h0.constraints;
        this.simpleconstraints = h0.simpleconstraints;
        this.optimize = h0.optimize;
        this.iterations = h0.iterations;
        this.pivots = h0.pivots;
        this.bfs = h0.bfs;
        this.variables = h0.variables;
        this.errors = h0.errors;
        this.slackvariables = h0.slackvariables;
        this.extravariables = h0.extravariables;
        this.fullySolved = h0.fullySolved;
        this.graphOptimizer = h0.graphOptimizer;
        this.graphSolved = h0.graphSolved;
        this.resolvedWidgets = h0.resolvedWidgets;
        this.nonresolvedWidgets = h0.nonresolvedWidgets;
    }

    public void reset() {
        this.measures = 0L;
        this.widgets = 0L;
        this.additionalMeasures = 0L;
        this.resolutions = 0L;
        this.tableSizeIncrease = 0L;
        this.maxTableSize = 0L;
        this.lastTableSize = 0L;
        this.maxVariables = 0L;
        this.maxRows = 0L;
        this.minimize = 0L;
        this.minimizeGoal = 0L;
        this.constraints = 0L;
        this.simpleconstraints = 0L;
        this.optimize = 0L;
        this.iterations = 0L;
        this.pivots = 0L;
        this.bfs = 0L;
        this.variables = 0L;
        this.errors = 0L;
        this.slackvariables = 0L;
        this.extravariables = 0L;
        this.fullySolved = 0L;
        this.graphOptimizer = 0L;
        this.graphSolved = 0L;
        this.resolvedWidgets = 0L;
        this.nonresolvedWidgets = 0L;
        this.linearSolved = 0L;
        this.problematicLayouts.clear();
        this.mNumberOfMeasures = 0;
        this.mNumberOfLayouts = 0;
        this.measuresWidgetsDuration = 0L;
        this.measuresLayoutDuration = 0L;
        this.mChildCount = 0L;
        this.mMeasureDuration = 0L;
        this.mMeasureCalls = 0L;
        this.mSolverPasses = 0L;
        this.mVariables = 0L;
        this.mEquations = 0L;
        this.mSimpleEquations = 0L;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("\n*** Metrics ***\nmeasures: ");
        stringBuilder0.append(this.measures);
        stringBuilder0.append("\nmeasuresWrap: ");
        stringBuilder0.append(this.measuresWrap);
        stringBuilder0.append("\nmeasuresWrapInfeasible: ");
        stringBuilder0.append(this.measuresWrapInfeasible);
        stringBuilder0.append("\ndetermineGroups: ");
        stringBuilder0.append(this.determineGroups);
        stringBuilder0.append("\ninfeasibleDetermineGroups: ");
        stringBuilder0.append(this.infeasibleDetermineGroups);
        stringBuilder0.append("\ngraphOptimizer: ");
        stringBuilder0.append(this.graphOptimizer);
        stringBuilder0.append("\nwidgets: ");
        stringBuilder0.append(this.widgets);
        stringBuilder0.append("\ngraphSolved: ");
        stringBuilder0.append(this.graphSolved);
        stringBuilder0.append("\nlinearSolved: ");
        return e.n(this.linearSolved, "\n", stringBuilder0);
    }
}

