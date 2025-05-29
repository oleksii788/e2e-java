package test;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/test/features/",
        glue = {"test.stepDefinition"},
        tags = "@regression and not @bug and not @skip",
        plugin = {
                "pretty",
                "html:target/cucumber-run-html-reports",
                "junit:target/cucumber-reports/Cucumber.xml",
                "pretty:target/cucumber-pretty.txt",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        })

public class TestRunner {
}

