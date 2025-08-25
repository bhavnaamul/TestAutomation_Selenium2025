package excelDataProvider;

import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;

import com.utility.ExcelReader;

public class ExcelDataProvider {
	@DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        String filePath = System.getProperty("user.dir")+ "\\src\\test\\resources\\testData\\LoginData.xlsx";
        ExcelReader excel = new ExcelReader(filePath, "Login");

        List<Map<String, String>> dataList = excel.getData();

        Object[][] data = new Object[dataList.size()][1];
        for (int i = 0; i < dataList.size(); i++) {
            data[i][0] = dataList.get(i); // pass Map<String,String> to test
        }
        return data;
    }
}
