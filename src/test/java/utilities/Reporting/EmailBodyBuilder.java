package utilities.Reporting;

import java.util.Map;

public class EmailBodyBuilder
{
    public static String buildHtmlReport(ReportData data, String projectName) {

        StringBuilder html = new StringBuilder();


        String tableStyle = "border:1px solid #dddddd;border-collapse:collapse;";
        String thStyle = "border:1px solid #dddddd;padding:8px;background:#f2f2f2;";
        String tdStyle = "border:1px solid #dddddd;padding:8px;";
        String passStyle = "color:green;font-weight:bold;";
        String failStyle = "color:red;font-weight:bold;";

        int total   = Math.max(data.getTotalCases(), 0);
        int passed  = Math.max(data.getPassed(), 0);
        int failed  = Math.max(data.getFailed(), 0);
        int skipped = Math.max(data.getSkipped(), 0);


        html.append("<html><body style='font-family:Arial;'>");

        html.append("<p>Hi Team,</p>");

        html.append("<p>Please find attached the latest <b>Automation Report</b> for ")
                .append("<b>").append(projectName).append("</b>.</p>");

        html.append("<p>Please review the complete test report attached to the mail.</p>");


        html.append("<h3 style='text-align:left;'>Test Summary</h3>");

        html.append("<table style='").append(tableStyle).append("width:50%;'>");

        html.append("<tr>");
        html.append("<th style='").append(thStyle).append("'>Total</th>");
        html.append("<th style='").append(thStyle).append("'>Passed</th>");
        html.append("<th style='").append(thStyle).append("'>Failed</th>");
        html.append("<th style='").append(thStyle).append("'>Skipped</th>");
        html.append("</tr>");

        html.append("<tr>");
        html.append("<td style='").append(tdStyle).append("'>").append(total).append("</td>");
        html.append("<td style='").append(tdStyle).append(passStyle).append("'>").append(passed).append("</td>");
        html.append("<td style='").append(tdStyle).append(failStyle).append("'>").append(failed).append("</td>");
        html.append("<td style='").append(tdStyle).append("'>").append(skipped).append("</td>");
        html.append("</tr>");

        html.append("</table><br>");


        html.append("<table style='").append(tableStyle).append("width:80%;'>");

        html.append("<tr>");
        html.append("<th style='").append(thStyle).append("'>Testcase Name</th>");
        html.append("<th style='").append(thStyle).append("'>Total</th>");
        html.append("<th style='").append(thStyle).append("'>Passed</th>");
        html.append("<th style='").append(thStyle).append("'>Failed</th>");
        html.append("<th style='").append(thStyle).append("'>Skipped</th>");
        html.append("</tr>");

        for (Map.Entry<String, int[]> entry : data.getFeatureBreakdown().entrySet()) {

            int[] stats = entry.getValue();

            int t = stats.length > 0 ? stats[0] : 0;
            int p = stats.length > 1 ? stats[1] : 0;
            int f = stats.length > 2 ? stats[2] : 0;
            int s = stats.length > 3 ? stats[3] : 0;

            html.append("<tr>");
            html.append("<td style='").append(tdStyle).append("'>")
                    .append(entry.getKey()).append("</td>");
            html.append("<td style='").append(tdStyle).append("'>").append(t).append("</td>");
            html.append("<td style='").append(tdStyle).append(passStyle).append("'>").append(p).append("</td>");
            html.append("<td style='").append(tdStyle)
                    .append(f > 0 ? failStyle : "")
                    .append("'>").append(f).append("</td>");
            html.append("<td style='").append(tdStyle).append("'>").append(s).append("</td>");
            html.append("</tr>");
        }

        html.append("</table>");


        if (failed > 0 && data.getFailedTestNames() != null) {
            html.append("<h4>Failed Tests:</h4><ul>");
            for (String test : data.getFailedTestNames()) {
                html.append("<li>").append(test).append("</li>");
            }
            html.append("</ul>");
        }

        html.append("<br><p>Thanks and Regards,<br><b>QA Team</b></p>");
        html.append("</body></html>");

        return html.toString();
    }
}
