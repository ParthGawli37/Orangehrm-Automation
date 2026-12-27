package tests;

import base.BaseTest;
import executor.ScenarioExecutor;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.FailureManager;
import utils.TestCaseReader;

import java.util.Map;

/** Runs the scenarios selected from the workbook, each one in its own browser. */
public class ExcelDrivenRunner extends BaseTest {

	@DataProvider
	public Object[][] scenarios() {

		Map<String, String> selected = TestCaseReader.getExecutableScenarios();

		Assert.assertFalse(selected.isEmpty(),
				"No scenario in the workbook matches execution.scenario and execution.priority");

		logger.info("Running {} of {} workbook scenarios", selected.size(), TestCaseReader.getTotalScenarioCount());

		return selected.entrySet().stream()
				.map(scenario -> new Object[] { scenario.getKey(), scenario.getValue() })
				.toArray(Object[][]::new);
	}

	@Test(dataProvider = "scenarios")
	public void executeScenario(String scenarioId, String description) {

		if (FailureManager.shouldStopExecution()) {
			throw new SkipException("Failure threshold reached: " + FailureManager.getFailureCount());
		}

		Assert.assertTrue(ScenarioExecutor.execute(scenarioId), scenarioId + " did not show the expected result");
	}
}
