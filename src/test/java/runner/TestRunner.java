package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.automatizacion.steps",
        plugin = {"pretty", "html:resultados/cucumber-reports.html",
                "json:resultados/cucumber-report.json"},
        tags = "@EjecucionCompleta"
)
public class TestRunner {
}
