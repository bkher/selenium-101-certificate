package selenium101.selenium101;

import org.testng.annotations.Test;

import pages.DragDropSlidersPage;
import pages.HomePage;

public class slidersTest extends BaseTest {

	@Test
	public void sliderTest() {
	    HomePage home = new HomePage(driver);
	    DragDropSlidersPage sliders = new DragDropSlidersPage(driver);

	    home.openHomePage();
	    home.openDragDropSliders();
	    sliders.setSliderTo("Default value 15", 95);
	}

}
