package saucV456;

import org.testng.IExecutionListener;
import java.awt.Desktop;
import java.io.File;

public class AutoOpenReportListener implements IExecutionListener {

	
    @Override
    public void onExecutionFinish() {
        try {
            File report = new File("test-output/index.html");
            Desktop.getDesktop().browse(report.toURI());
        } 	catch (Exception e) {
            e.printStackTrace();
        }
    }
}

