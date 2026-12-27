package utils;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class TestCaseReader {

    private static final String FILE_PATH =
            System.getProperty("user.dir")
                    + "/src/test/resources/testdata/"
                    + ConfigReader.getProperty("testdata.file");

    private static final String SCENARIO_SHEET =
            "Test Scenarios";

    private TestCaseReader() {
    }

    /** The scenarios to run, as ID and description, in workbook order. */
    public static Map<String, String> getExecutableScenarios() {

        String configuredScenario =
                ConfigReader.getProperty(
                        "execution.scenario"
                );

        boolean runAll =
                "all".equalsIgnoreCase(
                        configuredScenario.trim()
                );

        Set<String> requestedIds =
                Set.of(
                        configuredScenario.trim()
                                .toUpperCase()
                                .split("\\s*,\\s*")
                );

        Map<String, String> executableScenarios =
                new LinkedHashMap<>();

        ExcelUtil excel =
                new ExcelUtil(
                        FILE_PATH,
                        SCENARIO_SHEET
                );

        for (int row = 1; row <= excel.getRowCount(); row++) {

            String scenarioId =
                    excel.getCellData(row, 0);

            boolean selected =
                    runAll
                            ? PriorityUtil.shouldExecute(
                                    excel.getCellData(row, 3),
                                    ConfigReader.getExecutionPriority()
                            )
                            : requestedIds.contains(
                                    scenarioId.toUpperCase()
                            );

            if (selected) {

                executableScenarios.put(
                        scenarioId,
                        excel.getCellData(row, 2)
                );
            }
        }

        excel.closeWorkbook();

        return executableScenarios;
    }

    public static int getTotalScenarioCount() {

        ExcelUtil excel =
                new ExcelUtil(
                        FILE_PATH,
                        SCENARIO_SHEET
                );

        int totalScenarios =
                excel.getRowCount();

        excel.closeWorkbook();

        return totalScenarios;
    }
}