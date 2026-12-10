
package utils;

import java.io.File;
import java.util.concurrent.TimeUnit;

public class LighthouseUtil {

    private static final String REPORT_FOLDER =
            "reports/lighthouse";

    public static void runAudit(String url, String pageName)
            throws Exception {

        File folder = new File(REPORT_FOLDER);
        folder.mkdirs();

        // Run Desktop audit
        executeLighthouse(
                url,
                pageName,
                "desktop",
                "--preset=desktop"
        );

        // Run Mobile audit
        executeLighthouse(
                url,
                pageName,
                "mobile",
                "--form-factor=mobile"
        );

        System.out.println(
                "Desktop and Mobile Lighthouse audits completed for "
                + pageName
        );
    }

    private static void executeLighthouse(
            String url,
            String pageName,
            String device,
            String deviceOption) throws Exception {

        String reportName = pageName + "_" + device;

        String htmlPath = new File(
                REPORT_FOLDER,
                reportName + ".html"
        ).getAbsolutePath();

        String jsonPath = new File(
                REPORT_FOLDER,
                reportName + ".json"
        ).getAbsolutePath();

        String logPath = new File(
                REPORT_FOLDER,
                reportName + ".log"
        ).getAbsolutePath();

        ProcessBuilder builder = new ProcessBuilder(
                "cmd.exe",
                "/c",
                "lighthouse",
                url,
                deviceOption,
                "--chrome-flags=--headless",
                "--output=html",
                "--output=json",
                "--output-path=" + new File(
                        REPORT_FOLDER,
                        reportName
                ).getAbsolutePath(),
                "--quiet"
        );

        builder.redirectErrorStream(true);
        builder.redirectOutput(new File(logPath));

        Process process = builder.start();

        boolean completed = process.waitFor(
                10, TimeUnit.MINUTES
        );

        if (!completed) {
            process.destroyForcibly();
            throw new RuntimeException(
                    device + " Lighthouse audit timed out"
            );
        }

        if (process.exitValue() != 0) {
            throw new RuntimeException(
                    device + " Lighthouse audit failed. Check "
                    + logPath
            );
        }

        if (!new File(htmlPath).exists()
                || !new File(jsonPath).exists()) {

            throw new RuntimeException(
                    device + " Lighthouse report missing"
            );
        }

        System.out.println(
                device + " report generated: " + htmlPath
        );
    }
}
