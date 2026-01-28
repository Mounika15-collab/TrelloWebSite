package utilities.Reporting;

import java.util.List;
import java.util.Map;

public class ReportData
{
    private int totalCases;
    private int passed;
    private int failed;
    private int skipped;


    private Map<String, int[]> featureBreakdown;

    private List<String> failedTestNames;

    public ReportData(int totalCases,
                      int passed,
                      int failed,
                      int skipped,
                      Map<String, int[]> featureBreakdown,
                      List<String> failedTestNames) {

        this.totalCases = totalCases;
        this.passed = passed;
        this.failed = failed;
        this.skipped = skipped;
        this.featureBreakdown = featureBreakdown;
        this.failedTestNames = failedTestNames;
    }

    public int getTotalCases() {
        return totalCases;
    }

    public int getPassed() {
        return passed;
    }

    public int getFailed() {
        return failed;
    }

    public int getSkipped() {
        return skipped;
    }

    public Map<String, int[]> getFeatureBreakdown() {
        return featureBreakdown;
    }

    public List<String> getFailedTestNames() {
        return failedTestNames;
    }
}
