package FTH.Utils;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;

import org.testng.annotations.DataProvider;
public class TestDataProvider {

    @DataProvider(name="loginData", parallel=true)
    public static Object[][] getLoginData() throws URISyntaxException
    {
        // Define the Excel file location inside test resources.
        String resourcePath = "testdata/LoginTestData.xlsx";

        // Get the classloader to locate the resource.
        ClassLoader classLoader = Thread.currentThread()
                .getContextClassLoader();

        // Retrieve the Excel file resource.
        URL resource = classLoader.getResource(resourcePath);

        // Validate whether the Excel file exists.
        if (resource == null) {
            throw new IllegalArgumentException(
                    "Excel file not found: " + resourcePath);
        }

        // Convert the resource URL into a file path.
        String loginExcelFile = Path.of(resource.toURI()).toString();

        // Define the Excel sheet name.
        String sheetName = "LoginData";

        // Read Excel data and skip the header row.
        return ExcelReader.getDataAsArray(
                loginExcelFile,
                sheetName,
                true
        );
    }
}

   