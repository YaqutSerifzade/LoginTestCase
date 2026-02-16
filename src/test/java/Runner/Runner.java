package Runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import java.io.File;
import java.util.ArrayList;
import java.util.List;


@RunWith(Cucumber.class)
@CucumberOptions(

     features = "src/test/resources/feature",
        glue = {"StepDefinitions","DriverConfig"},
        monochrome = true,
        tags = "",
        dryRun = false,
        plugin = {
             "pretty" , "html: target/cucumber-report/cucumber.json "
        }

)

public class Runner {



    }
